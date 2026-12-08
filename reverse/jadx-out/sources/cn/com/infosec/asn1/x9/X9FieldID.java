package cn.com.infosec.asn1.x9;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X9FieldID extends ASN1Encodable implements X9ObjectIdentifiers {
    private DERObjectIdentifier id;
    private DERObject parameters;

    /* JADX WARN: Invalid debug info offset */
    public X9FieldID(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X9FieldID(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X9FieldID(BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObjectIdentifier getIdentifier() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getParameters() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
