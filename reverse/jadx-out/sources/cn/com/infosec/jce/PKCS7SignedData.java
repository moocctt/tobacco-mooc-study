package cn.com.infosec.jce;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.jce.provider.fastparser.FastPkcs7;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.cert.CRL;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS7SignedData implements PKCSObjectIdentifiers {
    static final int AES = 14;
    static final int DES = 11;
    static final int DESEDE = 12;
    static final int DSA = 5;
    static final String ID_AES = "2.16.840.1.101.3.4.2";
    static final String ID_DES = "1.3.14.3.2.7";
    static final String ID_DESEDE = "1.2.840.113549.3.7";
    static final String ID_DSA = "1.2.840.10040.4.1";
    static final String ID_MD2 = "1.2.840.113549.2.2";
    static final String ID_MD5 = "1.2.840.113549.2.5";
    static final String ID_RC2 = "1.2.840.113549.3.2";
    static final String ID_RC4 = "1.2.840.113549.3.4";
    static final String ID_RSA = "1.2.840.113549.1.1.1";
    static final String ID_SHA1 = "1.3.14.3.2.26";
    static final String ID_SHA224 = "2.16.840.1.101.3.4.2.4";
    static final String ID_SHA256 = "2.16.840.1.101.3.4.2.1";
    static final String ID_SHA384 = "2.16.840.1.101.3.4.2.2";
    static final String ID_SHA512 = "2.16.840.1.101.3.4.2.3";
    static final int MD2 = 2;
    static final int MD5 = 1;
    static final int RC2 = 13;
    static final int RC4 = 10;
    static final int RSA = 4;
    static final int SHA1 = 3;
    static final int SHA224 = 6;
    static final int SHA256 = 7;
    static final int SHA384 = 8;
    static final int SHA512 = 9;
    static String[] algArray = {"MD5", "MD2", IHSM.SHA1, IHSM.RSA, "DSA", "SHA224", "SHA256", "SHA384", "SHA512", IHSM.RC4, "DES", "DESEDE", "RC2", "AES"};
    static String[] algArray2 = {"MD5", "MD2", IHSM.SHA1, IHSM.RSA, "DSA", "SHA224", "SHA256", "SHA384", "SHA512", IHSM.RC4, "DES", "3DES", "RC2", "AES"};
    static HashMap algmap;
    final String ID_PKCS7_DATA;
    final String ID_PKCS7_SIGNED_DATA;
    byte[] bsPKCS7;
    Collection certs;
    DERObject[] certsEncoded;
    byte[] contentData;
    Collection crls;
    byte[] digest;
    String digestAlgorithm;
    String digestEncryptionAlgorithm;
    Set digestalgos;
    FastPkcs7 fxPKCS7;
    Hashtable isAndsns;
    transient PrivateKey privKey;
    String provider;
    Signature sig;
    X509Certificate signCert;
    byte[] signCertTBS;
    int signerversion;
    int version;

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData() {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData(PrivateKey privateKey, Certificate[] certificateArr, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData(PrivateKey privateKey, Certificate[] certificateArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData(PrivateKey privateKey, Certificate[] certificateArr, CRL[] crlArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedData(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x00f8
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public PKCS7SignedData(byte[] r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedData.<init>(byte[], java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private static int getAlgID(String str) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getAlgName(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getAlgName(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject getIssuer(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void PKCS7SignedData2(byte[] r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedData.PKCS7SignedData2(byte[], java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getCRLs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject[] getCertEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Certificate[] getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getContentData() {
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
    public byte[] getEncoded(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getSignCertTBS() {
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

    static {
        HashMap map = new HashMap();
        algmap = map;
        map.put(ID_MD5, "MD5");
        algmap.put(ID_MD2, "MD2");
        algmap.put("1.3.14.3.2.26", IHSM.SHA1);
        algmap.put(ID_RSA, IHSM.RSA);
        algmap.put(ID_DSA, "DSA");
        algmap.put(ID_SHA224, "SHA224");
        algmap.put(ID_SHA256, "SHA256");
        algmap.put(ID_SHA384, "SHA384");
        algmap.put(ID_SHA512, "SHA512");
        algmap.put(ID_RC4, IHSM.RC4);
        algmap.put(ID_DES, "DES");
        algmap.put(ID_DESEDE, "DESEDE");
        algmap.put(ID_RC2, "RC2");
        algmap.put(ID_AES, "AES");
    }
}
