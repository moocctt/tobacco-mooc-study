package cn.com.infosec.mobile.android.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class FileSizeBackupStrategy2 extends AbstractBackupStrategy {
    private int maxBackupIndex;
    private long maxSize;

    /* JADX WARN: Invalid debug info offset */
    public FileSizeBackupStrategy2(long j, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy2
    public int getMaxBackupIndex() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return false;
    }
}
