package cn.com.infosec.asn1.x509;

import cn.com.bouncycastle.jce.provider.RFC3280CertPathUtilities;
import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertificatePolicies extends ASN1Encodable {
    static final DERObjectIdentifier anyPolicy = new DERObjectIdentifier(RFC3280CertPathUtilities.ANY_POLICY);
    Vector policies;

    /* JADX WARN: Invalid debug info offset */
    public CertificatePolicies(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertificatePolicies(DERObjectIdentifier dERObjectIdentifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertificatePolicies(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static CertificatePolicies getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static CertificatePolicies getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void addPolicy(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public String getPolicy(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String toString() {
        return null;
    }
}
