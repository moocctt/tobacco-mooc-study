package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RecipientInfo extends ASN1Encodable {
    DEREncodable info;

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(KEKRecipientInfo kEKRecipientInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(KeyAgreeRecipientInfo keyAgreeRecipientInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(KeyTransRecipientInfo keyTransRecipientInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(OtherRecipientInfo otherRecipientInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RecipientInfo(PasswordRecipientInfo passwordRecipientInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static RecipientInfo getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private KEKRecipientInfo getKEKInfo(ASN1TaggedObject aSN1TaggedObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DEREncodable getInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getVersion() {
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
