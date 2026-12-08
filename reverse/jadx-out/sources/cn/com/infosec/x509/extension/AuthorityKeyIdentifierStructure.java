package cn.com.infosec.x509.extension;

import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.x509.AuthorityKeyIdentifier;
import java.security.PublicKey;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AuthorityKeyIdentifierStructure extends AuthorityKeyIdentifier {
    /* JADX WARN: Invalid debug info offset */
    public AuthorityKeyIdentifierStructure(PublicKey publicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AuthorityKeyIdentifierStructure(X509Certificate x509Certificate) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AuthorityKeyIdentifierStructure(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence fromCertificate(X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence fromKey(PublicKey publicKey) {
        return null;
    }
}
