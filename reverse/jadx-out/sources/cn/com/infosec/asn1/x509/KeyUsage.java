package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.DERBitString;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class KeyUsage extends DERBitString {
    public static final int cRLSign = 2;
    public static final int dataEncipherment = 16;
    public static final int decipherOnly = 32768;
    public static final int digitalSignature = 128;
    public static final int encipherOnly = 1;
    public static final int keyAgreement = 8;
    public static final int keyCertSign = 4;
    public static final int keyEncipherment = 32;
    public static final int nonRepudiation = 64;

    /* JADX WARN: Invalid debug info offset */
    public KeyUsage(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public KeyUsage(DERBitString dERBitString) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static DERBitString getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERBitString
    public String toString() {
        return null;
    }
}
