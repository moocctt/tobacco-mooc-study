package cn.com.infosec.mobile.android.xlog.interceptor;

import cn.com.infosec.mobile.android.xlog.LogItem;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BlacklistTagsFilterInterceptor extends AbstractFilterInterceptor {
    private Iterable<String> blacklistTags;

    public BlacklistTagsFilterInterceptor(String... strArr) {
        this(Arrays.asList(strArr));
    }

    @Override // cn.com.infosec.mobile.android.xlog.interceptor.AbstractFilterInterceptor
    protected boolean reject(LogItem logItem) {
        Iterable<String> iterable = this.blacklistTags;
        if (iterable == null) {
            return false;
        }
        Iterator<String> it = iterable.iterator();
        while (it.hasNext()) {
            if (logItem.tag.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public BlacklistTagsFilterInterceptor(Iterable<String> iterable) {
        iterable.getClass();
        this.blacklistTags = iterable;
    }
}
