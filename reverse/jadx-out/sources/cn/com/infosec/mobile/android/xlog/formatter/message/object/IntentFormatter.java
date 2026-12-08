package cn.com.infosec.mobile.android.xlog.formatter.message.object;

import android.content.Intent;
import cn.com.infosec.mobile.android.xlog.internal.util.ObjectToStringUtil;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IntentFormatter implements ObjectFormatter<Intent> {
    @Override // cn.com.infosec.mobile.android.xlog.formatter.Formatter
    public String format(Intent intent) {
        return ObjectToStringUtil.intentToString(intent);
    }
}
