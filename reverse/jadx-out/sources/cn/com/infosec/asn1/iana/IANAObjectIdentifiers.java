package cn.com.infosec.asn1.iana;

import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface IANAObjectIdentifiers {
    public static final DERObjectIdentifier hmacMD5;
    public static final DERObjectIdentifier hmacRIPEMD160;
    public static final DERObjectIdentifier hmacSHA1;
    public static final DERObjectIdentifier hmacTIGER;
    public static final DERObjectIdentifier isakmpOakley;

    static {
        DERObjectIdentifier dERObjectIdentifier = new DERObjectIdentifier("1.3.6.1.5.5.8.1");
        isakmpOakley = dERObjectIdentifier;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(dERObjectIdentifier);
        stringBuffer.append(".1");
        hmacMD5 = new DERObjectIdentifier(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(dERObjectIdentifier);
        stringBuffer2.append(".2");
        hmacSHA1 = new DERObjectIdentifier(stringBuffer2.toString());
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(dERObjectIdentifier);
        stringBuffer3.append(".3");
        hmacTIGER = new DERObjectIdentifier(stringBuffer3.toString());
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(dERObjectIdentifier);
        stringBuffer4.append(".4");
        hmacRIPEMD160 = new DERObjectIdentifier(stringBuffer4.toString());
    }
}
