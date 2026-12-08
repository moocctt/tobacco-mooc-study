package cn.com.infosec.asn1.misc;

import cn.com.infosec.asn1.DERBitString;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NetscapeCertType extends DERBitString {
    public static final int objectSigning = 16;
    public static final int objectSigningCA = 1;
    public static final int reserved = 8;
    public static final int smime = 32;
    public static final int smimeCA = 2;
    public static final int sslCA = 4;
    public static final int sslClient = 128;
    public static final int sslServer = 64;

    /* JADX WARN: Invalid debug info offset */
    public NetscapeCertType(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetscapeCertType(DERBitString dERBitString) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DERBitString
    public String toString() {
        return null;
    }
}
