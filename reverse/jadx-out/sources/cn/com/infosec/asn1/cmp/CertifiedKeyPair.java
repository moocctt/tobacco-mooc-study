package cn.com.infosec.asn1.cmp;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.crmf.EncryptedValue;
import cn.com.infosec.asn1.crmf.PKIPublicationInfo;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertifiedKeyPair extends ASN1Encodable {
    private CertOrEncCert certOrEncCert;
    private EncryptedValue privateKey;
    private PKIPublicationInfo publicationInfo;

    /* JADX WARN: Invalid debug info offset */
    private CertifiedKeyPair(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static CertifiedKeyPair getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public CertOrEncCert getCertOrEncCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedValue getPrivateKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PKIPublicationInfo getPublicationInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
