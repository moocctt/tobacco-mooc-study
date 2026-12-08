package cn.com.infosec.mobile.android.xlog.formatter.thread;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DefaultThreadFormatter implements ThreadFormatter {
    @Override // cn.com.infosec.mobile.android.xlog.formatter.Formatter
    public String format(Thread thread) {
        return "Thread: " + thread.getName();
    }
}
