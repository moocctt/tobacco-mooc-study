package cn.com.infosec.mobile.android.framework.crypto.impl.gm;

import com.umeng.commonsdk.proguard.ar;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM3Digest {
    public static final int DIGEST_LENGTH = 32;
    private long currentLen;
    private int currentPos;
    private int[] H = new int[8];
    private final byte[] msg = new byte[64];
    private final boolean debug = false;

    public SM3Digest() {
        reset();
    }

    private final int FF_0_15(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    private final int FF_16_63(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    private final int GG_0_15(int i, int i2, int i3) {
        return FF_0_15(i, i2, i3);
    }

    private final int GG_16_63(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    public static void main(String[] strArr) {
        new SM3Digest();
    }

    private final int p0(int i) {
        return rotl(i, 17) ^ (rotl(i, 9) ^ i);
    }

    private final int p1(int i) {
        return rotl(i, 23) ^ (rotl(i, 15) ^ i);
    }

    private final void putInt(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    private final int rotl(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    private static final String toHexString(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < bArr.length; i++) {
            stringBuffer.append("0123456789ABCDEF".charAt((bArr[i] >> 4) & 15));
            stringBuffer.append("0123456789ABCDEF".charAt(bArr[i] & ar.m));
        }
        return stringBuffer.toString();
    }

    public final void digest(byte[] bArr) {
        digest(bArr, 0);
    }

    public final int getDigestLength() {
        return 32;
    }

    public final void reset() {
        int[] iArr = this.H;
        iArr[7] = 1937774191;
        iArr[6] = 1226093241;
        iArr[5] = 388252375;
        iArr[4] = -628488704;
        iArr[3] = -1452330820;
        iArr[2] = 372324522;
        iArr[1] = -477237683;
        iArr[0] = -1325724082;
        int i = 0;
        while (true) {
            byte[] bArr = this.msg;
            if (i >= bArr.length) {
                this.currentPos = 0;
                this.currentLen = 0L;
                return;
            } else {
                bArr[i] = 0;
                i++;
            }
        }
    }

    public final void update(byte[] bArr, int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            update(bArr[i3]);
        }
    }

    public final void digest(byte[] bArr, int i) {
        long j = this.currentLen;
        update(ByteCompanionObject.MIN_VALUE);
        while (this.currentPos != 56) {
            update((byte) 0);
        }
        update((byte) (j >> 56));
        update((byte) (j >> 48));
        update((byte) (j >> 40));
        update((byte) (j >> 32));
        update((byte) (j >> 24));
        update((byte) (j >> 16));
        update((byte) (j >> 8));
        update((byte) j);
        putInt(bArr, i, this.H[7]);
        putInt(bArr, i + 4, this.H[6]);
        putInt(bArr, i + 8, this.H[5]);
        putInt(bArr, i + 12, this.H[4]);
        putInt(bArr, i + 16, this.H[3]);
        putInt(bArr, i + 20, this.H[2]);
        putInt(bArr, i + 24, this.H[1]);
        putInt(bArr, i + 28, this.H[0]);
        reset();
    }

    public final void update(byte[] bArr) {
        for (byte b : bArr) {
            update(b);
        }
    }

    public final void update(byte b) {
        byte[] bArr = this.msg;
        int i = this.currentPos;
        int i2 = i + 1;
        this.currentPos = i2;
        bArr[i] = b;
        this.currentLen += 8;
        if (i2 == 64) {
            perform();
            this.currentPos = 0;
        }
    }

    private final void perform() {
        int i;
        char c;
        int i2;
        int iRotl;
        int iFF_16_63;
        int i3;
        int iGG_16_63;
        int[] iArr = new int[68];
        int i4 = 64;
        int[] iArr2 = new int[64];
        int[] iArr3 = new int[8];
        int i5 = 0;
        while (true) {
            i = 16;
            c = 3;
            if (i5 >= 16) {
                break;
            }
            byte[] bArr = this.msg;
            int i6 = i5 * 4;
            iArr[i5] = ((bArr[i6 + 1] & 255) << 16) | ((bArr[i6] & 255) << 24) | ((bArr[i6 + 2] & 255) << 8) | (bArr[i6 + 3] & 255);
            i5++;
        }
        int i7 = 16;
        while (true) {
            i2 = 7;
            if (i7 >= 68) {
                break;
            }
            iArr[i7] = (rotl(iArr[i7 - 13], 7) ^ p1((iArr[i7 - 16] ^ iArr[i7 - 9]) ^ rotl(iArr[i7 - 3], 15))) ^ iArr[i7 - 6];
            i7++;
        }
        for (int i8 = 0; i8 < 64; i8++) {
            iArr2[i8] = iArr[i8] ^ iArr[i8 + 4];
        }
        for (int i9 = 0; i9 < 8; i9++) {
            iArr3[i9] = this.H[i9];
        }
        int i10 = 0;
        while (i10 < i4) {
            if (i10 < i) {
                iRotl = rotl(rotl(iArr3[i2], 12) + iArr3[c] + rotl(2043430169, i10), i2);
            } else {
                iRotl = rotl(rotl(iArr3[i2], 12) + iArr3[c] + rotl(2055708042, i10), i2);
            }
            int iRotl2 = rotl(iArr3[i2], 12) ^ iRotl;
            if (i10 < i) {
                iFF_16_63 = FF_0_15(iArr3[i2], iArr3[6], iArr3[5]) + iArr3[4] + iRotl2;
                i3 = iArr2[i10];
            } else {
                iFF_16_63 = FF_16_63(iArr3[i2], iArr3[6], iArr3[5]) + iArr3[4] + iRotl2;
                i3 = iArr2[i10];
            }
            int i11 = iFF_16_63 + i3;
            if (i10 < i) {
                iGG_16_63 = GG_0_15(iArr3[c], iArr3[2], iArr3[1]) + iArr3[0] + iRotl + iArr[i10];
            } else {
                iGG_16_63 = GG_16_63(iArr3[c], iArr3[2], iArr3[1]) + iArr3[0] + iRotl + iArr[i10];
            }
            iArr3[4] = iArr3[5];
            iArr3[5] = rotl(iArr3[6], 9);
            iArr3[6] = iArr3[7];
            iArr3[7] = i11;
            iArr3[0] = iArr3[1];
            iArr3[1] = rotl(iArr3[2], 19);
            iArr3[2] = iArr3[3];
            iArr3[3] = p0(iGG_16_63);
            i10++;
            i4 = 64;
            i = 16;
            c = 3;
            i2 = 7;
        }
        for (int i12 = 0; i12 < 8; i12++) {
            int[] iArr4 = this.H;
            iArr4[i12] = iArr4[i12] ^ iArr3[i12];
        }
    }
}
