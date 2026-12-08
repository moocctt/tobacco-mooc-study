package cn.com.infosec.asn1.pkcs;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.x509.X509Name;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IssuerAndSerialNumber extends ASN1Encodable {
    DERInteger certSerialNumber;
    X509Name name;

    /* JADX WARN: Invalid debug info offset */
    public IssuerAndSerialNumber(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IssuerAndSerialNumber(X509Name x509Name, DERInteger dERInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IssuerAndSerialNumber(X509Name x509Name, BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static IssuerAndSerialNumber getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getCertificateSerialNumber() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Name getName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
