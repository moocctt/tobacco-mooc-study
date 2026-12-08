package cn.com.infosec.mobile.android.xlog.interceptor;

import cn.com.infosec.mobile.android.xlog.LogItem;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class WhitelistTagsFilterInterceptor extends AbstractFilterInterceptor {
    private Iterable<String> whitelistTags;

    /* JADX WARN: Invalid debug info offset */
    public WhitelistTagsFilterInterceptor(Iterable<String> iterable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public WhitelistTagsFilterInterceptor(String... strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.xlog.interceptor.AbstractFilterInterceptor
    protected boolean reject(LogItem logItem) {
        return false;
    }
}
