import type { TaskRow, HoursSnapshot } from "../../src/backend/types.ts"

export class FakeStudyGateway {
  hours = { hourSelf: 10, requireCourseHour: 50, hourTrain: 5, requireClassHour: 90 } as HoursSnapshot
  rows = [
    { bid: "b1", type: "课程", required: "必修", state: "学习中", finish: 1, expired: false, runnable: true, name: "必修-学习中", regTs: 1, pushTs: 4, url: "" },
    { bid: "b2", type: "课程", required: "选修", state: "已完成", finish: 4, expired: false, runnable: true, name: "选修-已完成", regTs: 2, pushTs: 3, url: "" },
    { bid: "b3", type: "考试", required: "—", state: "未开始", expired: false, runnable: false, name: "资格考试", regTs: 3, pushTs: 2, url: "" },
  ] as TaskRow[]
  calls: string[] = []

  async hoursSelf() { this.calls.push("hoursSelf"); return this.hours }
  async allViewItems() { this.calls.push("allViewItems"); return [...this.rows] }
  async sections() { this.calls.push("sections"); return { sections: [], register: false, versionId: "" } }
  async runCourse(id: string) { this.calls.push(`runCourse:${id}`) }
  async runTodo() { this.calls.push("runTodo") }
  async runHours(target: string) { this.calls.push(`runHours:${target}`) }
  async courseLogs(type: number) { this.calls.push(`courseLogs:${type}`); return [] }
  todayCapacity() { return { cap: 8, used: 3 } }
  todayUsed() { return 3 }
  async resolveUser(arg?: string) { return arg || "admin" }
  async setUser(user: string) { this.calls.push(`setUser:${user}`) }
  async addAccount(username: string) { this.calls.push(`addAccount:${username}`); return username }
  async qrLoginBoth() { this.calls.push("qrLoginBoth"); return { user: "qr-user", kind: "app" as const } }
}

export function fakeGateway() { return new FakeStudyGateway() }
