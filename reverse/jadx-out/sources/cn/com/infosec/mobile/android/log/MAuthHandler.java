package cn.com.infosec.mobile.android.log;

import cn.com.infosec.mobile.android.IMSSdk;
import java.util.logging.LogRecord;
import java.util.logging.StreamHandler;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MAuthHandler extends StreamHandler {
    @Override // java.util.logging.StreamHandler, java.util.logging.Handler
    public synchronized void publish(LogRecord logRecord) {
        super.publish(logRecord);
        try {
            IMSSdk.transferLogRecord(getFormatter().format(logRecord));
        } catch (Exception e) {
            reportError(null, e, 5);
        }
    }
}
