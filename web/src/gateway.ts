import type { CourseId, HoursSnapshot, StudyGateway, TaskRow } from "../../src/backend/types.ts"

export function createWebGateway(): StudyGateway {
  // Test harness only: never import from src/main.ts or expose credentials in the browser.
  const hours = { hourSelf: 10, requireCourseHour: 50, hourTrain: 5, requireClassHour: 90 } as HoursSnapshot
  const rows = [
    { bid: "b1", type: "课程", required: "必修", state: "学习中", finish: 1 as const, expired: false, runnable: true, name: "必修-学习中", regTs: 1, pushTs: 4, url: "" },
    { bid: "b2", type: "课程", required: "选修", state: "已完成", finish: 4 as const, expired: false, runnable: true, name: "选修-已完成", regTs: 2, pushTs: 3, url: "" },
    { bid: "b3", type: "考试", required: "—", state: "未开始", expired: false, runnable: false, name: "资格考试", regTs: 3, pushTs: 2, url: "" },
  ] as TaskRow[]
  return {
    async hoursSelf() { return hours },
    async allViewItems() { return rows },
    async sections() { return { sections: [], register: false, versionId: "", library: false } },
    async runCourse() { return { ok: true, rounds: 1, submitted: 90 } },
    async runTodo() { return { ok: 1, total: 1 } },
    async runHours() { return [{ bid: "b1" as CourseId }] },
    async courseLogs() { return [] },
    todayCapacity() { return { cap: 8, used: 3, profile: { label: "工作档" } } },
    todayUsed() { return 3 },
    async resolveUser(arg) { return arg || "web" },
    async setUser() {},
    async addAccount(username) { return username },
    async qrLoginBoth() { return { user: "web-qr", kind: "app" } },
  }
}
