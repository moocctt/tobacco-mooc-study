package cn.com.infosec.crypto.digests;

import cn.com.infosec.crypto.BlockCipher;
import cn.com.infosec.crypto.ExtendedDigest;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class GOST3411Digest implements ExtendedDigest {
    private static final byte[] C2 = {0, -1, 0, -1, 0, -1, 0, -1, -1, 0, -1, 0, -1, 0, -1, 0, 0, -1, -1, 0, -1, 0, 0, -1, -1, 0, 0, 0, -1, -1, 0, -1};
    private static final int DIGEST_LENGTH = 32;
    private byte[][] C;
    private byte[] H;
    private byte[] K;
    private byte[] L;
    private byte[] M;
    byte[] S;
    private byte[] Sum;
    byte[] U;
    byte[] V;
    byte[] W;
    byte[] a;
    private long byteCount;
    private BlockCipher cipher;
    short[] wS;
    short[] w_S;
    private byte[] xBuf;
    private int xBufOff;

    /* JADX WARN: Invalid debug info offset */
    public GOST3411Digest() {
    }

    /* JADX WARN: Invalid debug info offset */
    public GOST3411Digest(GOST3411Digest gOST3411Digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] A(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void E(byte[] bArr, byte[] bArr2, int i, byte[] bArr3, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void LongToBytes(long j, byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] P(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void cpyBytesToShort(byte[] bArr, short[] sArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void cpyShortToBytes(short[] sArr, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void finish() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void fw(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void sumByteArray(byte[] bArr) {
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
    protected void processBlock(byte[] bArr, int i) {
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
}
