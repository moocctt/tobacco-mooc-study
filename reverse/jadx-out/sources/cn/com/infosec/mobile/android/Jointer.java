package cn.com.infosec.mobile.android;

import android.util.Base64;
import cn.com.infosec.mobile.android.otp.InfosecOTP;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Jointer {
    private String PIN;
    private Map<String, Object> cacheMap = new HashMap();
    public int errCode;
    private String userName;

    private byte[] encodeParameters(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                sb.append(URLEncoder.encode(entry.getValue(), str));
                sb.append(Typography.amp);
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("不支持的编码格式: " + str, e);
        }
    }

    private String xtsignCallback(byte[] bArr) {
        XLog.d("Jointer xt native signCallback");
        HashMap map = new HashMap();
        map.put("username", this.userName);
        map.put("initdata", Base64.encodeToString(bArr, 2));
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        if (2 == IMSSdk.getSignAndTokenMode()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(new Random().nextLong());
            int oTPLength = IMSSdk.getOTPLength();
            map.put("password", new InfosecOTP().getOTP(this.userName, this.PIN, "GUOMI", jCurrentTimeMillis / 1000, strValueOf, oTPLength == 0 ? 6 : oTPLength, 60));
            map.put("challenge", strValueOf);
        }
        JSONObject jSONObjectHttpPost = IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), map);
        if (jSONObjectHttpPost == null) {
            return null;
        }
        return jSONObjectHttpPost.optString("data");
    }

    public native byte[] PKCS7DecryptWithPINNative(String str, String str2, String str3, String str4);

    public native String PKCS7GetC1WithEnvelopeNative(String str, String str2);

    public native long createHomoKeyNative(int i);

    public native byte[] cryptoEncryptWithDekNative(String str, String str2, int i, int i2, int i3, boolean z, String str3, byte[] bArr);

    public native byte[] cryptoHmacWithDekNative(String str, String str2, String str3, String str4, byte[] bArr);

    public native byte[] decryptCipherNative(String str, String str2, String str3, String str4, byte[] bArr);

    public native void deleteHomoKeyNative(long j);

    public native boolean deleteHomoP10KeyNative(String str, String str2);

    public native String doDecryptForServerNative(String str, String str2, String str3);

    public native String doSignForServerNative(String str, String str2, String str3, String str4);

    public native String[] genHomoP10PubKeyNative(String str, String str2);

    public native byte[] genSM2P10RequestInfoNative(String str, String str2, boolean z);

    public native boolean importHomoEncCertNative(String str, String str2, String str3, String str4, String str5, byte[] bArr);

    public native boolean importHomoSignCertNative(String str, String str2, String str3, String str4, String str5);

    public native String makeSM2P10Native(byte[] bArr, String str);

    <T> T readCacheData(String str) {
        return (T) this.cacheMap.get(str);
    }

    public void setPIN(String str) {
        this.PIN = str;
    }

    public native String setServerKeyNative(String str, String str2, String str3);

    public void setUser(String str) {
        this.userName = str;
    }

    public native String signFinalNative(String str, String str2, long j, String str3, byte[] bArr, String str4, boolean z);

    public native byte[][] signHashInitNative(long j, byte[] bArr);

    public native byte[][] signPlainInitNative(long j, byte[] bArr, String str);

    <T> void writeCacheData(String str, T t) {
        this.cacheMap.put(str, t);
    }
}
