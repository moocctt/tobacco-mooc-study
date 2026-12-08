package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class EncryptionScheme extends AlgorithmIdentifier {
    DERObject obj;
    DERObject objectId;

    /* JADX WARN: Invalid debug info offset */
    EncryptionScheme(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable, cn.com.infosec.asn1.DEREncodable
    public DERObject getDERObject() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject getObject() {
        return null;
    }
}
