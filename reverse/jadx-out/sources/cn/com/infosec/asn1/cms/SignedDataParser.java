package cn.com.infosec.asn1.cms;

import cn.com.infosec.asn1.ASN1SequenceParser;
import cn.com.infosec.asn1.ASN1SetParser;
import cn.com.infosec.asn1.DERInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SignedDataParser {
    private boolean _certsCalled;
    private boolean _crlsCalled;
    private Object _nextObject;
    private ASN1SequenceParser _seq;
    private DERInteger _version;

    /* JADX WARN: Invalid debug info offset */
    private SignedDataParser(ASN1SequenceParser aSN1SequenceParser) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static SignedDataParser getInstance(Object obj) {
        return null;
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
    public ASN1SetParser getDigestAlgorithms() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ContentInfoParser getEncapContentInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ASN1SetParser getSignerInfos() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getVersion() {
        return null;
    }
}
