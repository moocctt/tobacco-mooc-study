package cn.com.infosec.mobile.android.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NeverBackupStrategy implements BackupStrategy {
    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return false;
    }
}
