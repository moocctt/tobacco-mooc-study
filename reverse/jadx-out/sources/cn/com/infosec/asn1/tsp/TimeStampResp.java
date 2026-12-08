package cn.com.infosec.asn1.tsp;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.cmp.PKIStatusInfo;
import cn.com.infosec.asn1.cms.ContentInfo;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TimeStampResp extends ASN1Encodable {
    PKIStatusInfo pkiStatusInfo;
    ContentInfo timeStampToken;

    /* JADX WARN: Invalid debug info offset */
    public TimeStampResp(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public TimeStampResp(PKIStatusInfo pKIStatusInfo, ContentInfo contentInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static TimeStampResp getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIStatusInfo getStatus() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ContentInfo getTimeStampToken() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
