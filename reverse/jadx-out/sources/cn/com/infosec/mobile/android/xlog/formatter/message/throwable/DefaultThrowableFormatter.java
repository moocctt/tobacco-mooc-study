package cn.com.infosec.mobile.android.xlog.formatter.message.throwable;

import cn.com.infosec.mobile.android.xlog.internal.util.StackTraceUtil;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DefaultThrowableFormatter implements ThrowableFormatter {
    @Override // cn.com.infosec.mobile.android.xlog.formatter.Formatter
    public String format(Throwable th) {
        return StackTraceUtil.getStackTraceString(th);
    }
}
