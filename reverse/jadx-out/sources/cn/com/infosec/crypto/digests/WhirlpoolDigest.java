package cn.com.infosec.crypto.digests;

import android.support.v7.widget.helper.ItemTouchHelper;
import cn.com.bouncycastle.tls.CipherSuite;
import cn.com.infosec.crypto.ExtendedDigest;
import com.gensee.doc.IDocMsg;
import com.tencent.smtt.sdk.TbsListener;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public final class WhirlpoolDigest implements ExtendedDigest {
    private static final int BITCOUNT_ARRAY_SIZE = 32;
    private static final int BYTE_LENGTH = 64;
    private static final int DIGEST_LENGTH_BYTES = 64;
    private static final short[] EIGHT;
    private static final int REDUCTION_POLYNOMIAL = 285;
    private static final int ROUNDS = 10;
    private long[] _K;
    private long[] _L;
    private short[] _bitCount;
    private long[] _block;
    private byte[] _buffer;
    private int _bufferPos;
    private long[] _hash;
    private final long[] _rc;
    private long[] _state;
    private static final int[] SBOX = {24, 35, 198, TbsListener.ErrorCode.INSTALL_SUCCESS_AND_RELEASE_LOCK, 135, 184, 1, 79, 54, 166, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 245, TbsListener.ErrorCode.THREAD_INIT_ERROR, 111, 145, 82, 96, 188, 155, 142, 163, 12, TbsListener.ErrorCode.DOWNLOAD_RETRYTIMES302_EXCEED, 53, 29, 224, TbsListener.ErrorCode.COPY_EXCEPTION, CipherSuite.TLS_DH_RSA_WITH_CAMELLIA_256_CBC_SHA256, 46, 75, 254, 87, 21, 119, 55, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 159, 240, 74, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 88, 201, 41, 10, 177, 160, 107, 133, 189, 93, 16, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE, 203, 62, 5, 103, TbsListener.ErrorCode.INCR_ERROR_DETAIL, 39, 65, 139, 167, TbsListener.ErrorCode.DOWNLOAD_THROWABLE, 149, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 251, TbsListener.ErrorCode.TPATCH_FAIL, 124, 102, TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, 23, 71, 158, 202, 45, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_128_CBC_SHA256, 7, 173, 90, IDocMsg.DOC_DOC_OPEN, 51, 99, 2, 170, 113, 200, 25, 73, TbsListener.ErrorCode.INCR_UPDATE_FAIL, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, TbsListener.ErrorCode.HOST_CONTEXT_IS_NULL, 91, 136, 154, 38, 50, 176, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 15, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 128, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA256, 205, 52, 72, 255, 122, 144, 95, 32, 104, 26, 174, 180, 84, 147, 34, 100, TbsListener.ErrorCode.TPATCH_BACKUP_NOT_VALID, 115, 18, 64, 8, CipherSuite.TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA256, TbsListener.ErrorCode.TPATCH_INSTALL_SUCCESS, TbsListener.ErrorCode.RENAME_EXCEPTION, 161, 141, 61, 151, 0, 207, 43, 118, 130, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 27, 181, 175, 106, 80, 69, TbsListener.ErrorCode.DOWNLOAD_FAILED_FOR_PREINIT_CALLBACK, 48, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 63, 85, 162, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 101, CipherSuite.TLS_RSA_WITH_CAMELLIA_128_CBC_SHA256, 47, 192, TbsListener.ErrorCode.UNLZMA_FAIURE, 28, 253, 77, 146, 117, 6, 138, 178, TbsListener.ErrorCode.RENAME_SUCCESS, 14, 31, 98, TbsListener.ErrorCode.COPY_FAIL, 168, 150, 249, CipherSuite.TLS_DH_anon_WITH_CAMELLIA_256_CBC_SHA256, 37, 89, 132, 114, 57, 76, 94, 120, 56, 140, TbsListener.ErrorCode.DEXOPT_EXCEPTION, 165, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 97, 179, 33, 156, 30, 67, 199, 252, 4, 81, 153, 109, 13, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 126, 36, 59, 171, 206, 17, 143, 78, 183, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 60, 129, 148, 247, 185, 19, 44, 211, TbsListener.ErrorCode.RENAME_FAIL, 110, CipherSuite.TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA256, 3, 86, 68, 127, 169, 42, 187, 193, 83, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, 11, 157, 108, 49, 116, 246, 70, 172, 137, 20, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 22, 58, 105, 9, 112, 182, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 237, 204, 66, 152, 164, 40, 92, 248, 134};
    private static final long[] C0 = new long[256];
    private static final long[] C1 = new long[256];
    private static final long[] C2 = new long[256];
    private static final long[] C3 = new long[256];
    private static final long[] C4 = new long[256];
    private static final long[] C5 = new long[256];
    private static final long[] C6 = new long[256];
    private static final long[] C7 = new long[256];

    /* JADX WARN: Invalid debug info offset */
    public WhirlpoolDigest() {
    }

    /* JADX WARN: Invalid debug info offset */
    public WhirlpoolDigest(WhirlpoolDigest whirlpoolDigest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private long bytesToLongFromBuffer(byte[] bArr, int i) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void convertLongToByteArray(long j, byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] copyBitLength() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void finish() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void increment() {
    }

    /* JADX WARN: Invalid debug info offset */
    private int maskWithReductionPolynomial(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private long packIntoLong(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private void processFilledBuffer(byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public String getAlgorithmName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.ExtendedDigest
    public int getByteLength() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public int getDigestSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void processBlock() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void update(byte[] bArr, int i, int i2) {
    }

    static {
        short[] sArr = new short[32];
        EIGHT = sArr;
        sArr[31] = 8;
    }
}
