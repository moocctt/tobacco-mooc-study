package cn.com.infosec.mobile.android.framework.crypto.impl.gm;

import cn.com.infosec.math.ec.ECCurve;
import cn.com.infosec.math.ec.ECPoint;
import cn.com.infosec.util.BigIntegers;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.commonsdk.proguard.ar;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM2Util {
    private static final int SM2_SIZE = 32;
    private static final BigInteger gmp = SM2GMParameter.gmp;
    private static final BigInteger gma = SM2GMParameter.gma;
    private static final BigInteger gmb = SM2GMParameter.gmb;
    private static final ECCurve gmec256 = SM2GMParameter.gmec256;
    private static final BigInteger gmgx = SM2GMParameter.gmgx;
    private static final BigInteger gmgy = SM2GMParameter.gmgy;
    private static final byte[] sm2abgxgy = {-1, -1, -1, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -4, 40, -23, -6, -98, -99, -97, 94, 52, 77, 90, -98, 75, -49, 101, 9, -89, -13, -105, -119, -11, 21, -85, -113, -110, -35, -68, -67, 65, 77, -108, ar.l, -109, Framer.STDERR_FRAME_PREFIX, -60, -82, 44, 31, 25, -127, 25, Framer.STDIN_REQUEST_FRAME_PREFIX, -103, 4, 70, 106, 57, -55, -108, -113, -29, 11, -65, -14, 102, 11, -31, 113, 90, 69, -119, 51, 76, 116, -57, -68, 55, 54, -94, -12, -10, 119, -100, 89, -67, -50, -29, 107, 105, Framer.ENTER_FRAME_PREFIX, 83, -48, -87, -121, 124, -58, 42, 71, 64, 2, -33, Framer.STDERR_FRAME_PREFIX, -27, Framer.ENTER_FRAME_PREFIX, 57, -16, -96};

    public static byte[] I2OSP(int i) {
        return new byte[]{(byte) (i >>> 24), (byte) (i >>> 16), (byte) (i >>> 8), (byte) i};
    }

    private static BigInteger getBeta(BigInteger bigInteger) {
        BigInteger bigInteger2 = new BigInteger("3");
        BigInteger bigInteger3 = gmp;
        BigInteger bigIntegerMod = bigInteger.modPow(bigInteger2, bigInteger3).add(gma.multiply(bigInteger)).add(gmb).mod(bigInteger3);
        BigInteger[] bigIntegerArrDivideAndRemainder = bigInteger3.divideAndRemainder(new BigInteger("8"));
        int iIntValue = bigIntegerArrDivideAndRemainder[1].intValue();
        if (iIntValue != 5) {
            if (iIntValue != 6 && iIntValue != 7) {
                return null;
            }
            BigInteger bigIntegerModPow = bigIntegerMod.modPow(bigIntegerArrDivideAndRemainder[0].add(bigIntegerArrDivideAndRemainder[0]).add(BigInteger.ONE), bigInteger3);
            if (bigIntegerModPow.multiply(bigIntegerModPow).mod(bigInteger3).compareTo(bigIntegerMod) != 0) {
                return null;
            }
            return bigIntegerModPow;
        }
        BigInteger bigIntegerAdd = bigIntegerArrDivideAndRemainder[0].add(bigIntegerArrDivideAndRemainder[0]);
        BigInteger bigInteger4 = BigInteger.ONE;
        int iIntValue2 = bigIntegerMod.modPow(bigIntegerAdd.add(bigInteger4), bigInteger3).intValue();
        if (iIntValue2 == -1) {
            BigInteger bigIntegerAdd2 = bigIntegerMod.add(bigIntegerMod);
            return bigIntegerAdd2.multiply(bigIntegerAdd2.add(bigIntegerAdd2).modPow(bigIntegerArrDivideAndRemainder[0], bigInteger3));
        }
        if (iIntValue2 != 1) {
            return null;
        }
        return bigIntegerMod.modPow(bigIntegerArrDivideAndRemainder[0].add(bigInteger4), bigInteger3);
    }

    static BigInteger getY(BigInteger bigInteger, int i) {
        BigInteger beta = getBeta(bigInteger);
        if (beta == null) {
            return null;
        }
        byte[] bArrAsUnsignedByteArray = BigIntegers.asUnsignedByteArray(beta);
        return (bArrAsUnsignedByteArray[bArrAsUnsignedByteArray.length + (-1)] & 255) == i + (-2) ? beta : gmp.add(beta.negate());
    }

    public static byte[] getZA(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[bArr.length + 2 + 192];
        System.arraycopy(getENTLa(bArr), 0, bArr3, 0, 2);
        System.arraycopy(bArr, 0, bArr3, 2, bArr.length);
        int length = bArr.length + 2;
        byte[] bArr4 = sm2abgxgy;
        System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
        int length2 = length + bArr4.length;
        if (bArr2.length == 64) {
            System.arraycopy(bArr2, 0, bArr3, length2, bArr2.length);
        } else if (bArr2.length == 65) {
            System.arraycopy(bArr2, 1, bArr3, length2, 64);
        } else if (bArr2.length == 33) {
            System.arraycopy(bArr2, 1, bArr3, length2, 32);
            byte b = bArr2[0];
            bArr2[0] = 0;
            System.arraycopy(BigIntegers.asUnsignedByteArray(getY(new BigInteger(1, bArr2), b)), 0, bArr3, length2 + 32, 32);
        }
        SM3Digest sM3Digest = new SM3Digest();
        sM3Digest.update(bArr3);
        byte[] bArr5 = new byte[32];
        sM3Digest.digest(bArr5);
        return bArr5;
    }

    public static byte[] kdf(byte[] bArr, int i) {
        int i2 = 1;
        if (i < 1) {
            return null;
        }
        SM3Digest sM3Digest = new SM3Digest();
        int i3 = i / 32;
        int i4 = i % 32;
        byte[] bArr2 = new byte[i];
        byte[] bArr3 = new byte[32];
        int i5 = 0;
        while (i5 < i3) {
            try {
                byte[] bArrI2OSP = I2OSP(i2);
                sM3Digest.update(bArr);
                sM3Digest.update(bArrI2OSP);
                sM3Digest.digest(bArr2, i5 * 32);
                i5++;
                i2++;
            } catch (Exception unused) {
                throw new RuntimeException("internal error");
            }
        }
        if (i4 != 0) {
            byte[] bArrI2OSP2 = I2OSP(i2);
            sM3Digest.update(bArr);
            sM3Digest.update(bArrI2OSP2);
            sM3Digest.digest(bArr3);
            System.arraycopy(bArr3, 0, bArr2, i3 * 32, i4);
        }
        return bArr2;
    }

    public static void main(String[] strArr) {
        for (byte b : kdf(new byte[]{100, -46, 13, 39, -48, 99, 41, 87, -8, 2, -116, 30, 2, 79, 107, 2, -19, -14, Framer.STDOUT_FRAME_PREFIX, 2, -91, 102, -55, Framer.STDERR_FRAME_PREFIX, -82, -117, -42, 19, -88, -24, 101, -2, 88, -46, 37, -20, -89, -124, -82, 48, 10, -127, -94, -44, -126, -127, -88, 40, -31, -50, -33, 17, -60, Framer.ENTER_FRAME_PREFIX, -112, -103, -124, 2, 101, 55, 80, 119, -65, Framer.EXIT_FRAME_PREFIX}, 19)) {
            System.out.print(String.format("%02X", Byte.valueOf(b)));
        }
    }

    static byte[] getENTLa(byte[] bArr) {
        int length = bArr.length * 8;
        return new byte[]{(byte) ((length >> 8) & 255), (byte) (length & 255)};
    }

    public static byte[] point2octect(ECPoint eCPoint) {
        byte[] bArr = new byte[65];
        bArr[0] = 4;
        int length = BigIntegers.asUnsignedByteArray(eCPoint.getX().toBigInteger()).length;
        int i = 0;
        while (i < 32 - length) {
            i++;
            bArr[i] = 0;
        }
        System.arraycopy(BigIntegers.asUnsignedByteArray(eCPoint.getX().toBigInteger()), 0, bArr, 33 - length, length);
        int length2 = BigIntegers.asUnsignedByteArray(eCPoint.getY().toBigInteger()).length;
        for (int i2 = 0; i2 < 32 - length2; i2++) {
            bArr[i2 + 33] = 0;
        }
        System.arraycopy(BigIntegers.asUnsignedByteArray(eCPoint.getY().toBigInteger()), 0, bArr, 65 - length2, length2);
        return bArr;
    }

    public static ECPoint octect2point(byte[] bArr) {
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[32];
        int length = bArr.length;
        if (length != 33) {
            if (length != 64) {
                if (length != 65 || bArr[0] != 4) {
                    return null;
                }
                System.arraycopy(bArr, 1, bArr2, 0, 32);
                System.arraycopy(bArr, 33, bArr3, 0, 32);
            } else {
                System.arraycopy(bArr, 0, bArr2, 0, 32);
                System.arraycopy(bArr, 32, bArr3, 0, 32);
            }
            return gmec256.createPoint(new BigInteger(1, bArr2), new BigInteger(1, bArr3), false);
        }
        System.arraycopy(bArr, 1, bArr2, 0, 32);
        BigInteger bigInteger = new BigInteger(1, bArr2);
        BigInteger y = getY(bigInteger, bArr[0]);
        if (y == null) {
            return null;
        }
        return gmec256.createPoint(bigInteger, y, false);
    }

    public static void point2octect(ECPoint eCPoint, byte[] bArr, byte[] bArr2) {
        System.arraycopy(BigIntegers.asUnsignedByteArray(eCPoint.getX().toBigInteger()), 0, bArr, 0, 32);
        System.arraycopy(BigIntegers.asUnsignedByteArray(eCPoint.getY().toBigInteger()), 0, bArr2, 0, 32);
    }

    public static ECPoint octect2point(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[32];
        byte[] bArr3 = new byte[32];
        if (i2 != 33) {
            if (i2 == 64) {
                System.arraycopy(bArr, i + 0, bArr2, 0, 32);
                System.arraycopy(bArr, i + 32, bArr3, 0, 32);
            } else {
                if (i2 != 65) {
                    return null;
                }
                int i3 = i + 1;
                int i4 = i + 33;
                if (bArr[0] != 4) {
                    return null;
                }
                System.arraycopy(bArr, i3, bArr2, 0, 32);
                System.arraycopy(bArr, i4, bArr3, 0, 32);
            }
            return gmec256.createPoint(new BigInteger(1, bArr2), new BigInteger(1, bArr3), false);
        }
        System.arraycopy(bArr, i + 1, bArr2, 0, 32);
        BigInteger bigInteger = new BigInteger(1, bArr2);
        BigInteger y = getY(bigInteger, bArr[i]);
        if (y == null) {
            return null;
        }
        return gmec256.createPoint(bigInteger, y, false);
    }
}
