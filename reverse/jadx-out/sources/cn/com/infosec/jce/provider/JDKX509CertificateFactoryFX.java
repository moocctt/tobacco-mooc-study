package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.ASN1InputStream;
import cn.com.infosec.asn1.ASN1Set;
import cn.com.infosec.asn1.x509.CertificateList;
import java.io.InputStream;
import java.security.cert.CRL;
import java.security.cert.CertPath;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactorySpi;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JDKX509CertificateFactoryFX extends CertificateFactorySpi {
    private static final PEMUtil PEM_CERT_PARSER = new PEMUtil("CERTIFICATE");
    private static final PEMUtil PEM_CRL_PARSER = new PEMUtil("CRL");
    private InputStream currentCrlStream;
    private InputStream currentStream;
    private ASN1Set sCrlData;
    private int sCrlDataObjectCount;
    private ASN1Set sData;
    private int sDataObjectCount;

    /* JADX WARN: Invalid debug info offset */
    private CRL getCRL() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Certificate getCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private CRL readDERCRL(ASN1InputStream aSN1InputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Certificate readDERCertificate(ASN1InputStream aSN1InputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private CRL readPEMCRL(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Certificate readPEMCertificate(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected CRL createCRL(CertificateList certificateList) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0015
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.cert.CertificateFactorySpi
    public java.security.cert.CRL engineGenerateCRL(java.io.InputStream r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L56:
        L61:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKX509CertificateFactoryFX.engineGenerateCRL(java.io.InputStream):java.security.cert.CRL");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public Collection engineGenerateCRLs(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(InputStream inputStream, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public CertPath engineGenerateCertPath(List list) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0015
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.cert.CertificateFactorySpi
    public java.security.cert.Certificate engineGenerateCertificate(java.io.InputStream r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L56:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKX509CertificateFactoryFX.engineGenerateCertificate(java.io.InputStream):java.security.cert.Certificate");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public Collection engineGenerateCertificates(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertificateFactorySpi
    public Iterator engineGetCertPathEncodings() {
        return null;
    }
}
