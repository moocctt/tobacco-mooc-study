package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERSequence;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NameConstraints extends ASN1Encodable {
    private ASN1Sequence excluded;
    private ASN1Sequence permitted;

    /* JADX WARN: Invalid debug info offset */
    public NameConstraints(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NameConstraints(Vector vector, Vector vector2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private DERSequence createSequence(Vector vector) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1Sequence getExcludedSubtrees() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1Sequence getPermittedSubtrees() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
