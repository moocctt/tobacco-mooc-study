package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1Set;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class EncryptedData extends ASN1Encodable {
    private EncryptedContentInfo encryptedContentInfo;
    private ASN1Set unprotectedAttrs;
    private DERInteger version;

    /* JADX WARN: Invalid debug info offset */
    private EncryptedData(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedData(EncryptedContentInfo encryptedContentInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedData(EncryptedContentInfo encryptedContentInfo, ASN1Set aSN1Set) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static EncryptedData getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedContentInfo getEncryptedContentInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1Set getUnprotectedAttrs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getVersion() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
