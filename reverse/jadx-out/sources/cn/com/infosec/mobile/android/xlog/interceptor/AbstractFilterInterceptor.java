package cn.com.infosec.mobile.android.xlog.interceptor;

import cn.com.infosec.mobile.android.xlog.LogItem;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class AbstractFilterInterceptor implements Interceptor {
    @Override // cn.com.infosec.mobile.android.xlog.interceptor.Interceptor
    public LogItem intercept(LogItem logItem) {
        if (reject(logItem)) {
            return null;
        }
        return logItem;
    }

    protected abstract boolean reject(LogItem logItem);
}
