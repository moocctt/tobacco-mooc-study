package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import com.alibaba.fastjson.parser.JSONLexer;
import com.facebook.stetho.dumpapp.Framer;
import com.umeng.commonsdk.proguard.ar;
import kotlin.jvm.internal.ByteCompanionObject;
import org.eclipse.jetty.http.HttpTokens;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RC2Engine implements BlockCipher {
    private static final int BLOCK_SIZE = 8;
    private static byte[] piTable = {-39, Framer.EXIT_FRAME_PREFIX, -7, -60, 25, -35, -75, -19, 40, -23, -3, 121, 74, -96, -40, -99, -58, 126, 55, -125, 43, 118, 83, -114, 98, 76, 100, -120, 68, -117, -5, -94, 23, -102, 89, -11, -121, -77, 79, 19, 97, 69, 109, -115, 9, -127, 125, Framer.STDERR_FRAME_PREFIX, -67, -113, 64, -21, -122, -73, 123, 11, -16, -107, Framer.ENTER_FRAME_PREFIX, 34, 92, 107, 78, -126, 84, -42, 101, -109, -50, 96, -78, 28, 115, 86, -64, 20, -89, -116, -15, -36, 18, 117, -54, 31, HttpTokens.SEMI_COLON, -66, -28, -47, 66, 61, -44, 48, -93, 60, -74, 38, 111, -65, ar.l, -38, 70, 105, 7, 87, 39, -14, 29, -101, -68, -108, 67, 3, -8, 17, -57, -10, -112, -17, 62, -25, 6, -61, -43, 47, -56, 102, 30, -41, 8, -24, -22, -34, ByteCompanionObject.MIN_VALUE, 82, -18, -9, -124, -86, 114, -84, 53, 77, 106, 42, -106, JSONLexer.EOI, -46, 113, 90, 21, 73, 116, 75, -97, -48, 94, 4, 24, -92, -20, -62, -32, 65, 110, ar.m, 81, -53, -52, 36, -111, -81, 80, -95, -12, 112, 57, -103, 124, HttpTokens.COLON, -123, 35, -72, -76, 122, -4, 2, 54, 91, 37, 85, -105, Framer.STDOUT_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 93, -6, -104, -29, -118, -110, -82, 5, -33, 41, 16, 103, 108, -70, -55, -45, 0, -26, -49, -31, -98, -88, 44, 99, 22, 1, 63, 88, -30, -119, -87, 13, 56, 52, 27, -85, 51, -1, -80, -69, 72, 12, Framer.STDIN_REQUEST_FRAME_PREFIX, -71, -79, -51, 46, -59, -13, -37, 71, -27, -91, -100, 119, 10, -90, HttpTokens.SPACE, 104, -2, ByteCompanionObject.MAX_VALUE, -63, -83};
    private boolean encrypting;
    private int[] workingKey;

    /* JADX WARN: Invalid debug info offset */
    private void decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int[] generateWorkingKey(byte[] bArr, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private int rotateWordLeft(int i, int i2) {
        return 0;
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

    @Override // cn.com.infosec.crypto.BlockCipher
    public void reset() {
    }
}
