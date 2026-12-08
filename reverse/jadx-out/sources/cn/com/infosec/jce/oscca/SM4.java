package cn.com.infosec.jce.oscca;

import com.alibaba.fastjson.parser.JSONLexer;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.commonsdk.proguard.ar;
import kotlin.jvm.internal.ByteCompanionObject;
import org.eclipse.jetty.http.HttpTokens;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM4 {
    private static final int SM4ROUND = 32;
    public static final int SM4_BAD_KEY = 2;
    public static final int SM4_BLOCK_SIZE = 16;
    public static final int SM4_SUCCESS = 0;
    private static final int[] fk = {-1548633402, 1453994832, 1736282519, -1301273892};
    private static final byte[] Sbox = {-42, -112, -23, -2, -52, -31, 61, -73, 22, -74, 20, -62, 40, -5, 44, 5, 43, 103, -102, 118, 42, -66, 4, -61, -86, 68, 19, 38, 73, -122, 6, -103, -100, 66, 80, -12, -111, -17, -104, 122, 51, 84, 11, 67, -19, -49, -84, 98, -28, -77, 28, -87, -55, 8, -24, -107, ByteCompanionObject.MIN_VALUE, -33, -108, -6, 117, -113, 63, -90, 71, 7, -89, -4, -13, 115, 23, -70, -125, 89, 60, 25, -26, -123, 79, -88, 104, 107, -127, -78, 113, 100, -38, -117, -8, -21, ar.m, 75, 112, 86, -99, 53, 30, 36, ar.l, 94, 99, 88, -47, -94, 37, 34, 124, HttpTokens.SEMI_COLON, 1, Framer.ENTER_FRAME_PREFIX, Framer.EXIT_FRAME_PREFIX, -121, -44, 0, 70, 87, -97, -45, 39, 82, 76, 54, 2, -25, -96, -60, -56, -98, -22, -65, -118, -46, 64, -57, 56, -75, -93, -9, -14, -50, -7, 97, 21, -95, -32, -82, 93, -92, -101, 52, JSONLexer.EOI, 85, -83, -109, Framer.STDERR_FRAME_PREFIX, 48, -11, -116, -79, -29, 29, -10, -30, 46, -126, 102, -54, 96, -64, 41, 35, -85, 13, 83, 78, 111, -43, -37, 55, 69, -34, -3, -114, 47, 3, -1, 106, 114, 109, 108, 91, 81, -115, 27, -81, -110, -69, -35, -68, ByteCompanionObject.MAX_VALUE, 17, -39, 92, 65, 31, 16, 90, -40, 10, -63, Framer.STDOUT_FRAME_PREFIX, -120, -91, -51, 123, -67, Framer.STDIN_FRAME_PREFIX, 116, -48, 18, -72, -27, -76, -80, -119, 105, -105, 74, 12, -106, 119, 126, 101, -71, -15, 9, -59, 110, -58, -124, 24, -16, 125, -20, HttpTokens.COLON, -36, 77, HttpTokens.SPACE, 121, -18, Framer.STDIN_REQUEST_FRAME_PREFIX, 62, -41, -53, 57, 72};
    private static final int[] CK = {462357, 472066609, 943670861, 1415275113, 1886879365, -1936483679, -1464879427, -993275175, -521670923, -66909679, 404694573, 876298825, 1347903077, 1819507329, -2003855715, -1532251463, -1060647211, -589042959, -117504499, 337322537, 808926789, 1280531041, 1752135293, -2071227751, -1599623499, -1128019247, -656414995, -184876535, 269950501, 741554753, 1213159005, 1684763257};

    /* JADX WARN: Invalid debug info offset */
    private static int ROL(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static int ansio2i(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0049
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void main(java.lang.String[] r21) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.oscca.SM4.main(java.lang.String[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public static final int sm4_cbc_decrypt(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3, byte[] bArr4) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static final int sm4_cbc_encrypt(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2, byte[] bArr4) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int sm4_decrypt(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static void sm4_decrypt_rk(byte[] bArr, int i, int[] iArr, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static void sm4_decrypt_rk(byte[] bArr, int[] iArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static final int sm4_ecb_decrypt(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static final int sm4_ecb_encrypt(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int sm4_encrypt(byte[] bArr, byte[] bArr2, int i, byte[] bArr3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static void sm4_encrypt_rk(byte[] bArr, int i, int[] iArr, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static void sm4_encrypt_rk(byte[] bArr, int[] iArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void sm4_key_exp(byte[] bArr, int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static int trans0(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static int trans1(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static int trans2(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static final void validation() {
    }
}
