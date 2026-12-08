package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class UserNotice extends ASN1Encodable {
    private DisplayText explicitText;
    private NoticeReference noticeRef;

    /* JADX WARN: Invalid debug info offset */
    public UserNotice(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public UserNotice(NoticeReference noticeReference, DisplayText displayText) {
    }

    /* JADX WARN: Invalid debug info offset */
    public UserNotice(NoticeReference noticeReference, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DisplayText getExplicitText() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public NoticeReference getNoticeRef() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
