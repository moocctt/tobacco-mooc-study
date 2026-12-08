package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERBitString;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IssuerSerial extends ASN1Encodable {
    GeneralNames issuer;
    DERBitString issuerUID;
    DERInteger serial;

    /* JADX WARN: Invalid debug info offset */
    public IssuerSerial(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IssuerSerial(GeneralNames generalNames, DERInteger dERInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static IssuerSerial getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static IssuerSerial getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralNames getIssuer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERBitString getIssuerUID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getSerial() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
