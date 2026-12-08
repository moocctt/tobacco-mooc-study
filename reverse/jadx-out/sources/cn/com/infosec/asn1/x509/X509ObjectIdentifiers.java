package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.ocsp.CertificateID;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface X509ObjectIdentifiers {
    public static final DERObjectIdentifier crlAccessMethod;
    public static final String id = "2.5.4";
    public static final DERObjectIdentifier id_ad;
    public static final DERObjectIdentifier id_ad_caIssuers;
    public static final DERObjectIdentifier id_ad_ocsp;
    public static final DERObjectIdentifier id_pe;
    public static final DERObjectIdentifier id_pkix;
    public static final DERObjectIdentifier ocspAccessMethod;
    public static final DERObjectIdentifier commonName = new DERObjectIdentifier("2.5.4.3");
    public static final DERObjectIdentifier countryName = new DERObjectIdentifier("2.5.4.6");
    public static final DERObjectIdentifier localityName = new DERObjectIdentifier("2.5.4.7");
    public static final DERObjectIdentifier stateOrProvinceName = new DERObjectIdentifier("2.5.4.8");
    public static final DERObjectIdentifier organization = new DERObjectIdentifier("2.5.4.10");
    public static final DERObjectIdentifier organizationalUnitName = new DERObjectIdentifier("2.5.4.11");
    public static final DERObjectIdentifier id_SHA1 = new DERObjectIdentifier(CertificateID.HASH_SHA1);
    public static final DERObjectIdentifier ripemd160 = new DERObjectIdentifier("1.3.36.3.2.1");
    public static final DERObjectIdentifier ripemd160WithRSAEncryption = new DERObjectIdentifier("1.3.36.3.3.1.2");
    public static final DERObjectIdentifier id_ea_rsa = new DERObjectIdentifier("2.5.8.1.1");

    static {
        DERObjectIdentifier dERObjectIdentifier = new DERObjectIdentifier("1.3.6.1.5.5.7");
        id_pkix = dERObjectIdentifier;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(dERObjectIdentifier);
        stringBuffer.append(".1");
        id_pe = new DERObjectIdentifier(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(dERObjectIdentifier);
        stringBuffer2.append(".48");
        DERObjectIdentifier dERObjectIdentifier2 = new DERObjectIdentifier(stringBuffer2.toString());
        id_ad = dERObjectIdentifier2;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(dERObjectIdentifier2);
        stringBuffer3.append(".2");
        DERObjectIdentifier dERObjectIdentifier3 = new DERObjectIdentifier(stringBuffer3.toString());
        id_ad_caIssuers = dERObjectIdentifier3;
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(dERObjectIdentifier2);
        stringBuffer4.append(".1");
        DERObjectIdentifier dERObjectIdentifier4 = new DERObjectIdentifier(stringBuffer4.toString());
        id_ad_ocsp = dERObjectIdentifier4;
        ocspAccessMethod = dERObjectIdentifier4;
        crlAccessMethod = dERObjectIdentifier3;
    }
}
