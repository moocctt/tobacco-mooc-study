package cn.com.infosec.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x509.V2AttributeCertificateInfoGenerator;
import cn.com.infosec.asn1.x509.X509ExtensionsGenerator;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.util.Date;
import java.util.Iterator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509V2AttributeCertificateGenerator {
    private V2AttributeCertificateInfoGenerator acInfoGen;
    private X509ExtensionsGenerator extGenerator;
    private AlgorithmIdentifier sigAlgId;
    private DERObjectIdentifier sigOID;
    private String signatureAlgorithm;

    /* JADX WARN: Invalid debug info offset */
    public void addAttribute(X509Attribute x509Attribute) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addExtension(String str, boolean z, ASN1Encodable aSN1Encodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addExtension(String str, boolean z, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509AttributeCertificate generate(PrivateKey privateKey, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0026
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.x509.X509AttributeCertificate generate(java.security.PrivateKey r9, java.lang.String r10, java.security.SecureRandom r11) {
        /*
            r8 = this;
            r0 = 0
            return r0
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificateGenerator.generate(java.security.PrivateKey, java.lang.String, java.security.SecureRandom):cn.com.infosec.x509.X509AttributeCertificate");
    }

    /* JADX WARN: Invalid debug info offset */
    public X509AttributeCertificate generateCertificate(PrivateKey privateKey, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:5:0x001a
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public cn.com.infosec.x509.X509AttributeCertificate generateCertificate(java.security.PrivateKey r2, java.lang.String r3, java.security.SecureRandom r4) {
        /*
            r1 = this;
            r0 = 0
            return r0
        L5:
        L1a:
        L1c:
        L1e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificateGenerator.generateCertificate(java.security.PrivateKey, java.lang.String, java.security.SecureRandom):cn.com.infosec.x509.X509AttributeCertificate");
    }

    /* JADX WARN: Invalid debug info offset */
    public Iterator getSignatureAlgNames() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setHolder(AttributeCertificateHolder attributeCertificateHolder) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIssuer(AttributeCertificateIssuer attributeCertificateIssuer) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIssuerUniqueId(boolean[] zArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setNotAfter(Date date) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setNotBefore(Date date) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSerialNumber(BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void setSignatureAlgorithm(java.lang.String r2) {
        /*
            r1 = this;
            return
        L14:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509V2AttributeCertificateGenerator.setSignatureAlgorithm(java.lang.String):void");
    }
}
