package cn.com.infosec.asn1.esf;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.AttributeCertificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SignerAttribute extends ASN1Encodable {
    private AttributeCertificate certifiedAttributes;
    private ASN1Sequence claimedAttributes;

    /* JADX WARN: Invalid debug info offset */
    public SignerAttribute(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public SignerAttribute(AttributeCertificate attributeCertificate) {
    }

    /* JADX WARN: Invalid debug info offset */
    private SignerAttribute(Object obj) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static SignerAttribute getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AttributeCertificate getCertifiedAttributes() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1Sequence getClaimedAttributes() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
