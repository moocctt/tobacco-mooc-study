package cn.com.infosec.crypto.io;

import cn.com.infosec.crypto.Mac;
import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MacOutputStream extends FilterOutputStream {
    protected Mac mac;

    /* JADX WARN: Invalid debug info offset */
    public MacOutputStream(OutputStream outputStream, Mac mac) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Mac getMac() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
    }
}
