package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SerpentEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    static final int PHI = -1640531527;
    static final int ROUNDS = 32;
    private int X0;
    private int X1;
    private int X2;
    private int X3;
    private boolean encrypting;
    private int[] wKey;

    /* JADX WARN: Invalid debug info offset */
    private void LT() {
    }

    /* JADX WARN: Invalid debug info offset */
    private int bytesToWord(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib0(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib1(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib2(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib3(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib4(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib5(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib6(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ib7(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void inverseLT() {
    }

    /* JADX WARN: Invalid debug info offset */
    private int[] makeWorkingKey(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private int rotateLeft(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int rotateRight(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb0(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb1(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb2(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb3(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb4(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb5(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb6(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sb7(int i, int i2, int i3, int i4) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void wordToBytes(int i, byte[] bArr, int i2) {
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
