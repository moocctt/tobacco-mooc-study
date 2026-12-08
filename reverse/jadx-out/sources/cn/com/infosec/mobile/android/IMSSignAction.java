package cn.com.infosec.mobile.android;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.cert.InfosecCert;
import cn.com.infosec.mobile.android.otp.InfosecOTP;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.sign.InfosecSign;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSSignAction extends IMSAction {
    private InfosecCert infosecCert;
    private InfosecSign infosecSign;

    public IMSSignAction(Context context) {
        super(context);
        this.infosecSign = new InfosecSign();
        this.infosecCert = new InfosecCert();
    }

    public Map<String, String> attachVerifyBegin(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("signedtext", str);
            map.put("tsatext", "EMP");
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "attach验签失败:参数不合法", (Object[]) new String[]{str});
        XLog.d("attach验签失败:参数不合法" + Arrays.toString(new String[]{str}));
        setLatestResult(new Result(Result.INVALID_PARAMETERS));
        return null;
    }

    public boolean attachVerifyLocal(String str) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("attachedVerifyNative " + str);
        }
        String strAttachedVerifyNative = this.infosecSign.attachedVerifyNative(str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("attachedVerifyNative " + strAttachedVerifyNative);
        }
        return !TextUtils.isEmpty(strAttachedVerifyNative);
    }

    public Map<String, String> collaborateSignBegin(String str, byte[] bArr, boolean z, Jointer jointer) {
        byte[][] bArrSignPlainInitNative;
        if (TextUtils.isEmpty(str) || bArr == null) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同签名失败:参数不合法", (Object[]) new String[]{str, new String(bArr)});
            XLog.d("协同签名失败:参数不合法" + Arrays.toString(new String[]{str, new String(bArr)}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        long jCreateHomoKeyNative = 0;
        if (isInfosecCollaborative()) {
            jCreateHomoKeyNative = jointer.createHomoKeyNative(1024);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.createHomoKeyNative " + jCreateHomoKeyNative);
            }
        }
        jointer.writeCacheData("HOMO_KEY_LABEL", Long.valueOf(jCreateHomoKeyNative));
        InfosecCert infosecCert = new InfosecCert();
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative " + str);
        }
        String strEncodeToString = Base64.encodeToString(infosecCert.getPublicKeyWithCertNative(new IMSCertAction(this.context).getCertString(str)), 2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative, publicKey = " + strEncodeToString);
        }
        if (z) {
            if (bArr.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.signHashInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2)}));
            }
            bArrSignPlainInitNative = jointer.signHashInitNative(jCreateHomoKeyNative, bArr);
        } else {
            if (bArr.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.signPlainInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2), strEncodeToString}));
            }
            bArrSignPlainInitNative = jointer.signPlainInitNative(jCreateHomoKeyNative, bArr, strEncodeToString);
        }
        byte[] bArr2 = bArrSignPlainInitNative[0];
        byte[] bArr3 = bArrSignPlainInitNative[1];
        if (IMSSdk.enableDebugLog) {
            if (bArr2 != null && bArr2.length > 0) {
                XLog.d("jointer.signPlainInitNative, session = " + Base64.encodeToString(bArr2, 2));
            }
            if (bArr3 != null && bArr3.length > 0) {
                XLog.d("jointer.signPlainInitNative, signInitData = " + Base64.encodeToString(bArr3, 2));
            }
        }
        jointer.writeCacheData("COLLABORATE_SESSION", bArr2);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("initdata", Base64.encodeToString(bArr3, 2));
        map.put("num", new InfosecOTP().getOTP(str.concat("_").concat("COLLABORATIVE_OTP_SEED"), str, "GUOMI", System.currentTimeMillis() / 1000, null, 6, 60));
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public Result collaborateSignFinal(String str, String str2, byte[] bArr, int i, JSONObject jSONObject, Jointer jointer) {
        long j;
        String strMakeAttachedSignNative;
        Result result;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            long jLongValue = ((Long) jointer.readCacheData("HOMO_KEY_LABEL")).longValue();
            byte[] bArr2 = (byte[]) jointer.readCacheData("COLLABORATE_SESSION");
            String string = jSONObject.getString("data");
            if (bArr2 != null && bArr2.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative" + Arrays.toString(new String[]{str, null, String.valueOf(jLongValue), str2, Base64.encodeToString(bArr2, 2), string}));
            }
            String strSignFinalNative = jointer.signFinalNative(str, null, jLongValue, str2, bArr2, string, true);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative finalSign = " + strSignFinalNative);
            }
            if (isInfosecCollaborative()) {
                j = jLongValue;
                if (0 != j) {
                    jointer.deleteHomoKeyNative(j);
                }
            } else {
                j = jLongValue;
            }
            if (TextUtils.isEmpty(strSignFinalNative)) {
                IMSSdk.mLogger.log(Level.SEVERE, "协同签名失败:合成签名失败", (Object[]) new String[]{str, str2, String.valueOf(j), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)});
                XLog.d("协同签名失败:合成签名失败" + Arrays.toString(new String[]{str, str2, String.valueOf(j), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)}));
                result = new Result(Result.SIGN_FAILED, "协同签名失败");
            } else {
                String certString = new IMSCertAction(this.context).getCertString(str);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("签名type = " + i);
                    XLog.d("参数 " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), certString, strSignFinalNative}));
                }
                if (i != 1) {
                    if (i == 2) {
                        strMakeAttachedSignNative = this.infosecSign.makeDetachedSignNative(certString, strSignFinalNative, null);
                    }
                    result = new Result(Result.OPERATION_SUCCEED, strSignFinalNative);
                } else {
                    strMakeAttachedSignNative = this.infosecSign.makeAttachedSignNative(bArr, certString, strSignFinalNative, null);
                }
                strSignFinalNative = strMakeAttachedSignNative;
                result = new Result(Result.OPERATION_SUCCEED, strSignFinalNative);
            }
            if (IMSSdk.enableDebugLog) {
                XLog.d("签名结果 " + strSignFinalNative);
            }
            XLog.d("协同签名成功");
            return result;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同签名失败:JSON异常", (Throwable) e);
            XLog.d("协同签名失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> collaborateSignFrontAuthBegin(String str, String str2, byte[] bArr, long j, String str3, boolean z, Jointer jointer) {
        byte[][] bArrSignPlainInitNative;
        if (TextUtils.isEmpty(str) || bArr == null) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同签名失败:参数不合法", (Object[]) new String[]{str, new String(bArr)});
            XLog.d("协同签名失败:参数不合法" + Arrays.toString(new String[]{str, new String(bArr)}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        long jCreateHomoKeyNative = 0;
        if (isInfosecCollaborative()) {
            jCreateHomoKeyNative = jointer.createHomoKeyNative(1024);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.createHomoKeyNative " + jCreateHomoKeyNative);
            }
        }
        jointer.writeCacheData("HOMO_KEY_LABEL", Long.valueOf(jCreateHomoKeyNative));
        InfosecCert infosecCert = new InfosecCert();
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative " + str);
        }
        String strEncodeToString = Base64.encodeToString(infosecCert.getPublicKeyWithCertNative(new IMSCertAction(this.context).getCertString(str)), 2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative, publicKey = " + strEncodeToString);
        }
        if (z) {
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signHashInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2)}));
            }
            bArrSignPlainInitNative = jointer.signHashInitNative(jCreateHomoKeyNative, bArr);
        } else {
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signPlainInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2), strEncodeToString}));
            }
            bArrSignPlainInitNative = jointer.signPlainInitNative(jCreateHomoKeyNative, bArr, strEncodeToString);
        }
        byte[] bArr2 = bArrSignPlainInitNative[0];
        byte[] bArr3 = bArrSignPlainInitNative[1];
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.signPlainInitNative, session = " + Base64.encodeToString(bArr2, 2));
            XLog.d("jointer.signPlainInitNative, signInitData = " + Base64.encodeToString(bArr3, 2));
        }
        jointer.writeCacheData("COLLABORATE_SESSION", bArr2);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("initdata", Base64.encodeToString(bArr3, 2));
        int oTPLength = IMSSdk.getOTPLength();
        map.put("password", new InfosecOTP().getOTP(str, str2, "GUOMI", j / 1000, str3, oTPLength == 0 ? 6 : oTPLength, 60));
        map.put("challenge", str3);
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public Result collaborateSignFrontAuthFinal(String str, String str2, byte[] bArr, int i, long j, String str3, JSONObject jSONObject, Jointer jointer) {
        long j2;
        Result result;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            long jLongValue = ((Long) jointer.readCacheData("HOMO_KEY_LABEL")).longValue();
            byte[] bArr2 = (byte[]) jointer.readCacheData("COLLABORATE_SESSION");
            String string = jSONObject.getString("data");
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative" + Arrays.toString(new String[]{str, null, String.valueOf(jLongValue), str2, Base64.encodeToString(bArr2, 2), string}));
            }
            String strSignFinalNative = jointer.signFinalNative(str, null, jLongValue, str2, bArr2, string, true);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative finalSign = " + strSignFinalNative);
            }
            if (isInfosecCollaborative()) {
                j2 = jLongValue;
                if (0 != j2) {
                    jointer.deleteHomoKeyNative(j2);
                }
            } else {
                j2 = jLongValue;
            }
            if (TextUtils.isEmpty(strSignFinalNative)) {
                IMSSdk.mLogger.log(Level.SEVERE, "协同签名失败:合成签名失败", (Object[]) new String[]{str, str2, String.valueOf(j2), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)});
                XLog.d("协同签名失败:合成签名失败" + Arrays.toString(new String[]{str, str2, String.valueOf(j2), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)}));
                result = new Result(Result.SIGN_FAILED, "协同签名失败");
            } else {
                String certString = new IMSCertAction(this.context).getCertString(str);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("签名type = " + i);
                    XLog.d("参数 " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), certString, strSignFinalNative}));
                }
                if (i == 1) {
                    strSignFinalNative = this.infosecSign.makeAttachedSignNative(bArr, certString, strSignFinalNative, null);
                } else if (i == 2) {
                    strSignFinalNative = this.infosecSign.makeDetachedSignNative(certString, strSignFinalNative, null);
                }
                String str4 = strSignFinalNative;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("signData", str4);
                if (3 == IMSSdk.getSignAndTokenMode()) {
                    int oTPLength = IMSSdk.getOTPLength();
                    jSONObject2.put("otpCode", new InfosecOTP().getOTP(str, str2, "GUOMI", j / 1000, str3, oTPLength == 0 ? 6 : oTPLength, 60));
                }
                result = new Result(Result.OPERATION_SUCCEED, jSONObject2.toString());
                strSignFinalNative = str4;
            }
            if (IMSSdk.enableDebugLog) {
                XLog.d("签名结果 " + strSignFinalNative);
            }
            XLog.d("FrontAuth协同签名成功");
            return result;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "FrontAuth协同签名失败:JSON异常", (Throwable) e);
            XLog.d("FrontAuth协同签名失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> collaborateSignWithTokenBegin(String str, String str2, byte[] bArr, long j, String str3, boolean z, Jointer jointer) {
        byte[][] bArrSignPlainInitNative;
        if (TextUtils.isEmpty(str) || bArr == null) {
            IMSSdk.mLogger.log(Level.SEVERE, "SignWithToken协同签名失败:参数不合法", (Object[]) new String[]{str, new String(bArr)});
            XLog.d("SignWithToken协同签名失败:参数不合法" + Arrays.toString(new String[]{str, new String(bArr)}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        long jCreateHomoKeyNative = 0;
        if (isInfosecCollaborative()) {
            jCreateHomoKeyNative = jointer.createHomoKeyNative(1024);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.createHomoKeyNative " + jCreateHomoKeyNative);
            }
        }
        jointer.writeCacheData("HOMO_KEY_LABEL", Long.valueOf(jCreateHomoKeyNative));
        InfosecCert infosecCert = new InfosecCert();
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative " + str);
        }
        String strEncodeToString = Base64.encodeToString(infosecCert.getPublicKeyWithCertNative(new IMSCertAction(this.context).getCertString(str)), 2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("infosecCert.getPublicKeyWithCertNative, publicKey = " + strEncodeToString);
        }
        if (z) {
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signHashInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2)}));
            }
            bArrSignPlainInitNative = jointer.signHashInitNative(jCreateHomoKeyNative, bArr);
        } else {
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signPlainInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArr, 2), strEncodeToString}));
            }
            bArrSignPlainInitNative = jointer.signPlainInitNative(jCreateHomoKeyNative, bArr, strEncodeToString);
        }
        byte[] bArr2 = bArrSignPlainInitNative[0];
        byte[] bArr3 = bArrSignPlainInitNative[1];
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.signPlainInitNative, session = " + Base64.encodeToString(bArr2, 2));
            XLog.d("jointer.signPlainInitNative, signInitData = " + Base64.encodeToString(bArr3, 2));
        }
        jointer.writeCacheData("COLLABORATE_SESSION", bArr2);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("initdata", Base64.encodeToString(bArr3, 2));
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public Result collaborateSignWithTokenFinal(String str, String str2, byte[] bArr, int i, long j, String str3, JSONObject jSONObject, Jointer jointer) {
        long j2;
        Result result;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            long jLongValue = ((Long) jointer.readCacheData("HOMO_KEY_LABEL")).longValue();
            byte[] bArr2 = (byte[]) jointer.readCacheData("COLLABORATE_SESSION");
            String string = jSONObject.getString("data");
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative" + Arrays.toString(new String[]{str, null, String.valueOf(jLongValue), str2, Base64.encodeToString(bArr2, 2), string}));
            }
            String strSignFinalNative = jointer.signFinalNative(str, null, jLongValue, str2, bArr2, string, true);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative finalSign = " + strSignFinalNative);
            }
            if (isInfosecCollaborative()) {
                j2 = jLongValue;
                if (0 != j2) {
                    jointer.deleteHomoKeyNative(j2);
                }
            } else {
                j2 = jLongValue;
            }
            if (TextUtils.isEmpty(strSignFinalNative)) {
                IMSSdk.mLogger.log(Level.SEVERE, "SignWithToken协同签名失败:合成签名失败", (Object[]) new String[]{str, str2, String.valueOf(j2), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)});
                XLog.d("SignWithToken协同签名失败:合成签名失败" + Arrays.toString(new String[]{str, str2, String.valueOf(j2), Base64.encodeToString(bArr2, 2), Base64.encodeToString(bArr, 2), String.valueOf(i)}));
                result = new Result(Result.SIGN_FAILED, "协同签名失败");
            } else {
                String certString = new IMSCertAction(this.context).getCertString(str);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("签名type = " + i);
                    XLog.d("参数 " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), certString, strSignFinalNative}));
                }
                if (i == 1) {
                    strSignFinalNative = this.infosecSign.makeAttachedSignNative(bArr, certString, strSignFinalNative, null);
                } else if (i == 2) {
                    strSignFinalNative = this.infosecSign.makeDetachedSignNative(certString, strSignFinalNative, null);
                }
                String str4 = strSignFinalNative;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("signData", str4);
                if (1 == IMSSdk.getSignAndTokenMode()) {
                    int oTPLength = IMSSdk.getOTPLength();
                    jSONObject2.put("otpCode", new InfosecOTP().getOTP(str, str2, "GUOMI", j / 1000, str3, oTPLength == 0 ? 6 : oTPLength, 60));
                }
                result = new Result(Result.OPERATION_SUCCEED, jSONObject2.toString());
                strSignFinalNative = str4;
            }
            if (IMSSdk.enableDebugLog) {
                XLog.d("签名结果 " + strSignFinalNative);
            }
            XLog.d("SignWithToken协同签名成功");
            return result;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "SignWithToken协同签名失败:JSON异常", (Throwable) e);
            XLog.d("SignWithToken协同签名失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> detachVerifyBegin(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            HashMap map = new HashMap();
            map.put("plaintext", str2);
            map.put("signedtext", str);
            map.put("tsatext", "EMP");
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "detach验签失败:参数不合法", (Object[]) new String[]{str, str2});
        XLog.d("detach验签失败:参数不合法" + Arrays.toString(new String[]{str, str2}));
        setLatestResult(new Result(Result.INVALID_PARAMETERS));
        return null;
    }

    public boolean detachVerifyLocal(String str, byte[] bArr) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("detachedVerifyNative " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), str}));
        }
        String strDetachedVerifyNative = this.infosecSign.detachedVerifyNative(bArr, str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("detachedVerifyNative " + strDetachedVerifyNative);
        }
        return !TextUtils.isEmpty(strDetachedVerifyNative);
    }

    public Map<String, String> rawVerifyBegin(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            HashMap map = new HashMap();
            map.put("plaintext", str2);
            map.put("signedtext", str);
            map.put("tsatext", "EMP");
            map.put("cert", str3);
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "raw验签失败:参数不合法", (Object[]) new String[]{str, str2, str3});
        XLog.d("raw验签失败:参数不合法" + Arrays.toString(new String[]{str, str2, str3}));
        setLatestResult(new Result(Result.INVALID_PARAMETERS));
        return null;
    }

    public boolean rawVerifyLocal(String str, byte[] bArr, String str2) {
        String certInfo = this.infosecCert.getCertInfo(str2, 8);
        if (IMSSdk.enableDebugLog) {
            XLog.d("rawVerifyNative " + Arrays.toString(new String[]{str, Base64.encodeToString(bArr, 2), str2}));
        }
        boolean zRawVerifyNative = this.infosecSign.rawVerifyNative(bArr, str2, str, certInfo);
        if (IMSSdk.enableDebugLog) {
            XLog.d("rawVerifyNative " + zRawVerifyNative);
        }
        return zRawVerifyNative;
    }

    public String sign(String str, String str2, byte[] bArr, int i) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("signNative " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), str, str2}));
        }
        String strSignNative = this.infosecSign.signNative(bArr, str, str2, null);
        if (IMSSdk.enableDebugLog) {
            XLog.d("signNative signResult " + strSignNative);
        }
        String certString = new IMSCertAction(this.context).getCertString(str);
        if (i == 1) {
            strSignNative = this.infosecSign.makeAttachedSignNative(bArr, certString, strSignNative, null);
        } else if (i == 2) {
            strSignNative = this.infosecSign.makeDetachedSignNative(certString, strSignNative, null);
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("签名type = " + i);
            XLog.d("签名结果 " + strSignNative);
        }
        XLog.d("签名成功");
        return strSignNative;
    }

    public String signHash(String str, String str2, byte[] bArr, int i, String str3) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("signHashNative " + Arrays.toString(new String[]{Base64.encodeToString(bArr, 2), str, str2, str3}));
        }
        String strSignHashNative = this.infosecSign.signHashNative(bArr, str, str2, str3);
        String certString = new IMSCertAction(this.context).getCertString(str);
        if (i == 1) {
            strSignHashNative = this.infosecSign.makeAttachedSignNative(bArr, certString, strSignHashNative, null);
        } else if (i == 2) {
            strSignHashNative = this.infosecSign.makeDetachedSignNative(certString, strSignHashNative, null);
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("签名type = " + i);
            XLog.d("签名结果 " + strSignHashNative);
        }
        if (TextUtils.isEmpty(strSignHashNative)) {
            XLog.d("签名失败");
        } else {
            XLog.d("签名成功");
        }
        return strSignHashNative;
    }

    public Result verifyFinal(JSONObject jSONObject) {
        return commonFinal(jSONObject);
    }

    public Map<String, String> verifyWithTokenBegin(String str, String str2, String str3, String str4, String str5, String str6) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str5) || TextUtils.isEmpty(str6)) {
            IMSSdk.mLogger.log(Level.SEVERE, "验签失败:参数不合法", (Object[]) new String[]{str2, str5, str6});
            XLog.d("验签失败:参数不合法" + Arrays.toString(new String[]{str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str3)) {
            map.put("plaintext", str3);
        }
        map.put("signedtext", str2);
        map.put("tsatext", "EMP");
        if (!TextUtils.isEmpty(str4)) {
            map.put("cert", str4);
        }
        map.put("signMode", str);
        map.put("needcert", "true");
        map.put("flag", "0");
        map.put("password", str5);
        map.put("challenge", str6);
        return map;
    }
}
