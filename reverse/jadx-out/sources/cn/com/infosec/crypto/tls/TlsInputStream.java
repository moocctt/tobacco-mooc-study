package cn.com.infosec.crypto.tls;

import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TlsInputStream extends InputStream {
    private byte[] buf;
    private TlsProtocolHandler handler;

    /* JADX WARN: Invalid debug info offset */
    TlsInputStream(TlsProtocolHandler tlsProtocolHandler) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.InputStream
    public int read() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        return 0;
    }
}
