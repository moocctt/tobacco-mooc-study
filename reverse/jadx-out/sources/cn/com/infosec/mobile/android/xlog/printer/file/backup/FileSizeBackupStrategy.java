package cn.com.infosec.mobile.android.xlog.printer.file.backup;

import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
@Deprecated
public class FileSizeBackupStrategy implements BackupStrategy {
    private long maxSize;

    public FileSizeBackupStrategy(long j) {
        this.maxSize = j;
    }

    @Override // cn.com.infosec.mobile.android.xlog.printer.file.backup.BackupStrategy
    public boolean shouldBackup(File file) {
        return file.length() > this.maxSize;
    }
}
