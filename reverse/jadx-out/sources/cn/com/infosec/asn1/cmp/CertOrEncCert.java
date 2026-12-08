package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Choice;
import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.crmf.EncryptedValue;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertOrEncCert extends ASN1Encodable implements ASN1Choice {
    private CMPCertificate certificate;
    private EncryptedValue encryptedCert;

    /* JADX WARN: Invalid debug info offset */
    private CertOrEncCert(ASN1TaggedObject aSN1TaggedObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static CertOrEncCert getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public CMPCertificate getCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedValue getEncryptedCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
