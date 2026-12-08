package cn.com.infosec.asn1.isismtt.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.GeneralName;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AdmissionSyntax extends ASN1Encodable {
    private GeneralName admissionAuthority;
    private ASN1Sequence contentsOfAdmissions;

    /* JADX WARN: Invalid debug info offset */
    private AdmissionSyntax(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AdmissionSyntax(GeneralName generalName, ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static AdmissionSyntax getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralName getAdmissionAuthority() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Admissions[] getContentsOfAdmissions() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
