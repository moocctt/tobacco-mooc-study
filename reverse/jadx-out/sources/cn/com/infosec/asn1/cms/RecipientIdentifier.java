package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1OctetString;
import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RecipientIdentifier extends ASN1Encodable {
    private DEREncodable id;

    /* JADX WARN: Invalid debug info offset */
    public RecipientIdentifier(ASN1OctetString aSN1OctetString) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientIdentifier(DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientIdentifier(IssuerAndSerialNumber issuerAndSerialNumber) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static RecipientIdentifier getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DEREncodable getId() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isTagged() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
