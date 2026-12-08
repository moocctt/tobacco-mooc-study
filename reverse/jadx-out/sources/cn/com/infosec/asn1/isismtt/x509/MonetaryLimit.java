package cn.com.infosec.asn1.isismtt.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERPrintableString;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class MonetaryLimit extends ASN1Encodable {
    DERInteger amount;
    DERPrintableString currency;
    DERInteger exponent;

    /* JADX WARN: Invalid debug info offset */
    private MonetaryLimit(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public MonetaryLimit(String str, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static MonetaryLimit getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getAmount() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getCurrency() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getExponent() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
