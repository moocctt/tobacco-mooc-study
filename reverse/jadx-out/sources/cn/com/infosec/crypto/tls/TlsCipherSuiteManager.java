package cn.com.infosec.crypto.tls;

import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TlsCipherSuiteManager {
    private static final int TLS_DHE_RSA_WITH_3DES_EDE_CBC_SHA = 22;
    private static final int TLS_DHE_RSA_WITH_AES_128_CBC_SHA = 51;
    private static final int TLS_DHE_RSA_WITH_AES_256_CBC_SHA = 57;
    private static final int TLS_RSA_WITH_3DES_EDE_CBC_SHA = 10;
    private static final int TLS_RSA_WITH_AES_128_CBC_SHA = 47;
    private static final int TLS_RSA_WITH_AES_256_CBC_SHA = 53;

    /* JADX WARN: Invalid debug info offset */
    protected static TlsCipherSuite getCipherSuite(int i, TlsProtocolHandler tlsProtocolHandler) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void writeCipherSuites(OutputStream outputStream) {
    }
}
