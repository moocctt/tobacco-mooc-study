package cn.com.infosec.mobile.android.xlog.formatter.message.object;

import android.os.Bundle;
import cn.com.infosec.mobile.android.xlog.internal.util.ObjectToStringUtil;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BundleFormatter implements ObjectFormatter<Bundle> {
    @Override // cn.com.infosec.mobile.android.xlog.formatter.Formatter
    public String format(Bundle bundle) {
        return ObjectToStringUtil.bundleToString(bundle);
    }
}
