package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DHParameter extends ASN1Encodable {
    DERInteger g;
    DERInteger l;
    DERInteger p;

    /* JADX WARN: Invalid debug info offset */
    public DHParameter(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DHParameter(BigInteger bigInteger, BigInteger bigInteger2, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getG() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getL() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getP() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
