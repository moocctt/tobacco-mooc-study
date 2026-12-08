package cn.com.infosec.crypto.io;

import cn.com.infosec.crypto.Mac;
import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MacInputStream extends FilterInputStream {
    protected Mac mac;

    /* JADX WARN: Invalid debug info offset */
    public MacInputStream(InputStream inputStream, Mac mac) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Mac getMac() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return 0;
    }
}
