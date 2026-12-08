package cn.com.infosec.asn1.x9;

import cn.com.infosec.asn1.ASN1Choice;
import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X962Parameters extends ASN1Encodable implements ASN1Choice {
    private DERObject params;

    /* JADX WARN: Invalid debug info offset */
    public X962Parameters(DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X962Parameters(DERObjectIdentifier dERObjectIdentifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X962Parameters(X9ECParameters x9ECParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static X962Parameters getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X962Parameters getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getParameters() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isImplicitlyCA() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isNamedCurve() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
