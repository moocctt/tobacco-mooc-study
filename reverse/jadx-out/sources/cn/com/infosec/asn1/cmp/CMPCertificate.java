package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Choice;
import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.X509CertificateStructure;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CMPCertificate extends ASN1Encodable implements ASN1Choice {
    private X509CertificateStructure x509v3PKCert;

    /* JADX WARN: Invalid debug info offset */
    public CMPCertificate(X509CertificateStructure x509CertificateStructure) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static CMPCertificate getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509CertificateStructure getX509v3PKCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
