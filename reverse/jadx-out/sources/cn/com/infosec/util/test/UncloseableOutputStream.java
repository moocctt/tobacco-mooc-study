package cn.com.infosec.util.test;

import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class UncloseableOutputStream extends FilterOutputStream {
    /* JADX WARN: Invalid debug info offset */
    public UncloseableOutputStream(OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
    }
}
