package cn.com.infosec.mobile.android.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Process;
import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import cn.com.infosec.mobile.android.result.Result;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.CertificateException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class KeyStoreUtil {
    private Context context;
    private byte[] deviceSignBytes;

    private static class KeyStoreTool {
        private static final KeyStoreUtil instance = new KeyStoreUtil();

        private KeyStoreTool() {
        }
    }

    private boolean checkSign(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        try {
            this.deviceSignBytes = Base64.decode(getDeviceInfoSign(str), 2);
            return verify(str, getDeviceInfo().getBytes(), this.deviceSignBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private String getDeviceInfo() {
        return Build.MODEL + "/" + Build.MANUFACTURER + "/" + Build.BRAND + "/" + Build.HARDWARE + "/" + String.valueOf(Process.myUid());
    }

    private String getDeviceInfoSign(String str) {
        return this.context.getSharedPreferences(str, 0).getString("DEVICE_INFO_SIGN", null);
    }

    public static KeyStoreUtil getInstance(Context context) {
        KeyStoreTool.instance.context = context;
        return KeyStoreTool.instance;
    }

    public static void getKeyPair(String str) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(IHSM.EC, "AndroidKeyStore");
        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder(str, 12).setDigests("SHA-256", "SHA-512").build());
        keyPairGenerator.generateKeyPair();
    }

    private SharedPreferences getUserSP(String str) {
        return this.context.getSharedPreferences(str, 0);
    }

    public static byte[] sign(String str, byte[] bArr) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry(str, null);
        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
            return null;
        }
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(((KeyStore.PrivateKeyEntry) entry).getPrivateKey());
        signature.update(bArr);
        return signature.sign();
    }

    public static boolean verify(String str, byte[] bArr, byte[] bArr2) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, UnrecoverableEntryException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        KeyStore.Entry entry = keyStore.getEntry(str, null);
        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
            return false;
        }
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initVerify(((KeyStore.PrivateKeyEntry) entry).getCertificate());
        signature.update(bArr);
        return signature.verify(bArr2);
    }

    public Result initCheck(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return new Result(Result.OPERATION_SUCCEED);
        }
        if (TextUtils.isEmpty(getDeviceInfoSign(str))) {
            String deviceInfo = getDeviceInfo();
            try {
                getKeyPair(str);
                byte[] bArrSign = sign(str, deviceInfo.getBytes());
                this.deviceSignBytes = bArrSign;
                String strEncodeToString = Base64.encodeToString(bArrSign, 2);
                SharedPreferences.Editor editorEdit = getUserSP(str).edit();
                editorEdit.putString("DEVICE_INFO_SIGN", strEncodeToString);
                editorEdit.commit();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return !checkSign(str) ? new Result(Result.ILLEGAL_COPYING_ERROR, "initCheck方法，checkSign非法拷贝异常") : new Result(Result.OPERATION_SUCCEED);
    }

    private KeyStoreUtil() {
        this.deviceSignBytes = new byte[0];
    }
}
