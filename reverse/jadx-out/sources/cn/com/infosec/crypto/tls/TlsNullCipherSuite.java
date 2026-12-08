package cn.com.infosec.crypto.tls;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TlsNullCipherSuite extends TlsCipherSuite {
    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.tls.TlsCipherSuite
    protected byte[] decodeCiphertext(short s, byte[] bArr, int i, int i2, TlsProtocolHandler tlsProtocolHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.tls.TlsCipherSuite
    protected byte[] encodePlaintext(short s, byte[] bArr, int i, int i2) {
        return null;
    }

    @Override // cn.com.infosec.crypto.tls.TlsCipherSuite
    protected short getKeyExchangeAlgorithm() {
        return (short) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.tls.TlsCipherSuite
    protected void init(byte[] bArr, byte[] bArr2, byte[] bArr3) {
    }
}
