package cn.com.infosec.mobile.android.xlog.printer.file.backup;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface BackupStrategy2 extends BackupStrategy {
    public static final int NO_LIMIT = 0;

    String getBackupFileName(String str, int i);

    int getMaxBackupIndex();
}
