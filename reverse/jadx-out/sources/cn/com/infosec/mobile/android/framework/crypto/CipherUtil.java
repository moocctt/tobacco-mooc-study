package cn.com.infosec.mobile.android.framework.crypto;

import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.util.Date;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CipherUtil {
    private static final String RC4 = "RC4";

    /* JADX WARN: Invalid debug info offset */
    public static byte[] PBEdecrypt(char[] cArr, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] PBEencrypt(char[] cArr, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] SM3WithId(byte[] bArr, byte[] bArr2, PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int bytesToInt(byte[] bArr) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int certValid(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Date checkRevoke(String str, X509Certificate x509Certificate, BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] genSymKey(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static java.security.PublicKey getPublicKey(java.lang.String r3, byte[] r4) {
        /*
            r0 = 0
            return r0
        L43:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.CipherUtil.getPublicKey(java.lang.String, byte[]):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0018
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static byte[] hash(java.lang.String r1, byte[] r2) {
        /*
            r0 = 0
            return r0
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.CipherUtil.hash(java.lang.String, byte[]):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] hmac(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] hmac(byte[] bArr, byte[] bArr2, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] intToBytes(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[][] packageKeyPair(byte[][] bArr, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] pkcs1Padding(byte[] bArr, int i, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] pkcs1UnPadding(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] pkcs5padding(byte[] bArr, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] publicKeyHash(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] sm2PublicKeyToByte(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] symDecrpt(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] symEncrpt(byte[] bArr, byte[] bArr2) {
        return null;
    }
}
