package cn.com.infosec.mobile.android.xlog.internal.printer.file.backup;

import cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy;
import cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy2;
import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BackupStrategyWrapper implements BackupStrategy2 {
    private BackupStrategy backupStrategy;

    public BackupStrategyWrapper(BackupStrategy backupStrategy) {
        this.backupStrategy = backupStrategy;
    }

    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy2
    public String getBackupFileName(String str, int i) {
        return str + ".bak";
    }

    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy2
    public int getMaxBackupIndex() {
        return 1;
    }

    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return this.backupStrategy.shouldBackup(file);
    }
}
