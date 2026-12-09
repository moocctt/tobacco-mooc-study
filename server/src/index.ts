import { createApp } from './app.js';
import { startScheduler } from './engine/scheduler.js';
import { prisma } from './db.js';
import { env } from './env.js';

const app = createApp();
const listener = app.listen(env.port, () => {
  const dbHost = (() => {
    try { return new URL(env.databaseUrl).host || 'sqlite'; } catch { return 'sqlite'; }
  })();
  console.log(`[server] http://localhost:${env.port}（db=${dbHost}）`);
});

// 悬挂运行行清扫：进程内没有任何引擎在跑时，reason='running' 且 endedAt=null 的行
// 只可能是上次进程崩溃/重启留下的，统一收敛为 error（启动时一次 + 关停时一次）
async function sweepDanglingRuns(): Promise<void> {
  await prisma.engineRun.updateMany({
    where: { endedAt: null, reason: 'running' },
    data: { endedAt: new Date(), reason: 'error' },
  }).catch((e: unknown) => console.error('[server] 悬挂运行行清扫失败:', e));
}
// 清扫完成后才启动调度器: 避免清扫的 updateMany 与首笔定时运行竞态（审计 P2-3）
sweepDanglingRuns().then(() => startScheduler());

const sweep = setInterval(() => {
  prisma.session.deleteMany({ where: { expiresAt: { lt: new Date() } } }).catch(() => {});
}, 24 * 3600_000);
sweep.unref();

const shutdown = async () => {
  // 第二次 SIGINT 直接强杀；prisma 挂住时 5 秒兜底退出
  if (process.env.MOOC_SHUTTING_DOWN) process.exit(1);
  process.env.MOOC_SHUTTING_DOWN = '1';
  setTimeout(() => process.exit(1), 5000).unref();
  await sweepDanglingRuns();
  await new Promise<void>((r) => listener.close(() => r())); // 在途请求处理完再退
  await prisma.$disconnect();
  process.exit(0);
};
process.on('SIGINT', shutdown);
process.on('SIGTERM', shutdown);
