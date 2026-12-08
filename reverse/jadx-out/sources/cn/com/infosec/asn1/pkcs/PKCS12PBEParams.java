package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1OctetString;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS12PBEParams extends ASN1Encodable {
    DERInteger iterations;
    ASN1OctetString iv;

    /* JADX WARN: Invalid debug info offset */
    public PKCS12PBEParams(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS12PBEParams(byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static PKCS12PBEParams getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getIV() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getIterations() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
