package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1OctetString;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OriginatorIdentifierOrKey extends ASN1Encodable {
    private DEREncodable id;

    /* JADX WARN: Invalid debug info offset */
    public OriginatorIdentifierOrKey(ASN1OctetString aSN1OctetString) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginatorIdentifierOrKey(DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginatorIdentifierOrKey(IssuerAndSerialNumber issuerAndSerialNumber) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginatorIdentifierOrKey(OriginatorPublicKey originatorPublicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static OriginatorIdentifierOrKey getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static OriginatorIdentifierOrKey getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DEREncodable getId() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginatorPublicKey getOriginatorKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
