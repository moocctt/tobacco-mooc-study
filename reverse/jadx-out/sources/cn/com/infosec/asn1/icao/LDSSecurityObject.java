package cn.com.infosec.asn1.icao;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class LDSSecurityObject extends ASN1Encodable implements ICAOObjectIdentifiers {
    public static final int ub_DataGroups = 16;
    DataGroupHash[] datagroupHash;
    AlgorithmIdentifier digestAlgorithmIdentifier;
    DERInteger version;

    /* JADX WARN: Invalid debug info offset */
    public LDSSecurityObject(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public LDSSecurityObject(AlgorithmIdentifier algorithmIdentifier, DataGroupHash[] dataGroupHashArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void checkDatagroupHashSeqSize(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static LDSSecurityObject getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DataGroupHash[] getDatagroupHash() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AlgorithmIdentifier getDigestAlgorithmIdentifier() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
