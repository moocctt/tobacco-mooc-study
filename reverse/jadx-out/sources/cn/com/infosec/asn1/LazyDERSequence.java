package cn.com.infosec.asn1;

import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class LazyDERSequence extends DERSequence {
    private byte[] encoded;
    private boolean parsed;
    private int size;

    /* JADX WARN: Invalid debug info offset */
    LazyDERSequence(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void parse() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERSequence, cn.com.infosec.asn1.ASN1Sequence, cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    void encode(DEROutputStream dEROutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Sequence
    public DEREncodable getObjectAt(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Sequence
    public Enumeration getObjects() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Sequence
    public int size() {
        return 0;
    }
}
