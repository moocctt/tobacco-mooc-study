package cn.com.infosec.jce.oscca;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OSCCAMessageDigest {
    private static byte[] abGxGy;

    static {
        byte[] bArr = new byte[32];
        System.arraycopy(SM2Util.gma.toByteArray(), 1, bArr, 0, 32);
        byte[] byteArray = SM2Util.gmb.toByteArray();
        byte[] byteArray2 = SM2Util.gmgx.toByteArray();
        byte[] bArr2 = new byte[32];
        System.arraycopy(SM2Util.gmgy.toByteArray(), 1, bArr2, 0, 32);
        byte[] bArr3 = new byte[byteArray.length + 32 + byteArray2.length + 32];
        abGxGy = bArr3;
        System.arraycopy(bArr, 0, bArr3, 0, 32);
        System.arraycopy(byteArray, 0, abGxGy, 32, byteArray.length);
        int length = byteArray.length + 32;
        System.arraycopy(byteArray2, 0, abGxGy, length, byteArray2.length);
        System.arraycopy(bArr2, 0, abGxGy, length + byteArray2.length, 32);
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] SHADigest(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] SM3Digest(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static byte[] connect(byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static byte[] connect(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }
}
