package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import com.alibaba.fastjson.parser.JSONLexer;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.commonsdk.proguard.ar;
import kotlin.jvm.internal.ByteCompanionObject;
import org.eclipse.jetty.http.HttpTokens;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public final class TwofishEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final int GF256_FDBK = 361;
    private static final int GF256_FDBK_2 = 180;
    private static final int GF256_FDBK_4 = 90;
    private static final int INPUT_WHITEN = 0;
    private static final int MAX_KEY_BITS = 256;
    private static final int MAX_ROUNDS = 16;
    private static final int OUTPUT_WHITEN = 4;
    private static final byte[][] P = {new byte[]{-87, 103, -77, -24, 4, -3, -93, 118, -102, -110, ByteCompanionObject.MIN_VALUE, Framer.EXIT_FRAME_PREFIX, -28, -35, -47, 56, 13, -58, 53, -104, 24, -9, -20, 108, 67, 117, 55, 38, -6, 19, -108, 72, -14, -48, -117, 48, -124, 84, -33, 35, 25, 91, 61, 89, -13, -82, -94, -126, 99, 1, -125, 46, -39, 81, -101, 124, -90, -21, -91, -66, 22, 12, -29, 97, -64, -116, HttpTokens.COLON, -11, 115, 44, 37, 11, -69, 78, -119, 107, 83, 106, -76, -15, -31, -26, -67, 69, -30, -12, -74, 102, -52, -107, 3, 86, -44, 28, 30, -41, -5, -61, -114, -75, -23, -49, -65, -70, -22, 119, 57, -81, 51, -55, 98, 113, -127, 121, 9, -83, 36, -51, -7, -40, -27, -59, -71, 77, 68, 8, -122, -25, -95, 29, -86, -19, 6, 112, -78, -46, 65, 123, -96, 17, Framer.STDOUT_FRAME_PREFIX, -62, 39, -112, HttpTokens.SPACE, -10, 96, -1, -106, 92, -79, -85, -98, -100, 82, 27, Framer.STDIN_REQUEST_FRAME_PREFIX, -109, 10, -17, -111, -123, 73, -18, Framer.STDIN_FRAME_PREFIX, 79, -113, HttpTokens.SEMI_COLON, 71, -121, 109, 70, -42, 62, 105, 100, 42, -50, -53, 47, -4, -105, 5, 122, -84, ByteCompanionObject.MAX_VALUE, -43, JSONLexer.EOI, 75, ar.l, -89, 90, 40, 20, 63, 41, -120, 60, 76, 2, -72, -38, -80, 23, 85, 31, -118, 125, 87, -57, -115, 116, -73, -60, -97, 114, 126, 21, 34, 18, 88, 7, -103, 52, 110, 80, -34, 104, 101, -68, -37, -8, -56, -88, 43, 64, -36, -2, Framer.STDERR_FRAME_PREFIX, -92, -54, 16, Framer.ENTER_FRAME_PREFIX, -16, -45, 93, ar.m, 0, 111, -99, 54, 66, 74, 94, -63, -32}, new byte[]{117, -13, -58, -12, -37, 123, -5, -56, 74, -45, -26, 107, 69, 125, -24, 75, -42, Framer.STDERR_FRAME_PREFIX, -40, -3, 55, 113, -15, -31, 48, ar.m, -8, 27, -121, -6, 6, 63, 94, -70, -82, 91, -118, 0, -68, -99, 109, -63, -79, ar.l, ByteCompanionObject.MIN_VALUE, 93, -46, -43, -96, -124, 7, 20, -75, -112, 44, -93, -78, 115, 76, 84, -110, 116, 54, 81, 56, -80, -67, 90, -4, 96, 98, -106, 108, 66, -9, 16, 124, 40, 39, -116, 19, -107, -100, -57, 36, 70, HttpTokens.SEMI_COLON, 112, -54, -29, -123, -53, 17, -48, -109, -72, -90, -125, HttpTokens.SPACE, -1, -97, 119, -61, -52, 3, 111, 8, -65, 64, -25, 43, -30, 121, 12, -86, -126, 65, HttpTokens.COLON, -22, -71, -28, -102, -92, -105, 126, -38, 122, 23, 102, -108, -95, 29, 61, -16, -34, -77, 11, 114, -89, 28, -17, -47, 83, 62, -113, 51, 38, Framer.STDIN_REQUEST_FRAME_PREFIX, -20, 118, 42, 73, -127, -120, -18, Framer.ENTER_FRAME_PREFIX, -60, JSONLexer.EOI, -21, -39, -59, 57, -103, -51, -83, Framer.STDOUT_FRAME_PREFIX, -117, 1, 24, 35, -35, 31, 78, Framer.STDIN_FRAME_PREFIX, -7, 72, 79, -14, 101, -114, Framer.EXIT_FRAME_PREFIX, 92, 88, 25, -115, -27, -104, 87, 103, ByteCompanionObject.MAX_VALUE, 5, 100, -81, 99, -74, -2, -11, -73, 60, -91, -50, -23, 104, 68, -32, 77, 67, 105, 41, 46, -84, 21, 89, -88, 10, -98, 110, 71, -33, 52, 53, 106, -49, -36, 34, -55, -64, -101, -119, -44, -19, -85, 18, -94, 13, 82, -69, 2, 47, -87, -41, 97, 30, -76, 80, 4, -10, -62, 22, 37, -122, 86, 85, 9, -66, -111}};
    private static final int P_00 = 1;
    private static final int P_01 = 0;
    private static final int P_02 = 0;
    private static final int P_03 = 1;
    private static final int P_04 = 1;
    private static final int P_10 = 0;
    private static final int P_11 = 0;
    private static final int P_12 = 1;
    private static final int P_13 = 1;
    private static final int P_14 = 0;
    private static final int P_20 = 1;
    private static final int P_21 = 1;
    private static final int P_22 = 0;
    private static final int P_23 = 0;
    private static final int P_24 = 0;
    private static final int P_30 = 0;
    private static final int P_31 = 1;
    private static final int P_32 = 1;
    private static final int P_33 = 0;
    private static final int P_34 = 1;
    private static final int ROUNDS = 16;
    private static final int ROUND_SUBKEYS = 8;
    private static final int RS_GF_FDBK = 333;
    private static final int SK_BUMP = 16843009;
    private static final int SK_ROTL = 9;
    private static final int SK_STEP = 33686018;
    private static final int TOTAL_SUBKEYS = 40;
    private boolean encrypting;
    private int[] gMDS0;
    private int[] gMDS1;
    private int[] gMDS2;
    private int[] gMDS3;
    private int[] gSBox;
    private int[] gSubKeys;
    private int k64Cnt;
    private byte[] workingKey;

    /* JADX WARN: Invalid debug info offset */
    private final void Bits32ToBytes(int i, byte[] bArr, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private final int BytesTo32Bits(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int F32(int i, int[] iArr) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int Fe32_0(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int Fe32_3(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int LFSR1(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int LFSR2(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int Mx_X(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int Mx_Y(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int RS_MDS_Encode(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int RS_rem(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int b0(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int b1(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int b2(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int b3(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void setKey(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.BlockCipher
    public String getAlgorithmName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.BlockCipher
    public int getBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.BlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.BlockCipher
    public final int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.BlockCipher
    public void reset() {
    }
}
