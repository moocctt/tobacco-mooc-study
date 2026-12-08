package cn.com.infosec.asn1.x509.sigi;

import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface SigIObjectIdentifiers {
    public static final DERObjectIdentifier id_sigi;
    public static final DERObjectIdentifier id_sigi_cp;
    public static final DERObjectIdentifier id_sigi_cp_sigconform;
    public static final DERObjectIdentifier id_sigi_kp;
    public static final DERObjectIdentifier id_sigi_kp_directoryService;
    public static final DERObjectIdentifier id_sigi_on;
    public static final DERObjectIdentifier id_sigi_on_personalData;

    static {
        DERObjectIdentifier dERObjectIdentifier = new DERObjectIdentifier("1.3.36.8");
        id_sigi = dERObjectIdentifier;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(dERObjectIdentifier);
        stringBuffer.append(".2");
        DERObjectIdentifier dERObjectIdentifier2 = new DERObjectIdentifier(stringBuffer.toString());
        id_sigi_kp = dERObjectIdentifier2;
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(dERObjectIdentifier);
        stringBuffer2.append(".1");
        DERObjectIdentifier dERObjectIdentifier3 = new DERObjectIdentifier(stringBuffer2.toString());
        id_sigi_cp = dERObjectIdentifier3;
        StringBuffer stringBuffer3 = new StringBuffer();
        stringBuffer3.append(dERObjectIdentifier);
        stringBuffer3.append(".4");
        DERObjectIdentifier dERObjectIdentifier4 = new DERObjectIdentifier(stringBuffer3.toString());
        id_sigi_on = dERObjectIdentifier4;
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(dERObjectIdentifier2);
        stringBuffer4.append(".1");
        id_sigi_kp_directoryService = new DERObjectIdentifier(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(dERObjectIdentifier4);
        stringBuffer5.append(".1");
        id_sigi_on_personalData = new DERObjectIdentifier(stringBuffer5.toString());
        StringBuffer stringBuffer6 = new StringBuffer();
        stringBuffer6.append(dERObjectIdentifier3);
        stringBuffer6.append(".1");
        id_sigi_cp_sigconform = new DERObjectIdentifier(stringBuffer6.toString());
    }
}
