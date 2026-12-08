package cn.com.infosec.ocsp.test;

import cn.com.infosec.asn1.x509.AuthorityKeyIdentifier;
import cn.com.infosec.asn1.x509.SubjectKeyIdentifier;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OCSPTestUtil {
    public static final boolean DEBUG = true;
    public static KeyGenerator desede128kg;
    public static KeyGenerator desede192kg;
    public static KeyPairGenerator eckpg;
    public static KeyPairGenerator kpg;
    public static SecureRandom rand;
    public static KeyGenerator rc2128kg;
    public static KeyGenerator rc240kg;
    public static KeyGenerator rc264kg;
    public static BigInteger serialNumber;

    static {
        try {
            rand = new SecureRandom();
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(IHSM.RSA, IHSM.INFOSEC);
            kpg = keyPairGenerator;
            keyPairGenerator.initialize(1024, rand);
            serialNumber = new BigInteger("1");
            KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance("ECDSA", IHSM.INFOSEC);
            eckpg = keyPairGenerator2;
            keyPairGenerator2.initialize(192, rand);
        } catch (Exception e) {
            throw new RuntimeException(e.toString());
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private static BigInteger allocateSerialNumber() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static AuthorityKeyIdentifier createAuthorityKeyId(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static SubjectKeyIdentifier createSubjectKeyId(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeCACertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeCertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeCertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2, String str3, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeCertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeECDSACertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate makeECDSACertificate(KeyPair keyPair, String str, KeyPair keyPair2, String str2, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static KeyPair makeECKeyPair() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static KeyPair makeKeyPair() {
        return null;
    }
}
