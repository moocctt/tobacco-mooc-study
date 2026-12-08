package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.CipherParameters;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CamelliaEngine implements BlockCipher {
    private static final int BLOCK_SIZE = 16;
    private static final long MASK32 = 4294967295L;
    private static final long MASK8 = 255;
    private static final long SIGMA1 = -6872943284670656373L;
    private static final long SIGMA2 = -5297666545706961998L;
    private static final long SIGMA3 = -4112007255848680770L;
    private static final long SIGMA4 = 6124705990439038748L;
    private static final long SIGMA5 = 1217423232700263709L;
    private static final long SIGMA6 = -5740250305213840899L;
    private final byte[] SBOX1;
    private final byte[] SBOX2;
    private final byte[] SBOX3;
    private final byte[] SBOX4;
    private long _k1;
    private long _k10;
    private long _k11;
    private long _k12;
    private long _k13;
    private long _k14;
    private long _k15;
    private long _k16;
    private long _k17;
    private long _k18;
    private long _k19;
    private long _k2;
    private long _k20;
    private long _k21;
    private long _k22;
    private long _k23;
    private long _k24;
    private long _k3;
    private long _k4;
    private long _k5;
    private long _k6;
    private long _k7;
    private long _k8;
    private long _k9;
    private long _ke1;
    private long _ke2;
    private long _ke3;
    private long _ke4;
    private long _ke5;
    private long _ke6;
    private boolean _keyIs128;
    private long _kw1;
    private long _kw2;
    private long _kw3;
    private long _kw4;
    private boolean initialised;

    /* JADX WARN: Invalid debug info offset */
    private long bytesToWord(byte[] bArr, int i) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private long f(long j, long j2) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private long fl(long j, long j2) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private long flInv(long j, long j2) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private long lRot128high(long j, long j2, int i) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private long lRot128low(long j, long j2, int i) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private int lRot32(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte lRot8(byte b, int i) {
        return (byte) 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int processBlock128(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int processBlock192or256(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void setKey(boolean z, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void wordToBytes(long j, byte[] bArr, int i) {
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
