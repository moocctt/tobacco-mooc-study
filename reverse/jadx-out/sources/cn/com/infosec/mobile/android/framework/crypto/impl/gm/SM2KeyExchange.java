package cn.com.infosec.mobile.android.framework.crypto.impl.gm;

import cn.com.infosec.math.ec.ECPoint;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM2KeyExchange {
    private static final int SM2_SIZE = 32;
    private static final BigInteger gmn;
    private static int nBitLength;
    private static SecureRandom random;
    private static final BigInteger w2 = new BigInteger("80000000000000000000000000000000", 16);
    private static final BigInteger h = BigInteger.ONE;
    private static final ECPoint gmg = SM2GMParameter.gmg;

    static {
        BigInteger bigInteger = SM2GMParameter.gmn;
        gmn = bigInteger;
        nBitLength = bigInteger.bitLength();
        random = getSecureRandom();
    }

    /* JADX WARN: Invalid debug info offset */
    public static void genKeyPair(ECPoint eCPoint, BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void genKeyPair(byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] genSessionKeyClient(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] genSessionKeyServer(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static SecureRandom getSecureRandom() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }
}
