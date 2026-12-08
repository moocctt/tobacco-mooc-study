package cn.com.infosec.mobile.android.xlog.internal.util;

import cn.com.infosec.mobile.android.xlog.XLog;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class StackTraceUtil {
    private static final String XLOG_STACK_TRACE_ORIGIN;

    static {
        String name = XLog.class.getName();
        XLOG_STACK_TRACE_ORIGIN = name.substring(0, name.lastIndexOf(46) + 1);
    }

    /* JADX WARN: Invalid debug info offset */
    private static StackTraceElement[] cropStackTrace(StackTraceElement[] stackTraceElementArr, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static StackTraceElement[] getCroppedRealStackTrack(StackTraceElement[] stackTraceElementArr, String str, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static StackTraceElement[] getRealStackTrack(StackTraceElement[] stackTraceElementArr, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static String getStackTraceString(Throwable th) {
        return null;
    }
}
