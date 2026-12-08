package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import com.tencent.smtt.sdk.TbsListener;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NoekeonEngine implements BlockCipher {
    private static final int genericSize = 16;
    private static final int[] nullVector = new int[4];
    private static final int[] roundConstants = {128, 27, 54, 108, TbsListener.ErrorCode.INCR_UPDATE_ERROR, 171, 77, 154, 47, 94, 188, 99, 198, 151, 53, 106, TbsListener.ErrorCode.COPY_FAIL};
    private boolean _forEncryption;
    private boolean _initialised;
    private int[] decryptKeys;
    private int[] state;
    private int[] subKeys;

    /* JADX WARN: Invalid debug info offset */
    private int bytesToIntBig(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void gamma(int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void intToBytesBig(int i, byte[] bArr, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void pi1(int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void pi2(int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int rotl(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void setKey(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void theta(int[] iArr, int[] iArr2) {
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
