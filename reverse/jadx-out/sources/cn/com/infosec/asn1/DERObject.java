package cn.com.infosec.asn1;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class DERObject extends ASN1Encodable implements DERTags {
    abstract void encode(DEROutputStream dEROutputStream);

    @Override // cn.com.infosec.asn1.ASN1Encodable
    public abstract boolean equals(Object obj);

    @Override // cn.com.infosec.asn1.ASN1Encodable
    public abstract int hashCode();

    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return this;
    }
}
