package cn.com.infosec.mobile.android.xlog.printer.file.writer;

import java.io.File;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class Writer {
    public abstract void appendLog(String str);

    public abstract boolean close();

    public abstract File getOpenedFile();

    public abstract String getOpenedFileName();

    public abstract boolean isOpened();

    public abstract boolean open(File file);
}
