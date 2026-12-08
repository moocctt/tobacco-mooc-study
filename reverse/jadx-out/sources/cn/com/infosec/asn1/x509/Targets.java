package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Targets extends ASN1Encodable {
    private ASN1Sequence targets;

    /* JADX WARN: Invalid debug info offset */
    private Targets(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Targets(Target[] targetArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static Targets getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Target[] getTargets() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
