package cn.com.infosec.jce.provider.fastparser;

import cn.com.infosec.asn1.DERObject;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DerUtil {
    public static boolean debug;
    public static final byte[] OID_PKCS7 = {42, -122, 72, -122, -9, 13, 1, 7};
    public static final byte[] OID_Data = {42, -122, 72, -122, -9, 13, 1, 7, 1};
    public static final byte[] OID_SignedData = {42, -122, 72, -122, -9, 13, 1, 7, 2};
    public static final byte[] OID_EnvelopedData = {42, -122, 72, -122, -9, 13, 1, 7, 3};
    public static final byte[] OID_SignedAndEnvelopedData = {42, -122, 72, -122, -9, 13, 1, 7, 4};
    public static final byte[] OID_DigestedData = {42, -122, 72, -122, -9, 13, 1, 7, 5};
    public static final byte[] OID_EncryptedData = {42, -122, 72, -122, -9, 13, 1, 7, 6};

    /* JADX WARN: Invalid debug info offset */
    public static void computeOffset(byte[] bArr, Item item, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] copyByteArray(byte[] bArr, Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int getContentType(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public static DERObject getDerObject(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] getItemData(byte[] bArr, Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static byte[] getItemDataAndTag(byte[] bArr, Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static boolean isByteArrayEquals(byte[] bArr, byte[] bArr2) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isEqual(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isNumberEqual(byte[] bArr, byte[] bArr2) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private static boolean isNumberEquals(byte[] bArr, byte[] bArr2) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public static void parseSequence(byte[] bArr, int i, int i2, List list) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void parseSequence(byte[] bArr, Item item, List list) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void printBytes(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void printBytes(byte[] bArr, int i, int i2, int i3) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void printItem(byte[] bArr, Item item) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void printItemAndTag(byte[] bArr, Item item) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static String toDERObjectIdentifier(byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static int toInt(byte[] bArr, int i, int i2) {
        return 0;
    }
}
