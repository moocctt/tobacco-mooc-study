package cn.com.infosec.jce.oscca;

import cn.com.infosec.math.ec.ECConstants;
import cn.com.infosec.math.ec.ECCurve;
import cn.com.infosec.math.ec.ECFieldElement;
import cn.com.infosec.math.ec.ECPoint;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM2Util {
    static ECFieldElement A = null;
    static ECFieldElement EIGHT = null;
    static ECFieldElement FOUR = null;
    static ECFieldElement ONE = null;
    public static final int SM2_SIZE = 32;
    static ECFieldElement THREE;
    static ECFieldElement TWO;
    public static final BigInteger gma;
    public static final BigInteger gmb;
    public static final ECCurve gmec256;
    public static final ECPoint gmg;
    public static final BigInteger gmgx;
    public static final BigInteger gmgy;
    public static final BigInteger gmn;
    public static final BigInteger gmp;

    static {
        BigInteger bigInteger = new BigInteger("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFF", 16);
        gmp = bigInteger;
        BigInteger bigInteger2 = new BigInteger("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF00000000FFFFFFFFFFFFFFFC", 16);
        gma = bigInteger2;
        BigInteger bigInteger3 = new BigInteger("28E9FA9E9D9F5E344D5A9E4BCF6509A7F39789F515AB8F92DDBCBD414D940E93", 16);
        gmb = bigInteger3;
        ECCurve.Fp fp = new ECCurve.Fp(bigInteger, bigInteger2, bigInteger3);
        gmec256 = fp;
        BigInteger bigInteger4 = new BigInteger("32C4AE2C1F1981195F9904466A39C9948FE30BBFF2660BE1715A4589334C74C7", 16);
        gmgx = bigInteger4;
        BigInteger bigInteger5 = new BigInteger("BC3736A2F4F6779C59BDCEE36B692153D0A9877CC62A474002DF32E52139F0A0", 16);
        gmgy = bigInteger5;
        gmg = fp.createPoint(bigInteger4, bigInteger5, false);
        gmn = new BigInteger("FFFFFFFEFFFFFFFFFFFFFFFFFFFFFFFF7203DF6B21C6052B53BBF40939D54123", 16);
        ONE = new ECFieldElement.Fp(bigInteger, ECConstants.ONE);
        TWO = new ECFieldElement.Fp(bigInteger, ECConstants.TWO);
        FOUR = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(4L));
        THREE = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(3L));
        EIGHT = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(8L));
        A = new ECFieldElement.Fp(bigInteger, bigInteger2);
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] I2OSP(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static BigInteger[] derDecode(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] derEncode(BigInteger bigInteger, BigInteger bigInteger2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static BigInteger getBeta(BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static byte[] getENTLa(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static BigInteger getY(BigInteger bigInteger, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] getZA(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint octect2point(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void point2octect(ECPoint eCPoint, byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] point2octect(ECPoint eCPoint) {
        return null;
    }
}
