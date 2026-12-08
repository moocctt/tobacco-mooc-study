package cn.com.infosec.crypto.tls;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RecordStream {
    private TlsProtocolHandler handler;
    protected CombinedHash hash1;
    protected CombinedHash hash2;
    private InputStream is;
    private OutputStream os;
    protected TlsCipherSuite readSuite;
    protected TlsCipherSuite writeSuite;

    /* JADX WARN: Invalid debug info offset */
    protected RecordStream(TlsProtocolHandler tlsProtocolHandler, InputStream inputStream, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void close() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected byte[] decodeAndVerify(short s, InputStream inputStream, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void flush() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void readData() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void writeMessage(short s, byte[] bArr, int i, int i2) {
    }
}
