package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IDEAEngine implements BlockCipher {
    private static final int BASE = 65537;
    protected static final int BLOCK_SIZE = 8;
    private static final int MASK = 65535;
    private int[] workingKey;

    /* JADX WARN: Invalid debug info offset */
    private int bytesToWord(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int[] expandKey(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private int[] generateWorkingKey(boolean z, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void ideaFunc(int[] iArr, byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int[] invertKey(int[] iArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private int mul(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int mulInv(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void wordToBytes(int i, byte[] bArr, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    int addInv(int i) {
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
    public int processBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    @Override // cn.com.infosec.crypto.BlockCipher
    public void reset() {
    }
}
