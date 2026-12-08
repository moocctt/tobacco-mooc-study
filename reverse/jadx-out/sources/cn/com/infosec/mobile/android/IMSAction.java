package cn.com.infosec.mobile.android;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.algorithm.SM3;
import cn.com.infosec.mobile.android.algorithm.SM4;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import cn.com.infosec.mobile.android.log.JSONFormatter;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import com.baidu.idl.face.platform.FaceEnvironment;
import com.vhall.business.utils.SurveyInternal;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.FileHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSAction {
    private Map<String, Object> cacheMap = new HashMap();
    protected Context context;
    private Result latestResult;

    public IMSAction(Context context) {
        this.context = context;
    }

    private int parseIntData(String str) {
        String str2 = new String(Base64.decode(str, 2));
        if (TextUtils.isEmpty(str2)) {
            return 0;
        }
        return Integer.parseInt(str2);
    }

    private long parseLongData(String str) {
        String str2 = new String(Base64.decode(str, 2));
        if (TextUtils.isEmpty(str2)) {
            return 0L;
        }
        return Long.parseLong(str2);
    }

    private String parseStringData(String str) {
        return new String(Base64.decode(str, 2));
    }

    protected Result checkResponseData(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() <= 0) {
            IMSSdk.mLogger.log(Level.SEVERE, "错误的响应数据", jSONObject);
            XLog.d("请求失败 responseData is null");
            return new Result(Result.INVALID_RESPONSE, "responseData is null");
        }
        Result result = new Result(jSONObject.getString("resultcode"));
        if (TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID())) {
            XLog.d("请求成功");
        } else {
            XLog.d("请求失败 resultID = " + result.getResultID());
            if (jSONObject.has("resultmsg")) {
                result.setResultDesc(jSONObject.getString("resultmsg"));
            }
        }
        return result;
    }

    void cleanCache() {
        this.cacheMap.clear();
    }

    public void clearAPICheckType() {
        SharedPreferences.Editor editorEdit = getGlobalSP().edit();
        editorEdit.putInt("API_CHECK_TYPE", 0);
        editorEdit.apply();
    }

    public boolean clientRegistEnable() {
        return 1 == getGlobalSP().getInt("CLIENT_REGISTER_ENABLE", 0);
    }

    protected Result commonFinal(JSONObject jSONObject) {
        try {
            return checkResponseData(jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
            IMSSdk.mLogger.log(Level.SEVERE, "操作失败:JSON异常", (Throwable) e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public int genP10Model() {
        return getGlobalSP().getInt("GEN_P10_BY_SERVER", 0);
    }

    public int getAPICheckType() {
        return getGlobalSP().getInt("API_CHECK_TYPE", 0);
    }

    public String getBaseDN() {
        return getGlobalSP().getString("BASE_DN", "");
    }

    public String getCertAlgorithm() {
        return getGlobalSP().getString("CERT_ALGORITHM", null);
    }

    public int getCertKeyLength() {
        return getGlobalSP().getInt("CERT_KEY_LENGTN", 0);
    }

    protected SharedPreferences getGlobalSP() {
        return PreferenceManager.getDefaultSharedPreferences(this.context);
    }

    public Result getLatestResult() {
        return this.latestResult;
    }

    public int getOTPLength() {
        return getGlobalSP().getInt("OTP_LENGTH", 0);
    }

    public int getQRCodeExpireMillSeconds() {
        return getGlobalSP().getInt("QR_CODE_EXPIRE_MILLSECONDS", 0);
    }

    public int getQRLoginPriority() {
        return getGlobalSP().getInt("QR_CERT_FIRST", 0);
    }

    public int getSealerImageSize() {
        return getGlobalSP().getInt("NETSEAL_IMAGE_SIZE", 0);
    }

    public int getSignAndTokenMode() {
        return getGlobalSP().getInt("SIGN_WITH_TOKEN_MODE", 0);
    }

    public int getSignCodeExpireMillSeconds() {
        return getGlobalSP().getInt("SIGN_CODE_EXPIRE_MILLSECONDS", 0);
    }

    protected SharedPreferences getUserSP(String str) {
        return this.context.getSharedPreferences(str, 0);
    }

    public void initLogger() {
        File externalStoragePublicDirectory;
        try {
            IMSSdk.mLogger = Logger.getLogger(IMSSdk.IMSSDK_LOG_NAME);
            int i = Build.VERSION.SDK_INT;
            if (i >= 29) {
                externalStoragePublicDirectory = this.context.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS);
            } else {
                externalStoragePublicDirectory = (i < 23 || this.context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0) ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS) : this.context.getFilesDir();
            }
            FileHandler fileHandler = new FileHandler(new File(externalStoragePublicDirectory, "IMSSDK_LOG.txt").getPath(), true);
            fileHandler.setFormatter(new JSONFormatter());
            IMSSdk.mLogger.addHandler(fileHandler);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    void initNative(String str) {
        Context context = this.context;
        IMSSdk.mContext = context;
        IMSSdk.initializationNative(context, str);
    }

    public Map<String, String> initOnLineBegin() {
        HashMap map = new HashMap();
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        map.put("deviceName", Build.DEVICE);
        map.put("deviceVersion", "Android " + Build.VERSION.RELEASE + " " + Build.MODEL);
        map.put("deviceType", "2");
        if (IMSSdk.isAppIndex) {
            map.put("appType", FaceEnvironment.OS);
            map.put("appPack", IMSSdk.mContext.getPackageName());
            map.put("s_appid", IMSSdk.appIDentifier);
        }
        return map;
    }

    Result initOnLineFinal(JSONObject jSONObject) {
        int i;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            int intData = parseIntData(jSONObject.optString("A01"));
            int intData2 = parseIntData(jSONObject.optString("A02"));
            int intData3 = parseIntData(jSONObject.optString("A03"));
            int intData4 = parseIntData(jSONObject.optString("A04"));
            String stringData = parseStringData(jSONObject.optString("A05"));
            String stringData2 = parseStringData(jSONObject.optString("A06"));
            if (IHSM.SM3withSM2.equals(stringData2)) {
                i = 256;
            } else {
                i = TextUtils.isEmpty(stringData2) ? 0 : Integer.parseInt(stringData2);
            }
            int intData5 = parseIntData(jSONObject.optString("A07"));
            int intData6 = parseIntData(jSONObject.optString("A08"));
            int intData7 = parseIntData(jSONObject.optString("A10"));
            int intData8 = parseIntData(jSONObject.optString("A09"));
            int intData9 = parseIntData(jSONObject.optString("A14"));
            int intData10 = parseIntData(jSONObject.optString("A15"));
            int intData11 = parseIntData(jSONObject.optString("A11"));
            int intData12 = parseIntData(jSONObject.optString("A17"));
            long longData = parseLongData(jSONObject.optString("A16"));
            int intData13 = parseIntData(jSONObject.optString("A18"));
            int intData14 = parseIntData(jSONObject.optString("A12"));
            int intData15 = parseIntData(jSONObject.optString("A13"));
            int intData16 = parseIntData(jSONObject.optString("A19"));
            int intData17 = parseIntData(jSONObject.optString("A20"));
            int intData18 = parseIntData(jSONObject.optString("A21"));
            String stringData3 = parseStringData(jSONObject.optString("A23"));
            int intData19 = parseIntData(jSONObject.optString("A24"));
            String stringData4 = parseStringData(jSONObject.optString("A25"));
            if (IMSSdk.isAppIndex && !TextUtils.isEmpty(stringData4)) {
                IMSSdk.appIndex = stringData4;
            }
            String stringData5 = parseStringData(jSONObject.optString("A26"));
            if (!TextUtils.isEmpty(stringData5)) {
                IMSSdk.appSep = stringData5;
            }
            int intData20 = parseIntData(jSONObject.optString("A27"));
            SharedPreferences.Editor editorEdit = getGlobalSP().edit();
            try {
                editorEdit.putInt("IS_COLLABORATIVE", intData11);
                editorEdit.putInt("NETSEAL_IMAGE_SIZE", intData12);
                editorEdit.putLong("FILE_UPLOAD_PDF_SIZE", longData);
                editorEdit.putInt("OS_MAX_PC_NUM", intData10);
                editorEdit.putInt("API_CHECK_TYPE", intData9);
                editorEdit.putInt("QR_CODE_EXPIRE_MILLSECONDS", intData7);
                editorEdit.putInt("SIGN_CODE_EXPIRE_MILLSECONDS", intData6);
                editorEdit.putInt("SIGN_CODE_LENGTH", intData8);
                editorEdit.putInt("APP_FORCE_UPDATE", intData5);
                editorEdit.putInt("CERT_KEY_LENGTN", i);
                editorEdit.putString("CERT_ALGORITHM", stringData);
                editorEdit.putInt("OTP_AVAILABLE", intData4);
                editorEdit.putInt("DIGITAL_SIGN_AVAILABLE", intData3);
                editorEdit.putInt("DIGITAL_CERT_AVAILABLE", intData2);
                editorEdit.putInt("PDF_AVAILABLE", intData);
                editorEdit.putInt("IS_PAIRED_CERT", intData13);
                editorEdit.putInt("COLLABORATIVE_MODE", intData14);
                editorEdit.putInt("PDF_SIGN_MODE", intData15);
                editorEdit.putInt("CLIENT_REGISTER_ENABLE", intData16);
                editorEdit.putInt("GEN_P10_BY_SERVER", intData17);
                editorEdit.putInt("QR_CERT_FIRST", intData18);
                editorEdit.putString("BASE_DN", stringData3);
                editorEdit.putInt("SIGN_WITH_TOKEN_MODE", intData19);
                editorEdit.putInt("OTP_LENGTH", intData20);
                editorEdit.apply();
                return new Result(jSONObject.getString("resultcode"));
            } catch (JSONException e) {
                e = e;
            }
        } catch (JSONException e2) {
            e = e2;
        }
        e.printStackTrace();
        IMSSdk.mLogger.log(Level.SEVERE, "在线初始化失败:JSON异常", (Throwable) e);
        return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
    }

    public boolean isAppForceUpdate() {
        return 1 == getGlobalSP().getInt("APP_FORCE_UPDATE", 0);
    }

    public boolean isCertAvailable() {
        return 1 == getGlobalSP().getInt("DIGITAL_CERT_AVAILABLE", 0);
    }

    public boolean isCollaborative() {
        return 1 == getGlobalSP().getInt("IS_COLLABORATIVE", 0);
    }

    public boolean isInfosecCollaborative() {
        return 1 == getGlobalSP().getInt("COLLABORATIVE_MODE", 0);
    }

    public boolean isPDFAvailable() {
        return 1 == getGlobalSP().getInt("PDF_AVAILABLE", 0);
    }

    public boolean isPairedCert() {
        return 1 == getGlobalSP().getInt("IS_PAIRED_CERT", 0);
    }

    public boolean isServerPDFMode() {
        return 1 == getGlobalSP().getInt("PDF_SIGN_MODE", 0);
    }

    public boolean isSignAvailable() {
        return 1 == getGlobalSP().getInt("DIGITAL_SIGN_AVAILABLE", 0);
    }

    public boolean isTokenAvailable() {
        return 1 == getGlobalSP().getInt("OTP_AVAILABLE", 0);
    }

    <T> T readCacheData(String str) {
        return (T) this.cacheMap.get(str);
    }

    public void setLatestResult(Result result) {
        this.latestResult = result;
    }

    public Map<String, String> testAppIdBegin() {
        HashMap map = new HashMap();
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public Map<String, String> verifyAppIdBegin() {
        byte[] bArr = new byte[64];
        new SecureRandom().nextBytes(bArr);
        String strEncodeToString = Base64.encodeToString(bArr, 2);
        HashMap map = new HashMap();
        map.put(SurveyInternal.KEY_APPID, IMSSdk.appIDentifier);
        map.put("random", strEncodeToString);
        map.put("ori", BuildConfig.VERSION_NAME_CODE);
        byte[] bArrDigest = new SM3().digest(IMSSdk.appSecretKey.concat(strEncodeToString).getBytes());
        map.put("data", Base64.encodeToString(new SM4().encryptCBC(BuildConfig.VERSION_NAME_CODE.getBytes(), Arrays.copyOf(bArrDigest, 16), Arrays.copyOfRange(bArrDigest, 16, bArrDigest.length)), 2));
        return map;
    }

    <T> void writeCacheData(String str, T t) {
        this.cacheMap.put(str, t);
    }
}
