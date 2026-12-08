package cn.com.infosec.asn1.icao;

import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface ICAOObjectIdentifiers {
    public static final String id_icao = "1.3.27";
    public static final DERObjectIdentifier id_icao_ldsSecurityObject;
    public static final DERObjectIdentifier id_icao_mrtd;
    public static final DERObjectIdentifier id_icao_mrtd_security;

    static {
        DERObjectIdentifier dERObjectIdentifier = new DERObjectIdentifier("1.3.27.1");
        id_icao_mrtd = dERObjectIdentifier;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(dERObjectIdentifier);
        stringBuffer.append(".1");
        DERObjectIdentifier dERObjectIdentifier2 = new DERObjectIdentifier(stringBuffer.toString());
        id_icao_mrtd_security = dERObjectIdentifier2;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(dERObjectIdentifier2);
        stringBuffer2.append(".1");
        id_icao_ldsSecurityObject = new DERObjectIdentifier(stringBuffer2.toString());
    }
}
