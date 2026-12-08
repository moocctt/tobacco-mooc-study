package cn.com.infosec.mobile.android.net;

import cn.com.infosec.mobile.android.Jointer;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
@Deprecated
public class InfosecSocket extends Socket implements InfosecSSLOption {
    private static final int ISECE_BASE_DECODE = 9;
    private static final int ISECE_BASE_ENCODE = 10;
    private static final int ISECE_BUFFER_TOO_SMALL = 20;
    private static final int ISECE_ERROR_DATABASE = 17;
    private static final int ISECE_ERROR_DECRYPT = 14;
    private static final int ISECE_ERROR_ENCRYPT = 13;
    private static final int ISECE_ERROR_GEN_KEYPAIR = 12;
    private static final int ISECE_ERROR_GEN_P10 = 19;
    private static final int ISECE_ERROR_HANDLE = 34;
    private static final int ISECE_ERROR_KEY_EXIST = 22;
    private static final int ISECE_ERROR_MEMORY = 31;
    private static final int ISECE_ERROR_PUBKEY = 8;
    private static final int ISECE_ERROR_SIGN = 16;
    private static final int ISECE_ERROR_SSL = 35;
    private static final int ISECE_ERROR_SSL_ROOT = 33;
    private static final int ISECE_ERROR_UNKNOWN = 1;
    private static final int ISECE_ERROR_VERIFY_PIN = 15;
    private static final int ISECE_ERROR_WANT_READ = 36;
    private static final int ISECE_ERROR_WANT_SYSCALL = 39;
    private static final int ISECE_ERROR_WANT_WRITE = 37;
    private static final int ISECE_ERROR_WANT_X509_LOOKUP = 38;
    private static final int ISECE_ERROR_ZERO_RETURN = 40;
    private static final int ISECE_FAILED_CERTINFO = 5;
    private static final int ISECE_FAILED_INIT = 3;
    private static final int ISECE_FAILED_RANDOM = 4;
    private static final int ISECE_INVALID_ASN1 = 26;
    private static final int ISECE_INVALID_BASE64 = 25;
    private static final int ISECE_INVALID_ENC_CERT = 24;
    private static final int ISECE_INVALID_HASH = 18;
    private static final int ISECE_INVALID_KEY = 7;
    private static final int ISECE_INVALID_PARAM = 2;
    private static final int ISECE_INVALID_SIGN_CERT = 23;
    private static final int ISECE_INVALID_SOCKET = 32;
    private static final int ISECE_NEW_CERT_UPDATE = 21;
    private static final int ISECE_NULL_CERT = 6;
    private static final int ISECE_PUBKEY_DIFFERENT = 11;
    private static final int ISECE_SIGN_NO_PLAIN = 28;
    private static final int ISECE_SIGN_VERIFY_RSA = 30;
    private static final int ISECE_SIGN_VERIFY_SM2 = 29;
    private static final int ISECE_SUCCESS = 0;
    private static final int ISECE_UNSUPPORT = 27;
    private boolean connected;
    private Jointer jointer;
    private long mSSLContext;
    private InfosecSocketParam socketParam;
    private InfosecSocketRequest socketRequest;

    private final class InfosecSSLInputStream extends InputStream {
        final /* synthetic */ InfosecSocket this$0;

        /* JADX WARN: Invalid debug info offset */
        private InfosecSSLInputStream(InfosecSocket infosecSocket) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ InfosecSSLInputStream(InfosecSocket infosecSocket, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.InputStream
        public int read() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.InputStream
        public int read(byte[] bArr) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) {
            return 0;
        }
    }

    private final class InfosecSSLOutputStream extends OutputStream {
        final /* synthetic */ InfosecSocket this$0;

        /* JADX WARN: Invalid debug info offset */
        private InfosecSSLOutputStream(InfosecSocket infosecSocket) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ InfosecSSLOutputStream(InfosecSocket infosecSocket, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream
        public void write(int i) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public InfosecSocket() {
    }

    /* JADX WARN: Invalid debug info offset */
    public InfosecSocket(String str, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ long access$200(InfosecSocket infosecSocket) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ InfosecSocketRequest access$300(InfosecSocket infosecSocket) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.Socket, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean connect() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean connect(String str, int i, int i2) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.Socket
    public InputStream getInputStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.Socket
    public OutputStream getOutputStream() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public String getTrustCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.net.Socket
    public boolean isConnected() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setClientCert(String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setClientCert(String str, String str2, String str3, String str4, String str5) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.net.Socket
    public synchronized void setSoTimeout(int r2) {
        /*
            r1 = this;
            return
        L25:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.net.InfosecSocket.setSoTimeout(int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.net.InfosecSSLOption
    public void setTrustCert(String str) {
    }
}
