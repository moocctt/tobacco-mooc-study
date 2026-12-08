package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AuthorityInformationAccess extends ASN1Encodable {
    private AccessDescription[] descriptions;

    /* JADX WARN: Invalid debug info offset */
    public AuthorityInformationAccess(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AuthorityInformationAccess(DERObjectIdentifier dERObjectIdentifier, GeneralName generalName) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static AuthorityInformationAccess getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AccessDescription[] getAccessDescriptions() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String toString() {
        return null;
    }
}
