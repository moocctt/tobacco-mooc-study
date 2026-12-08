package cn.com.infosec.mobile.android.net;

import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.IMSAction;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.algorithm.SM3;
import cn.com.infosec.mobile.android.algorithm.SM4;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import com.alipay.sdk.sys.a;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import org.apache.commons.cli.HelpFormatter;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class NetworkInterface {
    private final String[] urlSuffix = {"/mobile/register", "/mobile/registerNew", "/config/verifyAppId"};

    public static abstract class NetworkCallback<T> {
        public JSONObject decodeFilter(JSONObject jSONObject) {
            return 3 == new IMSAction(IMSSdk.mContext).getAPICheckType() ? NetworkInterface.handleHMacDecodeAuth(jSONObject) : jSONObject;
        }

        public abstract void onFailed(String str);

        public abstract void onSucceed(T t);
    }

    public static abstract class NetworkDownloadCallback extends NetworkCallback<File> {
        public abstract void onProgress(int i, int i2);

        public abstract void onStart();
    }

    public static abstract class NetworkUploadCallback extends NetworkCallback<String> {
        public abstract void onProgress(int i, int i2);

        public abstract void onStart();
    }

    private Map<String, String> handleHMacAuth(Map<String, String> map) {
        if (map == null) {
            try {
                map = new HashMap(4);
            } catch (IllegalArgumentException e) {
                XLog.d("handleHMacAuth 失败：" + e);
                return map;
            } catch (InvalidKeyException e2) {
                e = e2;
                IMSSdk.mLogger.log(Level.SEVERE, "handleHMacAuth 失败", map);
                XLog.d("handleHMacAuth 失败：" + e);
                return map;
            } catch (NoSuchAlgorithmException e3) {
                e = e3;
                IMSSdk.mLogger.log(Level.SEVERE, "handleHMacAuth 失败", map);
                XLog.d("handleHMacAuth 失败：" + e);
                return map;
            }
        }
        if (!TextUtils.isEmpty(IMSSdk.appIDentifier) && !TextUtils.isEmpty(IMSSdk.appSecretKey)) {
            String strValueOf = String.valueOf(System.currentTimeMillis());
            map.put("s_random", UUID.randomUUID().toString().replace(HelpFormatter.DEFAULT_OPT_PREFIX, ""));
            map.put("s_appid", IMSSdk.appIDentifier);
            map.put("s_clienttime", strValueOf);
            ArrayList arrayList = new ArrayList(map.size() + 3);
            arrayList.addAll(map.keySet());
            Collections.sort(arrayList);
            StringBuilder sb = new StringBuilder();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                sb.append(map.get((String) it.next()));
            }
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(Base64.decode(IMSSdk.appSecretKey, 2), "HmacSHA256"));
            map.put("s_hash", Base64.encodeToString(mac.doFinal(sb.toString().getBytes()), 2));
            return map;
        }
        return null;
    }

    public static JSONObject handleHMacDecodeAuth(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("data");
        if (TextUtils.isEmpty(strOptString)) {
            return jSONObject;
        }
        byte[] bArrDigest = new SM3().digest(IMSSdk.appSecretKey.getBytes());
        try {
            return new JSONObject(new String(new SM4().decryptCBC(Base64.decode(strOptString, 2), Arrays.copyOf(bArrDigest, 16), Arrays.copyOfRange(bArrDigest, 16, bArrDigest.length))));
        } catch (JSONException e) {
            XLog.d("handleHMacDecodeAuth 失败：" + e);
            return jSONObject;
        }
    }

    private Map<String, String> handleHMacEncodeAuth(Map<String, String> map) {
        Map<String, String> mapHandleHMacAuth = handleHMacAuth(map);
        if (mapHandleHMacAuth == null || TextUtils.isEmpty(IMSSdk.appIDentifier) || TextUtils.isEmpty(IMSSdk.appSecretKey)) {
            return null;
        }
        String strConcat = "";
        for (Map.Entry<String, String> entry : mapHandleHMacAuth.entrySet()) {
            if (!TextUtils.equals("s_random", entry.getKey()) && !TextUtils.equals("s_appid", entry.getKey()) && !TextUtils.equals("s_clienttime", entry.getKey()) && !TextUtils.equals("s_hash", entry.getKey())) {
                strConcat = strConcat.concat(entry.getKey()).concat("=").concat(URLEncoder.encode(entry.getValue())).concat(a.b);
            }
        }
        if (TextUtils.isEmpty(strConcat)) {
            return mapHandleHMacAuth;
        }
        byte[] bArrDigest = new SM3().digest(IMSSdk.appSecretKey.concat(mapHandleHMacAuth.get("s_random")).getBytes());
        byte[] bArrEncryptCBC = new SM4().encryptCBC(strConcat.getBytes(), Arrays.copyOf(bArrDigest, 16), Arrays.copyOfRange(bArrDigest, 16, bArrDigest.length));
        HashMap map2 = new HashMap();
        map2.put("s_random", mapHandleHMacAuth.get("s_random"));
        map2.put("s_appid", mapHandleHMacAuth.get("s_appid"));
        map2.put("s_clienttime", mapHandleHMacAuth.get("s_clienttime"));
        map2.put("s_hash", mapHandleHMacAuth.get("s_hash"));
        map2.put("encdata", Base64.encodeToString(bArrEncryptCBC, 2));
        return map2;
    }

    private Map<String, String> handleOTPAuth(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>(2);
        }
        if (!map.containsKey("otptype")) {
            map.put("otptype", "2");
        }
        if (!map.containsKey("otpnum")) {
            map.put("otpnum", Util.getAuthToken());
        }
        return map;
    }

    private boolean notContainUrl(String str) {
        boolean z = false;
        for (String str2 : this.urlSuffix) {
            if (str.endsWith(str2)) {
                z = true;
                break;
            }
        }
        return !z;
    }

    public JSONObject decodeFilter(JSONObject jSONObject) {
        if (jSONObject != null) {
            return 3 == new IMSAction(IMSSdk.mContext).getAPICheckType() ? handleHMacDecodeAuth(jSONObject) : jSONObject;
        }
        return null;
    }

    public Map<String, String> doAuthentication(Map<String, String> map) {
        int aPICheckType = new IMSAction(IMSSdk.mContext).getAPICheckType();
        if (3 == aPICheckType) {
            return handleHMacEncodeAuth(map);
        }
        if (2 == aPICheckType) {
            return handleHMacAuth(map);
        }
        return 1 == aPICheckType ? handleOTPAuth(map) : map;
    }

    protected abstract void doDownload(String str, String str2, File file, NetworkDownloadCallback networkDownloadCallback);

    protected abstract boolean doDownload(String str, String str2);

    protected abstract JSONObject doHTTPGet(String str, Map<String, String> map);

    protected abstract void doHTTPGet(String str, Map<String, String> map, NetworkCallback<JSONObject> networkCallback);

    protected abstract JSONObject doHTTPPost(String str, Map<String, String> map);

    protected abstract void doHTTPPost(String str, Map<String, String> map, NetworkCallback<JSONObject> networkCallback);

    protected abstract void doUpload(String str, String str2, File file, Map<String, String> map, NetworkUploadCallback networkUploadCallback);

    public void download(String str, String str2, File file, NetworkDownloadCallback networkDownloadCallback) {
        doDownload(str, str2, file, networkDownloadCallback);
    }

    protected String encodeParametersForGet(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(URLEncoder.encode(entry.getKey()));
            sb.append('=');
            String value = entry.getValue();
            if (!TextUtils.isEmpty(value)) {
                sb.append(URLEncoder.encode(value));
            }
            sb.append(Typography.amp);
        }
        return sb.toString();
    }

    protected byte[] encodeParametersForPost(Map<String, String> map, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(URLEncoder.encode(entry.getKey(), str));
                sb.append('=');
                String value = entry.getValue();
                if (!TextUtils.isEmpty(value)) {
                    sb.append(URLEncoder.encode(value, str));
                }
                sb.append(Typography.amp);
            }
            return sb.toString().getBytes(str);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("不支持的编码格式: " + str, e);
        }
    }

    public abstract String getExactHost();

    public abstract String getSSLTrustCert();

    public void httpGet(String str, Map<String, String> map, NetworkCallback<JSONObject> networkCallback) {
        if (IMSSdk.isAppIndex && notContainUrl(str)) {
            map.put("appIndex", IMSSdk.appIndex);
        }
        XLog.d("开始请求接口 " + str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("请求参数 " + map);
        }
        if (notContainUrl(str)) {
            map = doAuthentication(map);
        }
        if (map == null) {
            networkCallback.onFailed("请求数据编码失败");
        } else {
            doHTTPGet(str, map, networkCallback);
        }
    }

    public void httpPost(String str, Map<String, String> map, NetworkCallback<JSONObject> networkCallback) {
        if (IMSSdk.isAppIndex && notContainUrl(str)) {
            map.put("appIndex", IMSSdk.appIndex);
        }
        XLog.d("开始请求接口 " + str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("请求参数 " + map);
        }
        if (notContainUrl(str)) {
            map = doAuthentication(map);
        }
        if (map == null) {
            networkCallback.onFailed("请求数据编码失败");
        } else {
            doHTTPPost(str, map, networkCallback);
        }
    }

    public void upload(String str, String str2, File file, Map<String, String> map, NetworkUploadCallback networkUploadCallback) {
        doUpload(str, str2, file, map, networkUploadCallback);
    }

    public boolean download(String str, String str2) {
        return doDownload(str, str2);
    }

    public JSONObject httpGet(String str, Map<String, String> map) {
        if (IMSSdk.isAppIndex && notContainUrl(str)) {
            map.put("appIndex", IMSSdk.appIndex);
        }
        XLog.d("开始请求接口 " + str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("请求参数 " + map);
        }
        if (notContainUrl(str)) {
            map = doAuthentication(map);
        }
        if (map == null) {
            return null;
        }
        return doHTTPGet(str, map);
    }

    public JSONObject httpPost(String str, Map<String, String> map) {
        if (IMSSdk.isAppIndex && notContainUrl(str)) {
            map.put("appIndex", IMSSdk.appIndex);
        }
        XLog.d("开始请求接口 " + str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("请求参数 " + map);
        }
        if (notContainUrl(str)) {
            map = doAuthentication(map);
        }
        if (map == null) {
            return null;
        }
        return decodeFilter(doHTTPPost(str, map));
    }
}
