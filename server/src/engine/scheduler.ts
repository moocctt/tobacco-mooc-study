// 每用户定时引擎：每天到点自动 startRun（当天只补跑一次，错过 30 分钟内仍补）。
import { prisma } from '../db.js';
import { startRun, runStatus } from './runner.js';

const TICK_MS = 60_000;
// 错过触发点多久内仍补跑（服务重启 / 卡顿兜底）
const GRACE_MIN = 30;

const dayKey = (d: Date) =>
  `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`;

let timer: NodeJS.Timeout | null = null;

async function tick(): Promise<void> {
  const now = new Date();
  const day = dayKey(now);
  const minutesNow = now.getHours() * 60 + now.getMinutes();
  const rows = await prisma.engineSchedule.findMany({ where: { enabled: true } });
  for (const s of rows) {
    if (s.lastRunDay === day) continue;
    const due = s.hour * 60 + s.minute;
    // 跨午夜归一: 23:50 的排程在 00:05 tick 时 minutesNow<due, 不归一会永不补跑（审计 P2-4）
    const delta = (minutesNow < due ? 1440 : 0) + minutesNow - due;
    if (delta > GRACE_MIN) continue;
    const user = await prisma.user.findUnique({ where: { id: s.userId }, select: { platformUsername: true } });
    if (!user?.platformUsername) continue; // 未绑定平台，跳过（明天再试）
    if (runStatus(s.userId).running) {
      // 手动跑着，今天算数：必须落 lastRunDay，否则手动跑结束仍在 30 分钟宽限内时
      // 下一个 tick 会照常补发定时运行（重复负载 + 意外消耗配额）
      await prisma.engineSchedule.update({ where: { userId: s.userId }, data: { lastRunDay: day } });
      continue;
    }
    // 先落 lastRunDay 再启动：启动失败也不会每分钟重试轰炸
    await prisma.engineSchedule.update({ where: { userId: s.userId }, data: { lastRunDay: day } });
    console.log(`[scheduler] 定时启动 userId=${s.userId}（计划 ${String(s.hour).padStart(2, '0')}:${String(s.minute).padStart(2, '0')}）`);
    const res = await startRun(s.userId, '', 'schedule');
    if (!res.ok && res.message !== '已在运行中，请先停止') {
      // 启动失败不该消耗当天: 回滚 lastRunDay, 宽限窗口内下个 tick 重试（审计 P2-5）
      await prisma.engineSchedule.update({ where: { userId: s.userId }, data: { lastRunDay: null } }).catch(() => {});
    }
  }
}

export function startScheduler(): void {
  if (timer) return;
  timer = setInterval(() => { tick().catch((e) => console.error('[scheduler]', e)); }, TICK_MS);
  timer.unref();
}
