package cn.com.infosec.crypto.io;

import cn.com.infosec.crypto.Digest;
import java.io.FilterOutputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DigestOutputStream extends FilterOutputStream {
    protected Digest digest;

    /* JADX WARN: Invalid debug info offset */
    public DigestOutputStream(OutputStream outputStream, Digest digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Digest getDigest() {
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
