package cn.com.infosec.crypto.engines;

import android.support.v7.widget.helper.ItemTouchHelper;
import cn.com.bouncycastle.tls.CipherSuite;
import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import com.alibaba.fastjson.parser.JSONLexer;
import com.facebook.stetho.dumpapp.Framer;
import com.tencent.smtt.sdk.TbsListener;
import com.umeng.commonsdk.proguard.ar;
import kotlin.jvm.internal.ByteCompanionObject;
import org.eclipse.jetty.http.HttpTokens;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RijndaelEngine implements BlockCipher {
    private static final int MAXKC = 64;
    private static final int MAXROUNDS = 14;
    private long A0;
    private long A1;
    private long A2;
    private long A3;
    private int BC;
    private long BC_MASK;
    private int ROUNDS;
    private int blockBits;
    private boolean forEncryption;
    private byte[] shifts0SC;
    private byte[] shifts1SC;
    private long[][] workingKey;
    private static final byte[] logtable = {0, 0, 25, 1, Framer.STDERR_FRAME_PREFIX, 2, JSONLexer.EOI, -58, 75, -57, 27, 104, 51, -18, -33, 3, 100, 4, -32, ar.l, 52, -115, -127, -17, 76, 113, 8, -56, -8, 105, 28, -63, 125, -62, 29, -75, -7, -71, 39, 106, 77, -28, -90, 114, -102, -55, 9, Framer.EXIT_FRAME_PREFIX, 101, 47, -118, 5, Framer.ENTER_FRAME_PREFIX, ar.m, -31, 36, 18, -16, -126, 69, 53, -109, -38, -114, -106, -113, -37, -67, 54, -48, -50, -108, 19, 92, -46, -15, 64, 70, -125, 56, 102, -35, -3, 48, -65, 6, -117, 98, -77, 37, -30, -104, 34, -120, -111, 16, 126, 110, 72, -61, -93, -74, 30, 66, HttpTokens.COLON, 107, 40, 84, -6, -123, 61, -70, 43, 121, 10, 21, -101, -97, 94, -54, 78, -44, -84, -27, -13, 115, -89, 87, -81, 88, -88, 80, -12, -22, -42, 116, 79, -82, -23, -43, -25, -26, -83, -24, 44, -41, 117, 122, -21, 22, 11, -11, 89, -53, Framer.STDIN_REQUEST_FRAME_PREFIX, -80, -100, -87, 81, -96, ByteCompanionObject.MAX_VALUE, 12, -10, 111, 23, -60, 73, -20, -40, 67, 31, Framer.STDIN_FRAME_PREFIX, -92, 118, 123, -73, -52, -69, 62, 90, -5, 96, -79, -122, HttpTokens.SEMI_COLON, 82, -95, 108, -86, 85, 41, -99, -105, -78, -121, -112, 97, -66, -36, -4, -68, -107, -49, -51, 55, 63, 91, -47, 83, 57, -124, 60, 65, -94, 109, 71, 20, 42, -98, 93, 86, -14, -45, -85, 68, 17, -110, -39, 35, HttpTokens.SPACE, 46, -119, -76, 124, -72, 38, 119, -103, -29, -91, 103, 74, -19, -34, -59, Framer.STDOUT_FRAME_PREFIX, -2, 24, 13, 99, -116, ByteCompanionObject.MIN_VALUE, -64, -9, 112, 7};
    private static final byte[] aLogtable = {0, 3, 5, ar.m, 17, 51, 85, -1, JSONLexer.EOI, 46, 114, -106, -95, -8, 19, 53, Framer.STDIN_REQUEST_FRAME_PREFIX, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, Framer.STDOUT_FRAME_PREFIX, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, HttpTokens.SEMI_COLON, 77, -41, 98, -90, -15, 8, 24, 40, Framer.EXIT_FRAME_PREFIX, -120, -125, -98, -71, -48, 107, -67, -36, ByteCompanionObject.MAX_VALUE, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, HttpTokens.SPACE, 96, -96, -5, 22, HttpTokens.COLON, 78, -46, 109, -73, -62, 93, -25, Framer.STDERR_FRAME_PREFIX, 86, -6, 21, 63, 65, -61, 94, -30, 61, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, ByteCompanionObject.MIN_VALUE, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, Framer.ENTER_FRAME_PREFIX, 99, -91, -12, 7, 9, 27, Framer.STDIN_FRAME_PREFIX, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, ar.l, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1, 3, 5, ar.m, 17, 51, 85, -1, JSONLexer.EOI, 46, 114, -106, -95, -8, 19, 53, Framer.STDIN_REQUEST_FRAME_PREFIX, -31, 56, 72, -40, 115, -107, -92, -9, 2, 6, 10, 30, 34, 102, -86, -27, 52, 92, -28, 55, 89, -21, 38, 106, -66, -39, 112, -112, -85, -26, Framer.STDOUT_FRAME_PREFIX, 83, -11, 4, 12, 20, 60, 68, -52, 79, -47, 104, -72, -45, 110, -78, -51, 76, -44, 103, -87, -32, HttpTokens.SEMI_COLON, 77, -41, 98, -90, -15, 8, 24, 40, Framer.EXIT_FRAME_PREFIX, -120, -125, -98, -71, -48, 107, -67, -36, ByteCompanionObject.MAX_VALUE, -127, -104, -77, -50, 73, -37, 118, -102, -75, -60, 87, -7, 16, 48, 80, -16, 11, 29, 39, 105, -69, -42, 97, -93, -2, 25, 43, 125, -121, -110, -83, -20, 47, 113, -109, -82, -23, HttpTokens.SPACE, 96, -96, -5, 22, HttpTokens.COLON, 78, -46, 109, -73, -62, 93, -25, Framer.STDERR_FRAME_PREFIX, 86, -6, 21, 63, 65, -61, 94, -30, 61, 71, -55, 64, -64, 91, -19, 44, 116, -100, -65, -38, 117, -97, -70, -43, 100, -84, -17, 42, 126, -126, -99, -68, -33, 122, -114, -119, ByteCompanionObject.MIN_VALUE, -101, -74, -63, 88, -24, 35, 101, -81, -22, 37, 111, -79, -56, 67, -59, 84, -4, 31, Framer.ENTER_FRAME_PREFIX, 99, -91, -12, 7, 9, 27, Framer.STDIN_FRAME_PREFIX, 119, -103, -80, -53, 70, -54, 69, -49, 74, -34, 121, -117, -122, -111, -88, -29, 62, 66, -58, 81, -13, ar.l, 18, 54, 90, -18, 41, 123, -115, -116, -113, -118, -123, -108, -89, -14, 13, 23, 57, 75, -35, 124, -124, -105, -94, -3, 28, 36, 108, -76, -57, 82, -10, 1};
    private static final byte[] S = {99, 124, 119, 123, -14, 107, 111, -59, 48, 1, 103, 43, -2, -41, -85, 118, -54, -126, -55, 125, -6, 89, 71, -16, -83, -44, -94, -81, -100, -92, 114, -64, -73, -3, -109, 38, 54, 63, -9, -52, 52, -91, -27, -15, 113, -40, Framer.STDOUT_FRAME_PREFIX, 21, 4, -57, 35, -61, 24, -106, 5, -102, 7, 18, ByteCompanionObject.MIN_VALUE, -30, -21, 39, -78, 117, 9, -125, 44, JSONLexer.EOI, 27, 110, 90, -96, 82, HttpTokens.SEMI_COLON, -42, -77, 41, -29, 47, -124, 83, -47, 0, -19, HttpTokens.SPACE, -4, -79, 91, 106, -53, -66, 57, 74, 76, 88, -49, -48, -17, -86, -5, 67, 77, 51, -123, 69, -7, 2, ByteCompanionObject.MAX_VALUE, 80, 60, -97, -88, 81, -93, 64, -113, -110, -99, 56, -11, -68, -74, -38, Framer.ENTER_FRAME_PREFIX, 16, -1, -13, -46, -51, 12, 19, -20, Framer.STDIN_REQUEST_FRAME_PREFIX, -105, 68, 23, -60, -89, 126, 61, 100, 93, 25, 115, 96, -127, 79, -36, 34, 42, -112, -120, 70, -18, -72, 20, -34, 94, 11, -37, -32, Framer.STDERR_FRAME_PREFIX, HttpTokens.COLON, 10, 73, 6, 36, 92, -62, -45, -84, 98, -111, -107, -28, 121, -25, -56, 55, 109, -115, -43, 78, -87, 108, 86, -12, -22, 101, 122, -82, 8, -70, Framer.EXIT_FRAME_PREFIX, 37, 46, 28, -90, -76, -58, -24, -35, 116, 31, 75, -67, -117, -118, 112, 62, -75, 102, 72, 3, -10, ar.l, 97, 53, 87, -71, -122, -63, 29, -98, -31, -8, -104, 17, 105, -39, -114, -108, -101, 30, -121, -23, -50, 85, 40, -33, -116, -95, -119, 13, -65, -26, 66, 104, 65, -103, Framer.STDIN_FRAME_PREFIX, ar.m, -80, 84, -69, 22};
    private static final byte[] Si = {82, 9, 106, -43, 48, 54, -91, 56, -65, 64, -93, -98, -127, -13, -41, -5, 124, -29, 57, -126, -101, 47, -1, -121, 52, -114, 67, 68, -60, -34, -23, -53, 84, 123, -108, Framer.STDERR_FRAME_PREFIX, -90, -62, 35, 61, -18, 76, -107, 11, 66, -6, -61, 78, 8, 46, -95, 102, 40, -39, 36, -78, 118, 91, -94, 73, 109, -117, -47, 37, 114, -8, -10, 100, -122, 104, -104, 22, -44, -92, 92, -52, 93, 101, -74, -110, 108, 112, 72, 80, -3, -19, -71, -38, 94, 21, 70, 87, -89, -115, -99, -124, -112, -40, -85, 0, -116, -68, -45, 10, -9, -28, 88, 5, -72, -77, 69, 6, -48, 44, 30, -113, -54, 63, ar.m, 2, -63, -81, -67, 3, 1, 19, -118, 107, HttpTokens.COLON, -111, 17, 65, 79, 103, -36, -22, -105, -14, -49, -50, -16, -76, -26, 115, -106, -84, 116, 34, -25, -83, 53, -123, -30, -7, 55, -24, 28, 117, -33, 110, 71, -15, JSONLexer.EOI, 113, 29, 41, -59, -119, 111, -73, 98, ar.l, -86, 24, -66, 27, -4, 86, 62, 75, -58, -46, 121, HttpTokens.SPACE, -102, -37, -64, -2, Framer.EXIT_FRAME_PREFIX, -51, 90, -12, 31, -35, -88, 51, -120, 7, -57, Framer.STDOUT_FRAME_PREFIX, -79, 18, 16, 89, 39, ByteCompanionObject.MIN_VALUE, -20, Framer.STDIN_REQUEST_FRAME_PREFIX, 96, 81, ByteCompanionObject.MAX_VALUE, -87, 25, -75, 74, 13, Framer.STDIN_FRAME_PREFIX, -27, 122, -97, -109, -55, -100, -17, -96, -32, HttpTokens.SEMI_COLON, 77, -82, 42, -11, -80, -56, -21, -69, 60, -125, 83, -103, 97, 23, 43, 4, 126, -70, 119, -42, 38, -31, 105, 20, 99, 85, Framer.ENTER_FRAME_PREFIX, 12, 125};
    private static final int[] rcon = {1, 2, 4, 8, 16, 32, 64, 128, 27, 54, 108, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, TbsListener.ErrorCode.COPY_FAIL, 179, TbsListener.ErrorCode.DOWNLOAD_THROWABLE, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 145};
    static byte[][] shifts0 = {new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, 24}, new byte[]{0, 8, 16, HttpTokens.SPACE}, new byte[]{0, 8, 24, HttpTokens.SPACE}};
    static byte[][] shifts1 = {new byte[]{0, 24, 16, 8}, new byte[]{0, HttpTokens.SPACE, 24, 16}, new byte[]{0, 40, HttpTokens.SPACE, 24}, new byte[]{0, 48, 40, 24}, new byte[]{0, 56, 40, HttpTokens.SPACE}};

    /* JADX WARN: Invalid debug info offset */
    public RijndaelEngine() {
    }

    /* JADX WARN: Invalid debug info offset */
    public RijndaelEngine(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void InvMixColumn() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void KeyAddition(long[] jArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void MixColumn() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ShiftRow(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void Substitution(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private long applyS(long j, byte[] bArr) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private final void decryptBlock(long[][] jArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private final void encryptBlock(long[][] jArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private long[][] generateWorkingKey(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0x2(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0x3(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0x9(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0xb(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0xd(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte mul0xe(int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final void packBlock(byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    private long shift(long j, int i) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private final void unpackBlock(byte[] bArr, int i) {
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
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    @Override // cn.com.infosec.crypto.BlockCipher
    public void reset() {
    }
}
