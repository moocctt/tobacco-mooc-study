package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERBitString;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKIStatusInfo extends ASN1Encodable {
    DERBitString failInfo;
    DERInteger status;
    PKIFreeText statusString;

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo(int i, PKIFreeText pKIFreeText) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo(int i, PKIFreeText pKIFreeText, PKIFailureInfo pKIFailureInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static PKIStatusInfo getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static PKIStatusInfo getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERBitString getFailInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getStatus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIFreeText getStatusString() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
