package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ExtendedKeyUsage extends ASN1Encodable {
    ASN1Sequence seq;
    Hashtable usageTable;

    /* JADX WARN: Invalid debug info offset */
    public ExtendedKeyUsage(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public ExtendedKeyUsage(KeyPurposeId keyPurposeId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public ExtendedKeyUsage(Vector vector) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static ExtendedKeyUsage getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ExtendedKeyUsage getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Vector getUsages() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean hasKeyPurposeId(KeyPurposeId keyPurposeId) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public int size() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
