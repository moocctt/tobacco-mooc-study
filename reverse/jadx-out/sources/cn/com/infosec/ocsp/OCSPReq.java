package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.ocsp.OCSPRequest;
import cn.com.infosec.asn1.x509.GeneralName;
import cn.com.infosec.asn1.x509.X509Extensions;
import java.io.InputStream;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OCSPReq implements X509Extension {
    private OCSPRequest req;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private OCSPReq(cn.com.infosec.asn1.ASN1InputStream r4) {
        /*
            r3 = this;
            return
        L10:
        L27:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReq.<init>(cn.com.infosec.asn1.ASN1InputStream):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPReq(OCSPRequest oCSPRequest) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPReq(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPReq(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0011
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.util.List getCertList(java.lang.String r8) {
        /*
            r7 = this;
            r0 = 0
            return r0
        L49:
        L50:
        L58:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReq.getCertList(java.lang.String):java.util.List");
    }

    /* JADX WARN: Invalid debug info offset */
    private Set getExtensionOIDs(boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.security.cert.CertStore getCertificates(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L16:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReq.getCertificates(java.lang.String, java.lang.String):java.security.cert.CertStore");
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Certificate[] getCerts(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L27:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReq.getExtensionValue(java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Extensions getRequestExtensions() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Req[] getRequestList() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralName getRequestorName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getSignature() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getSignatureAlgOID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getTBSRequest() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isSigned() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean verify(java.security.PublicKey r3, java.lang.String r4) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L34:
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReq.verify(java.security.PublicKey, java.lang.String):boolean");
    }
}
