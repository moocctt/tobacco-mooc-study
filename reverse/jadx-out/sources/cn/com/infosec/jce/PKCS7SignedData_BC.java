package cn.com.infosec.jce;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.cert.CRL;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS7SignedData_BC implements PKCSObjectIdentifiers {
    private final String ID_DSA;
    private final String ID_MD2;
    private final String ID_MD5;
    private final String ID_PKCS7_DATA;
    private final String ID_PKCS7_SIGNED_DATA;
    private final String ID_RSA;
    private final String ID_SHA1;
    private Collection certs;
    private Collection crls;
    private byte[] digest;
    private String digestAlgorithm;
    private String digestEncryptionAlgorithm;
    private Set digestalgos;
    private transient PrivateKey privKey;
    private Signature sig;
    private X509Certificate signCert;
    private int signerversion;
    private int version;

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData_BC(PrivateKey privateKey, Certificate[] certificateArr, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData_BC(PrivateKey privateKey, Certificate[] certificateArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData_BC(PrivateKey privateKey, Certificate[] certificateArr, CRL[] crlArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData_BC(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0029
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public PKCS7SignedData_BC(byte[] r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedData_BC.<init>(byte[], java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject getIssuer(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getCRLs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Certificate[] getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getDigestAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Certificate getSigningCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getSigningInfoVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void update(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify() {
        return false;
    }
}
