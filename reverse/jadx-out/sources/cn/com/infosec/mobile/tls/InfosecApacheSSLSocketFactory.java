package cn.com.infosec.mobile.tls;

import java.io.IOException;
import java.net.Socket;
import java.security.GeneralSecurityException;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class InfosecApacheSSLSocketFactory extends SSLSocketFactory {
    private X509HostnameVerifier hostnameVerifier;
    javax.net.ssl.SSLSocketFactory sslSocketFactory;

    /* JADX WARN: Invalid debug info offset */
    public InfosecApacheSSLSocketFactory(javax.net.ssl.SSLSocketFactory sSLSocketFactory) throws GeneralSecurityException, IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x002f
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public java.net.Socket connectSocket(java.net.Socket r2, java.lang.String r3, int r4, java.net.InetAddress r5, int r6, org.apache.http.params.HttpParams r7) throws java.io.IOException {
        /*
            r1 = this;
            r0 = 0
            return r0
        L38:
        L3c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.tls.InfosecApacheSSLSocketFactory.connectSocket(java.net.Socket, java.lang.String, int, java.net.InetAddress, int, org.apache.http.params.HttpParams):java.net.Socket");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
    public Socket createSocket() throws IOException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
    public Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // org.apache.http.conn.ssl.SSLSocketFactory
    public X509HostnameVerifier getHostnameVerifier() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // org.apache.http.conn.ssl.SSLSocketFactory
    public void setHostnameVerifier(X509HostnameVerifier x509HostnameVerifier) {
    }
}
