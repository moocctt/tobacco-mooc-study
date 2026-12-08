package cn.com.infosec.mobile.android.algorithm;

import android.util.Base64;
import android.util.SparseArray;
import cn.com.infosec.mobile.android.framework.crypto.impl.gm.SM2Impl;
import java.io.IOException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SM2 {
    public String decode(byte[] bArr, byte[] bArr2) {
        try {
            return Base64.encodeToString(decryptWithoutASN(bArr2, bArr), 2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] decrypt(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length <= 0 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        return SM2Impl.decrypt(bArr, bArr2);
    }

    public byte[] decryptWithoutASN(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length <= 0 || bArr2 == null || bArr2.length != 32) {
            return null;
        }
        return SM2Impl.decryptWithoutASN(bArr, bArr2);
    }

    public String encode(byte[] bArr, byte[] bArr2, boolean z) {
        try {
            return Base64.encodeToString(z ? encrypt(bArr2, bArr) : encryptWithoutASN(bArr2, bArr), 2);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public byte[] encrypt(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length <= 0 || bArr2 == null || bArr2.length != 65) {
            return null;
        }
        return SM2Impl.encrypt(bArr, bArr2);
    }

    public byte[] encryptWithoutASN(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length <= 0 || bArr2 == null || bArr2.length != 65) {
            return null;
        }
        return SM2Impl.encryptWithoutASN(bArr, bArr2);
    }

    public SparseArray<byte[]> genKeyPair(String str) {
        return genKeyPair();
    }

    public SparseArray<byte[]> genKeyPair() {
        byte[] bArr = new byte[65];
        byte[] bArr2 = new byte[32];
        SM2Impl.genKeyPair(bArr2, bArr);
        SparseArray<byte[]> sparseArray = new SparseArray<>(2);
        sparseArray.put(0, bArr2);
        sparseArray.put(1, bArr);
        return sparseArray;
    }
}
