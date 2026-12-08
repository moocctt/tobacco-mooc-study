package cn.com.infosec.jce;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.jce.provider.fastparser.FastPkcs7;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS7SignedDataFX extends PKCS7SignedData {
    byte[] bsPKCS7;
    FastPkcs7 fxPKCS7;
    boolean isInvokedOldConstructMethod;
    String provider;

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataFX(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataFX(byte[] bArr, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject getIssuer(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void invokedOldConstructMethod() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0037
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public java.util.Collection getCRLs() {
        /*
            r8 = this;
            r0 = 0
            return r0
        L42:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataFX.getCRLs():java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public Certificate[] getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public byte[] getContentData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public String getDigestAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    String getDigestAlgorithmExt() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    String getDigestEncryptionAlgorithmExt() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public X509Certificate getSigningCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public int getSigningInfoVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public void reset() {
        /*
            r2 = this;
            return
        L19:
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataFX.reset():void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0012
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.PKCS7SignedData
    public boolean verify() {
        /*
            r2 = this;
            r0 = 0
            return r0
        L2e:
        L33:
        L38:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataFX.verify():boolean");
    }
}
