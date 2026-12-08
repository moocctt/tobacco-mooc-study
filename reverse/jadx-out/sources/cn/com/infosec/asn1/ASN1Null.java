package cn.com.infosec.asn1;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ASN1Null extends ASN1Object {
    @Override // cn.com.infosec.asn1.ASN1Object
    boolean asn1Equals(DERObject dERObject) {
        return dERObject instanceof ASN1Null;
    }

    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    abstract void encode(DEROutputStream dEROutputStream);

    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
    public int hashCode() {
        return 0;
    }

    public String toString() {
        return "NULL";
    }
}
