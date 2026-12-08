package cn.com.infosec.jce.oscca;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM3 {
    public static final int DIGEST_LENGTH = 32;
    private int[] H;
    private long currentLen;
    private int currentPos;
    private final boolean debug;
    private final byte[] msg;

    /* JADX WARN: Invalid debug info offset */
    private final int FF_0_15(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int FF_16_63(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int GG_0_15(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int GG_16_63(int i, int i2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] SM3Digest(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private final int p0(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final int p1(int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private final void perform() {
    }

    /* JADX WARN: Invalid debug info offset */
    private final void putInt(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private final int rotl(int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private static final String toHexString(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final void digest(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final void digest(byte[] bArr, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final int getDigestLength() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public final void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public final void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final void update(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final void update(byte[] bArr, int i, int i2) {
    }
}
