package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1EncodableVector;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERBitString;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKIMessage extends ASN1Encodable {
    private PKIBody body;
    private ASN1Sequence extraCerts;
    private PKIHeader header;
    private DERBitString protection;

    /* JADX WARN: Invalid debug info offset */
    private PKIMessage(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void addOptional(ASN1EncodableVector aSN1EncodableVector, int i, ASN1Encodable aSN1Encodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static PKIMessage getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIBody getBody() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIHeader getHeader() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
