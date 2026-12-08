package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1OctetString;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RC2CBCParameter extends ASN1Encodable {
    ASN1OctetString iv;
    DERInteger version;

    /* JADX WARN: Invalid debug info offset */
    public RC2CBCParameter(int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RC2CBCParameter(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RC2CBCParameter(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static RC2CBCParameter getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getIV() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getRC2ParameterVersion() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
