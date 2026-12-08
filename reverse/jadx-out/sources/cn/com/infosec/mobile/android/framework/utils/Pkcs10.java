package cn.com.infosec.mobile.android.framework.utils;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.pkcs.CertificationRequest;
import cn.com.infosec.asn1.x509.SubjectPublicKeyInfo;
import cn.com.infosec.asn1.x509.X509Extension;
import cn.com.infosec.asn1.x509.X509Name;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.security.PublicKey;
import java.util.Hashtable;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Pkcs10 {
    private static final String CERTIFICATE_EXT_OID = "1.3.6.1.4.1.311.2.1.14";
    private static final String CERTIFICATE_REQ_BEGIN = "-----BEGIN NEW CERTIFICATE REQUEST-----";
    private static final String CERTIFICATE_REQ_END = "-----END NEW CERTIFICATE REQUEST-----";
    private CertificationRequest csr;
    private PublicKey pk;
    private X509Name subject;

    /* JADX WARN: Invalid debug info offset */
    public static String genCSR(X509Name x509Name, String str, int i, String str2, char[] cArr, IHSM ihsm, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static PublicKey genPublicKey(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Pkcs10 parseCSR(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Pkcs10 parseCSR(byte[] bArr, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Pkcs10 parseMozillaCSR(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Hashtable<DERObjectIdentifier, X509Extension> getCertificateExtension() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public CertificationRequest getCsr() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PublicKey getPublicKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Name getSubject() {
        return null;
    }
}
