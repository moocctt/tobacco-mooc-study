package cn.com.infosec.jce.oscca;

import cn.com.infosec.math.ec.ECCurve;
import cn.com.infosec.math.ec.ECPoint;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.commonsdk.proguard.ar;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM2 {
    static final int SM2_SIZE = 32;
    public static final byte[] defaultIdAndLength;
    static final BigInteger gma;
    static final BigInteger gmb;
    static final ECCurve gmec256;
    static final ECPoint gmg;
    static final BigInteger gmgx;
    static final BigInteger gmgy;
    static final BigInteger gmn;
    static final BigInteger gmp;
    private static final SecureRandom random;
    private static final byte[] sm2abgxgy;

    static class SM2Holder {
        static SM2 instance = new SM2();

        /* JADX WARN: Invalid debug info offset */
        SM2Holder() {
        }
    }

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
        defaultIdAndLength = new byte[]{0, ByteCompanionObject.MIN_VALUE, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56};
        sm2abgxgy = new byte[]{-1, -1, -1, -2, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -4, 40, -23, -6, -98, -99, -97, 94, 52, 77, 90, -98, 75, -49, 101, 9, -89, -13, -105, -119, -11, 21, -85, -113, -110, -35, -68, -67, 65, 77, -108, ar.l, -109, Framer.STDERR_FRAME_PREFIX, -60, -82, 44, 31, 25, -127, 25, Framer.STDIN_REQUEST_FRAME_PREFIX, -103, 4, 70, 106, 57, -55, -108, -113, -29, 11, -65, -14, 102, 11, -31, 113, 90, 69, -119, 51, 76, 116, -57, -68, 55, 54, -94, -12, -10, 119, -100, 89, -67, -50, -29, 107, 105, Framer.ENTER_FRAME_PREFIX, 83, -48, -87, -121, 124, -58, 42, 71, 64, 2, -33, Framer.STDERR_FRAME_PREFIX, -27, Framer.ENTER_FRAME_PREFIX, 57, -16, -96};
        random = getRandom();
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean decrypt(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static byte[] encrypt(byte[] r9, byte[] r10) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.oscca.SM2.encrypt(byte[], byte[]):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public static SM2 getInstance() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static SecureRandom getRandom() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static ECPoint implShamirsTrick(JPECPoint jPECPoint, BigInteger bigInteger, JPECPoint jPECPoint2, BigInteger bigInteger2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0036
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static byte[] kdf(byte[] r9, int r10) {
        /*
            r0 = 0
            return r0
        L52:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.oscca.SM2.kdf(byte[], int):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    private static ECPoint kmg(ECPoint eCPoint, BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static void main(String[] strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint octect2point(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static ECPoint octect2point(byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void sign2xy(byte[] bArr, byte[] bArr2, byte[] bArr3) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] signData(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] signData(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] signData(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] signHash(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean verifyData(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean verifyData(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean verifyHash(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] xy2sign(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void genKeyPair(byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void genKeyPair(byte[] bArr, byte[] bArr2, byte[] bArr3) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verifyHash(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        return false;
    }
}
