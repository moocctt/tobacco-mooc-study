package cn.com.infosec.x509.extension;

import cn.com.infosec.asn1.ASN1OctetString;
import cn.com.infosec.asn1.x509.AuthorityKeyIdentifier;
import cn.com.infosec.asn1.x509.SubjectKeyIdentifier;
import java.security.PublicKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SubjectKeyIdentifierStructure extends SubjectKeyIdentifier {
    private AuthorityKeyIdentifier authKeyID;

    /* JADX WARN: Invalid debug info offset */
    public SubjectKeyIdentifierStructure(PublicKey publicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public SubjectKeyIdentifierStructure(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1OctetString fromPublicKey(PublicKey publicKey) {
        return null;
    }
}
