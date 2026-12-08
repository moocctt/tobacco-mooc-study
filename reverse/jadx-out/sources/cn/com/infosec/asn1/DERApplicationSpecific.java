package cn.com.infosec.asn1;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DERApplicationSpecific extends ASN1Object {
    private final boolean isConstructed;
    private final byte[] octets;
    private final int tag;

    /* JADX WARN: Invalid debug info offset */
    public DERApplicationSpecific(int i, DEREncodable dEREncodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERApplicationSpecific(int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERApplicationSpecific(boolean z, int i, DEREncodable dEREncodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    DERApplicationSpecific(boolean z, int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int getLengthOfLength(byte[] bArr) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Object
    boolean asn1Equals(DERObject dERObject) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    void encode(DEROutputStream dEROutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public int getApplicationTag() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getContents() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getObject() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getObject(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isConstructed() {
        return false;
    }
}
