package cn.com.infosec.crypto.digests;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RIPEMD256Digest extends GeneralDigest {
    private static final int DIGEST_LENGTH = 32;
    private int H0;
    private int H1;
    private int H2;
    private int H3;
    private int H4;
    private int H5;
    private int H6;
    private int H7;
    private int[] X;
    private int xOff;

    /* JADX WARN: Invalid debug info offset */
    public RIPEMD256Digest() {
    }

    /* JADX WARN: Invalid debug info offset */
    public RIPEMD256Digest(RIPEMD256Digest rIPEMD256Digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private final int F1(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int F2(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int F3(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int F4(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int FF1(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int FF2(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int FF3(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int FF4(int i, int i2, int i3, int i4, int i5, int i6) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int RL(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int f1(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int f2(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int f3(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int f4(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void unpackWord(int i, byte[] bArr, int i2) {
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
    @Override // cn.com.infosec.crypto.Digest
    public int getDigestSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.digests.GeneralDigest
    protected void processBlock() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.digests.GeneralDigest
    protected void processLength(long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.digests.GeneralDigest
    protected void processWord(byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.digests.GeneralDigest, cn.com.infosec.crypto.Digest
    public void reset() {
    }
}
