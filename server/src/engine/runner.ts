// 每用户引擎实例管理：进程内运行，日志环形缓冲，重启即清空（引擎本来就是短任务）。
import { createEngine } from './engine.js';
import { PlatformError } from '../platform/client.js';
import { platformToken, setEngineRunningCheck, setLogoutHook } from '../auth/routes.js';
import { invalidateStudyLogs } from '../platform/service.js';
import { prisma } from '../db.js';

const LOG_LIMIT = 500;

// 引擎持有 token 快照: 运行期间 platformToken 不做 TTL 失效（中途重登=顶号→401 全局终止）
setEngineRunningCheck((userId) => runStatus(userId).running);
// 登出时停该用户引擎（审计 P2-8）：避免登出后引擎继续用旧 token 刷课/顶号
setLogoutHook((userId) => { stopRun(userId); });

interface RunState {
  engine: ReturnType<typeof createEngine> | null;
  logs: string[];
  running: boolean;
  startedAt: number | null;
  stopPending: boolean;   // 启动窗口内（登录在途 engine 未建）收到的停止意图（审计 P2-1）
}

const runs = new Map<string, RunState>();

function getRun(userId: string): RunState {
  let r = runs.get(userId);
  if (!r) {
    r = { engine: null, logs: [], running: false, startedAt: null, stopPending: false };
    runs.set(userId, r);
  }
  return r;
}

export async function startRun(userId: string, courseId: string, trigger: 'manual' | 'schedule' = 'manual'): Promise<{ ok: boolean; message?: string }> {
  const r = getRun(userId);
  if (r.running) return { ok: false, message: '已在运行中，请先停止' };
  // 同步占位：检查与置位之间不能隔任何 await，否则双击/手动与定时并发时
  // 两个请求都能穿过检查、各起一个引擎（单会话顶号风暴 + 双 EngineRun）
  r.running = true;
  r.startedAt = Date.now();
  r.stopPending = false;
  const log = (msg: string) => {
    r.logs.push(`[${new Date().toLocaleTimeString('zh-CN', { hour12: false })}] ${msg}`);
    if (r.logs.length > LOG_LIMIT) r.logs.splice(0, r.logs.length - LOG_LIMIT);
  };
  r.logs = [];
  // run 行先落库：失败运行也要可回溯（此前在 platformToken 成功后才建行，失败根本不入库）
  let runId: string | null = null;
  try {
    runId = (await prisma.engineRun.create({ data: { userId, trigger, reason: 'running' } })).id;
  } catch (e) { console.error('[runner] EngineRun 建行失败（不阻断运行）:', e); }
  // 同步验证凭据：未绑定/解密失败直接返回失败，而不是假成功让用户干等
  try {
    await platformToken(userId, log);
  } catch (e) {
    const errMsg = e instanceof Error ? e.message : String(e);
    log(`✗ ${errMsg}`);
    r.running = false;    // 先同步复位再收尾 DB：占位未释放期间的重试不被 409 挡住（审计 P2-2）
    r.startedAt = null;
    r.engine = null;
    if (runId) {
      void prisma.engineRun.update({ where: { id: runId }, data: { endedAt: new Date(), reason: 'error' } }).catch(() => {});
    }
    return { ok: false, message: errMsg };
  }
  // 后台跑，不 await；完成后自然置位。platformToken 已缓存，不会再登录
  void (async () => {
    let quotaHit = false;
    let errMsg: string | undefined;
    let token: string | undefined;   // 提到 try 外：收尾时按 token 失效学时缓存
    try {
      // 引擎闭包捕获启动时的 token 快照；401 即整体终止，重跑一次即可（代理类接口有自己的重登）
      token = await platformToken(userId, log);
      const engine = createEngine({ token, log });
      r.engine = engine;
      if (r.stopPending) engine.stop();   // 启动窗口内的停止请求立即生效（审计 P2-1）
      const res = await engine.runAll(courseId);
      quotaHit = res.quotaHit;
      errMsg = res.error;
    } catch (e) {
      errMsg = e instanceof PlatformError ? e.message : (e instanceof Error ? e.message : String(e));
      log(`✗ ${errMsg}`);
    } finally {
      const s = r.engine?.getState();
      if (runId) {
        const reason = errMsg ? 'error' : s?.stopFlag ? 'stopped' : quotaHit ? 'quota' : 'completed';
        await prisma.engineRun.update({ where: { id: runId }, data: {
          endedAt: new Date(), reason, submitted: s?.totalSubmitted ?? s?.submitted ?? null,
        } }).catch(() => {});
      }
      // 学习刚改了数据：直接失效该 token 的学时日志缓存，否则仪表盘最多 120s 仍显示旧学时
      if (token) invalidateStudyLogs(token);
      r.running = false;
      r.startedAt = null;
    }
  })();
  return { ok: true };
}

export function stopRun(userId: string): { ok: boolean; message?: string } {
  const r = getRun(userId);
  if (!r.running) return { ok: false, message: '当前没有运行中的任务' };
  if (r.engine) r.engine.stop();
  else r.stopPending = true;   // engine 未建（登录在途）: 记下意图, 建好后立即停（审计 P2-1）
  return { ok: true };
}

export function runStatus(userId: string) {
  const r = getRun(userId);
  const s = r.engine?.getState() ?? { course: '', section: '', round: 0, submitted: 0 };
  return {
    running: r.running,
    startedAt: r.startedAt,
    course: s.course,
    section: s.section,
    round: s.round,
    submitted: s.submitted,
    logs: r.logs.slice(-100),
  };
}
