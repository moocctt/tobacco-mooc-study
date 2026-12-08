package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertBag extends ASN1Encodable {
    DERObjectIdentifier certId;
    DERObject certValue;
    ASN1Sequence seq;

    /* JADX WARN: Invalid debug info offset */
    public CertBag(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertBag(DERObjectIdentifier dERObjectIdentifier, DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObjectIdentifier getCertId() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getCertValue() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
