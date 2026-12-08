package cn.com.infosec.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class Tnaf {
    private static final BigInteger MINUS_ONE;
    private static final BigInteger MINUS_THREE;
    private static final BigInteger MINUS_TWO;
    public static final byte POW_2_WIDTH = 16;
    public static final byte WIDTH = 4;
    public static final ZTauElement[] alpha0;
    public static final byte[][] alpha0Tnaf;
    public static final ZTauElement[] alpha1;
    public static final byte[][] alpha1Tnaf;

    static {
        BigInteger bigInteger = ECConstants.ONE;
        BigInteger bigIntegerNegate = bigInteger.negate();
        MINUS_ONE = bigIntegerNegate;
        MINUS_TWO = ECConstants.TWO.negate();
        BigInteger bigIntegerNegate2 = ECConstants.THREE.negate();
        MINUS_THREE = bigIntegerNegate2;
        ZTauElement[] zTauElementArr = new ZTauElement[9];
        BigInteger bigInteger2 = ECConstants.ZERO;
        zTauElementArr[1] = new ZTauElement(bigInteger, bigInteger2);
        zTauElementArr[3] = new ZTauElement(bigIntegerNegate2, bigIntegerNegate);
        zTauElementArr[5] = new ZTauElement(bigIntegerNegate, bigIntegerNegate);
        zTauElementArr[7] = new ZTauElement(bigInteger, bigIntegerNegate);
        alpha0 = zTauElementArr;
        byte[][] bArr = new byte[8][];
        bArr[1] = new byte[]{1};
        bArr[3] = new byte[]{-1, 0, 1};
        bArr[5] = new byte[]{1, 0, 1};
        bArr[7] = new byte[]{-1, 0, 0, 1};
        alpha0Tnaf = bArr;
        ZTauElement[] zTauElementArr2 = new ZTauElement[9];
        zTauElementArr2[1] = new ZTauElement(bigInteger, bigInteger2);
        zTauElementArr2[3] = new ZTauElement(bigIntegerNegate2, bigInteger);
        zTauElementArr2[5] = new ZTauElement(bigIntegerNegate, bigInteger);
        zTauElementArr2[7] = new ZTauElement(bigInteger, bigInteger);
        alpha1 = zTauElementArr2;
        byte[][] bArr2 = new byte[8][];
        bArr2[1] = new byte[]{1};
        bArr2[3] = new byte[]{-1, 0, 1};
        bArr2[5] = new byte[]{1, 0, 1};
        bArr2[7] = new byte[]{-1, 0, 0, -1};
        alpha1Tnaf = bArr2;
    }

    /* JADX WARN: Invalid debug info offset */
    Tnaf() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static SimpleBigDecimal approximateDivisionByN(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, byte b, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static BigInteger[] getLucas(byte b, int i, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte getMu(ECCurve.F2m f2m) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint.F2m[] getPreComp(ECPoint.F2m f2m, byte b) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static BigInteger[] getSi(ECCurve.F2m f2m) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static BigInteger getTw(byte b, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint.F2m multiplyFromTnaf(ECPoint.F2m f2m, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint.F2m multiplyRTnaf(ECPoint.F2m f2m, BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint.F2m multiplyTnaf(ECPoint.F2m f2m, ZTauElement zTauElement) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static SimpleBigDecimal norm(byte b, SimpleBigDecimal simpleBigDecimal, SimpleBigDecimal simpleBigDecimal2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static BigInteger norm(byte b, ZTauElement zTauElement) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ZTauElement partModReduction(BigInteger bigInteger, int i, byte b, BigInteger[] bigIntegerArr, byte b2, byte b3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ZTauElement round(SimpleBigDecimal simpleBigDecimal, SimpleBigDecimal simpleBigDecimal2, byte b) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint.F2m tau(ECPoint.F2m f2m) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] tauAdicNaf(byte b, ZTauElement zTauElement) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] tauAdicWNaf(byte b, ZTauElement zTauElement, byte b2, BigInteger bigInteger, BigInteger bigInteger2, ZTauElement[] zTauElementArr) {
        return null;
    }
}
