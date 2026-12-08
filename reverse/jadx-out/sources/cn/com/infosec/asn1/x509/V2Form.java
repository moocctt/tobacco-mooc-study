package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class V2Form extends ASN1Encodable {
    IssuerSerial baseCertificateID;
    GeneralNames issuerName;
    ObjectDigestInfo objectDigestInfo;

    /* JADX WARN: Invalid debug info offset */
    public V2Form(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public V2Form(GeneralNames generalNames) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static V2Form getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static V2Form getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IssuerSerial getBaseCertificateID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralNames getIssuerName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ObjectDigestInfo getObjectDigestInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
