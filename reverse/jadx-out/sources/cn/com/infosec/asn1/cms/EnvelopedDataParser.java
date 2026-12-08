package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1SequenceParser;
import cn.com.infosec.asn1.ASN1SetParser;
import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class EnvelopedDataParser {
    private DEREncodable _nextObject;
    private boolean _originatorInfoCalled;
    private ASN1SequenceParser _seq;
    private DERInteger _version;

    /* JADX WARN: Invalid debug info offset */
    public EnvelopedDataParser(ASN1SequenceParser aSN1SequenceParser) {
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1SetParser getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1SetParser getCrls() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public EncryptedContentInfoParser getEncryptedContentInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public OriginatorInfo getOriginatorInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1SetParser getRecipientInfos() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1SetParser getUnprotectedAttrs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getVersion() {
        return null;
    }
}
