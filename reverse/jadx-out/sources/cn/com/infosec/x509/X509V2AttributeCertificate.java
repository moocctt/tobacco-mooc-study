package cn.com.infosec.x509;

import cn.com.infosec.asn1.x509.AttributeCertificate;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509V2AttributeCertificate implements X509AttributeCertificate {
    private AttributeCertificate cert;
    private Date notAfter;
    private Date notBefore;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    X509V2AttributeCertificate(cn.com.infosec.asn1.x509.AttributeCertificate r2) {
        /*
            r1 = this;
            return
        L2a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificate.<init>(cn.com.infosec.asn1.x509.AttributeCertificate):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public X509V2AttributeCertificate(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509V2AttributeCertificate(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private Set getExtensionOIDs(boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public void checkValidity() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public void checkValidity(Date date) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L19:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificate.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public X509Attribute[] getAttributes() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public X509Attribute[] getAttributes(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public Set getCriticalExtensionOIDs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.cert.X509Extension
    public byte[] getExtensionValue(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L22:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificate.getExtensionValue(java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public AttributeCertificateHolder getHolder() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public AttributeCertificateIssuer getIssuer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public boolean[] getIssuerUniqueID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public Set getNonCriticalExtensionOIDs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public Date getNotAfter() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public Date getNotBefore() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public BigInteger getSerialNumber() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public byte[] getSignature() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509Extension
    public boolean hasUnsupportedCriticalExtension() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x002b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.x509.X509AttributeCertificate
    public final void verify(java.security.PublicKey r3, java.lang.String r4) {
        /*
            r2 = this;
            return
        L4b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificate.verify(java.security.PublicKey, java.lang.String):void");
    }
}
