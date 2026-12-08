package cn.com.infosec.mobile.android;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import cn.com.infosec.mobile.android.algorithm.SM2;
import cn.com.infosec.mobile.android.otp.InfosecOTP;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSTokenAction extends IMSAction {
    private InfosecOTP infosecOTP;

    public IMSTokenAction(Context context) {
        super(context);
        this.infosecOTP = new InfosecOTP();
    }

    private void writeSeedWithID(String str, String str2, String str3, String str4) {
        try {
            if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
                return;
            }
            byte[] bArr = (byte[]) readCacheData("OTP_SEED_PROTECT_KEY");
            SM2 sm2 = new SM2();
            this.infosecOTP.writeSeed(str.concat("_").concat(str4), sm2.encode(Base64.decode(this.infosecOTP.getPubKey(str.concat("_").concat(str4)), 2), sm2.decryptWithoutASN(Base64.decode(str3, 2), bArr), false), str2);
            Set<String> stringSet = getUserSP(str).getStringSet("SEED_IDS", null);
            HashSet hashSet = new HashSet();
            if (stringSet != null && stringSet.size() > 0) {
                hashSet.addAll(stringSet);
            }
            hashSet.add(str4);
            getUserSP(str).edit().putStringSet("SEED_IDS", hashSet).apply();
            XLog.d("writeSeedWithID 成功");
        } catch (IOException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "申请种子失败:JSON异常", (Throwable) e);
            XLog.d("writeSeedWithID 失败:JSON异常" + e);
        }
    }

    public boolean changePIN(String str, String str2, String str3) {
        boolean zChangePINNative = this.infosecOTP.changePINNative(str, str2, str3);
        Set<String> seedIDs = getSeedIDs(str);
        if (seedIDs != null && seedIDs.size() > 0) {
            Iterator<String> it = seedIDs.iterator();
            while (it.hasNext()) {
                this.infosecOTP.changePINNative(str.concat("_").concat(it.next()), str2, str3);
            }
        }
        return zChangePINNative;
    }

    public boolean changePINWithID(String str, String str2, String str3, String str4) {
        return changePIN(str, str3, str4);
    }

    public boolean checkSeedExist(String str) {
        return this.infosecOTP.checkSeedNative(str);
    }

    public boolean checkSeedExistWithID(String str, String str2) {
        return this.infosecOTP.checkSeedNative(str.concat("_").concat(str2));
    }

    public boolean clearTokenData(String str) {
        boolean zClearData = this.infosecOTP.clearData(str);
        Set<String> seedIDs = getSeedIDs(str);
        if (seedIDs != null && seedIDs.size() > 0) {
            Iterator<String> it = seedIDs.iterator();
            while (it.hasNext()) {
                this.infosecOTP.clearData(str.concat("_").concat(it.next()));
            }
        }
        return zClearData;
    }

    public String getOTP(String str, String str2, String str3, long j, String str4, int i, int i2) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTP" + Arrays.toString(new String[]{str, str2, str3, String.valueOf(j), str4, String.valueOf(i), String.valueOf(i2)}));
        }
        String oTPNative = this.infosecOTP.getOTPNative(str, str2, str3, j, str4, i, i2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTP " + oTPNative);
        }
        return oTPNative;
    }

    public String getOTPWithID(String str, String str2, String str3, String str4, long j, String str5, int i, int i2) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTPWithID" + Arrays.toString(new String[]{str, str2, str3, str4, String.valueOf(j), str5, String.valueOf(i), String.valueOf(i2)}));
        }
        String oTPNative = this.infosecOTP.getOTPNative(str.concat("_").concat(str2), str3, str4, j, str5, i, i2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTPWithID " + oTPNative);
        }
        return oTPNative;
    }

    public Set<String> getSeedIDs(String str) {
        return getUserSP(str).getStringSet("SEED_IDS", null);
    }

    public Map<String, String> seedBegin(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            IMSSdk.mLogger.log(Level.SEVERE, "申请种子失败:参数不合法", (Object[]) new String[]{str});
            XLog.d("申请种子失败:参数不合法" + Arrays.toString(new String[]{str}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        if (str2.length() >= 256) {
            XLog.d("申请种子失败:PIN过长" + Arrays.toString(new String[]{str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        HashMap map = new HashMap();
        map.put("username", str);
        SparseArray<byte[]> sparseArrayGenKeyPair = new SM2().genKeyPair(str);
        writeCacheData("OTP_SEED_PROTECT_KEY", sparseArrayGenKeyPair.get(0));
        map.put("sm2pubkey", Base64.encodeToString(sparseArrayGenKeyPair.get(1), 2));
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public Result seedFinal(String str, String str2, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                XLog.d("下载种子失败： " + resultCheckResponseData.getResultID());
                return resultCheckResponseData;
            }
            String string = jSONObject.getString("seed");
            writeSeedWithID(str, str2, string, jSONObject.optString("seedId"));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pcseeds");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                int i = 0;
                while (i < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    String strOptString = jSONObject2.optString("seed");
                    writeSeedWithID(str, str2, strOptString, jSONObject2.optString("seedId"));
                    i++;
                    string = strOptString;
                }
            }
            byte[] bArr = (byte[]) readCacheData("OTP_SEED_PROTECT_KEY");
            SM2 sm2 = new SM2();
            String strEncode = sm2.encode(Base64.decode(this.infosecOTP.getPubKey(str), 2), sm2.decryptWithoutASN(Base64.decode(string, 2), bArr), false);
            XLog.d("申请种子成功");
            return new Result(this.infosecOTP.writeSeed(str, strEncode, str2) ? jSONObject.getString("resultcode") : Result.IMPORT_SEED_FAILED);
        } catch (IOException | JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "申请种子失败:JSON异常", e);
            XLog.d("申请种子失败:JSON异常：" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> statusOnLineBegin(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "获取状态失败:参数不合法", (Object[]) new String[]{str});
        XLog.d("获取状态失败:参数不合法" + Arrays.toString(new String[]{str}));
        setLatestResult(new Result(Result.INVALID_PARAMETERS));
        return null;
    }

    public Result statusOnLineFinal(JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            int i = jSONObject.getInt("netpassstate");
            if (i == 0) {
                resultCheckResponseData = new Result(Result.STATUS_NOT_ACQUIRED);
            } else if (i == 1) {
                resultCheckResponseData = new Result(Result.STATUS_LOCKED);
            } else if (i == 2) {
                resultCheckResponseData = new Result(Result.STATUS_EFFECTIVE);
            } else if (i == 3) {
                resultCheckResponseData = new Result(Result.STATUS_REVOKED);
            }
            XLog.d("获取状态成功：" + resultCheckResponseData.getResultID());
            return resultCheckResponseData;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取状态失败:JSON异常", (Throwable) e);
            XLog.d("获取状态失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public int verifyPIN(String str, String str2) {
        return this.infosecOTP.verifyPINNative(str, str2);
    }

    public int verifyPINWithID(String str, String str2, String str3) {
        return this.infosecOTP.verifyPINNative(str.concat("_").concat(str2), str3);
    }
}
