package cn.com.infosec.jce;

import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.jce.provider.fastparser.FastPkcs7;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import java.util.HashMap;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS7EnvelopedData implements PKCSObjectIdentifiers {
    static final int AES = 14;
    static final int DES = 11;
    static final int DESEDE = 12;
    public static final int DES_CBC = 2;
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
    public static final int IV_LENGTH = 8;
    static final int MD2 = 2;
    static final int MD5 = 1;
    private static final String OID_ENCRYPTCONTENT = "1.2.840.113549.1.7.1";
    private static final String OID_ENVELOPEDDATATYPE = "1.2.840.113549.1.7.3";
    private static final String OID_RSA_ECB_PKCS1PADDING = "1.2.840.113549.1.1.1";
    static final int RC2 = 13;
    public static final int RC2_CBC = 3;
    static final int RC4 = 10;
    static final int RSA = 4;
    static final int SHA1 = 3;
    static final int SHA224 = 6;
    static final int SHA256 = 7;
    static final int SHA384 = 8;
    static final int SHA512 = 9;
    public static final int TRIPLE_DES_CBC = 1;
    static String[] algArray = {"MD5", "MD2", IHSM.SHA1, IHSM.RSA, "DSA", "SHA224", "SHA256", "SHA384", "SHA512", IHSM.RC4, "DES", "DESEDE", "RC2", "AES"};
    static String[] algArray2 = {"MD5", "MD2", IHSM.SHA1, IHSM.RSA, "DSA", "SHA224", "SHA256", "SHA384", "SHA512", IHSM.RC4, "DES", "3DES", "RC2", "AES"};
    static HashMap algmap;
    public static SecretKey key;
    byte[] bsPKCS7;
    FastPkcs7 fxPKCS7;

    /* JADX WARN: Invalid debug info offset */
    public static boolean compereDN(String str, String str2) {
        return false;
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
    private static AlgorithmIdentifier getAlgorithmIdentifier(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getKeyGenAlgName(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void main(java.lang.String[] r8) {
        /*
            return
        Lb3:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7EnvelopedData.main(java.lang.String[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] decrypt(byte[] bArr, Certificate certificate, PrivateKey privateKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0037
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] decrypt(byte[] r10, java.security.cert.Certificate r11, java.security.PrivateKey r12, java.lang.String r13) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7EnvelopedData.decrypt(byte[], java.security.cert.Certificate, java.security.PrivateKey, java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0038
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] encrypt(byte[] r12, java.security.cert.Certificate r13, int r14) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7EnvelopedData.encrypt(byte[], java.security.cert.Certificate, int):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] encrypt(byte[] bArr, Certificate certificate, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x003a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] encrypt(byte[] r11, java.security.cert.Certificate r12, java.lang.String r13, java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7EnvelopedData.encrypt(byte[], java.security.cert.Certificate, java.lang.String, java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x005a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] encrypt(byte[] r10, java.security.cert.Certificate r11, java.lang.String r12, java.lang.String r13, java.security.PublicKey r14) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7EnvelopedData.encrypt(byte[], java.security.cert.Certificate, java.lang.String, java.lang.String, java.security.PublicKey):byte[]");
    }

    static {
        HashMap map = new HashMap();
        algmap = map;
        map.put(ID_MD5, "MD5");
        algmap.put(ID_MD2, "MD2");
        algmap.put("1.3.14.3.2.26", IHSM.SHA1);
        algmap.put("1.2.840.113549.1.1.1", IHSM.RSA);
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
