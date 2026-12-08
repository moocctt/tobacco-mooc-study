package cn.com.infosec.asn1;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DERUnknownTag extends DERObject {
    byte[] data;
    int tag;

    /* JADX WARN: Invalid debug info offset */
    public DERUnknownTag(int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERObject
    void encode(DEROutputStream dEROutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getTag() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
    public int hashCode() {
        return 0;
    }
}
