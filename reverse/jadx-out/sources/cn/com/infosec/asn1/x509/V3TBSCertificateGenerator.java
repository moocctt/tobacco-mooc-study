package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERTaggedObject;
import cn.com.infosec.asn1.DERUTCTime;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class V3TBSCertificateGenerator {
    private boolean altNamePresentAndCritical;
    Time endDate;
    X509Extensions extensions;
    X509Name issuer;
    DERInteger serialNumber;
    AlgorithmIdentifier signature;
    Time startDate;
    X509Name subject;
    SubjectPublicKeyInfo subjectPublicKeyInfo;
    DERTaggedObject version;

    /* JADX WARN: Invalid debug info offset */
    public TBSCertificateStructure generateTBSCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setEndDate(DERUTCTime dERUTCTime) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setEndDate(Time time) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setExtensions(X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIssuer(X509Name x509Name) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSerialNumber(DERInteger dERInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSignature(AlgorithmIdentifier algorithmIdentifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setStartDate(DERUTCTime dERUTCTime) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setStartDate(Time time) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSubject(X509Name x509Name) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSubjectPublicKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo) {
    }
}
