package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1EncodableVector;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ErrorMsgContent extends ASN1Encodable {
    private DERInteger errorCode;
    private PKIFreeText errorDetails;
    private PKIStatusInfo pKIStatusInfo;

    /* JADX WARN: Invalid debug info offset */
    private ErrorMsgContent(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void addOptional(ASN1EncodableVector aSN1EncodableVector, ASN1Encodable aSN1Encodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static ErrorMsgContent getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getErrorCode() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIFreeText getErrorDetails() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo getPKIStatusInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
