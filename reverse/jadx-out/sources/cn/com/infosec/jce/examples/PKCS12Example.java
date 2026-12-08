package cn.com.infosec.jce.examples;

import cn.com.infosec.x509.X509V1CertificateGenerator;
import cn.com.infosec.x509.X509V3CertificateGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS12Example {
    static char[] passwd = {'h', 'e', 'l', 'l', 'o', TokenParser.SP, 'w', 'o', 'r', 'l', 'd'};
    static X509V1CertificateGenerator v1CertGen = new X509V1CertificateGenerator();
    static X509V3CertificateGenerator v3CertGen = new X509V3CertificateGenerator();

    /* JADX WARN: Invalid debug info offset */
    public static Certificate createCert(PublicKey publicKey, PrivateKey privateKey, PublicKey publicKey2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Certificate createIntermediateCert(PublicKey publicKey, PrivateKey privateKey, X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Certificate createMasterCert(PublicKey publicKey, PrivateKey privateKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }
}
