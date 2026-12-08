package cn.com.infosec.mobile.android;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.cert.InfosecCert;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import cn.com.infosec.mobile.android.otp.InfosecOTP;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.sign.InfosecSign;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.XLog;
import com.vhall.business.data.WebinarInfoRemote;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSCertAction extends IMSAction {
    private InfosecCert infosecCert;
    private Jointer jointer;

    public IMSCertAction(Context context) {
        super(context);
        this.jointer = new Jointer();
        this.infosecCert = new InfosecCert();
    }

    public Map<String, String> associateRequestCertOptimizeBegin(String str, String str2, String str3) {
        if (str2.length() >= 256) {
            XLog.d("获取服务器公钥失败:PIN过长" + Arrays.toString(new String[]{str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.genHomoP10PubKeyNative" + Arrays.toString(new String[]{str2, null}));
        }
        String[] strArrGenHomoP10PubKeyNative = this.jointer.genHomoP10PubKeyNative(str2, null);
        String str4 = strArrGenHomoP10PubKeyNative[0];
        String str5 = strArrGenHomoP10PubKeyNative[1];
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.genHomoP10PubKeyNative pubKeyLable " + str4);
            XLog.d("jointer.genHomoP10PubKeyNative clientPubKey " + str5);
        }
        writeCacheData("PUB_KEY_LABEL", str4);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        map.put("cpub", str5);
        if (!TextUtils.isEmpty(str3)) {
            map.put("loginReq", str3);
        }
        return map;
    }

    public Map<String, String> certBegin(String str, String str2) {
        String strConcat;
        HashMap map;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            IMSSdk.mLogger.log(Level.SEVERE, "证书申请失败:参数不合法", (Object[]) new String[]{str, str2});
            XLog.d("证书申请失败:参数不合法" + Arrays.toString(new String[]{str, str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        if (str2.length() >= 256) {
            XLog.d("证书申请失败:PIN过长" + Arrays.toString(new String[]{str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        String certAlgorithm = getCertAlgorithm();
        int certKeyLength = getCertKeyLength();
        if (TextUtils.isEmpty(certAlgorithm) || certKeyLength == 0) {
            IMSSdk.mLogger.log(Level.SEVERE, "证书申请失败:没有正确配置证书算法或者密钥长度", (Object[]) new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)});
            XLog.d("证书申请失败:没有正确配置证书算法或者密钥长度" + Arrays.toString(new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        String baseDN = getBaseDN();
        if (TextUtils.isEmpty(baseDN)) {
            strConcat = (!IMSSdk.isAppIndex || TextUtils.isEmpty(IMSSdk.appIndex)) ? str.concat("@").concat(Util.getIdentifier(IMSSdk.mContext)) : str.concat("@").concat(Util.getIdentifier(IMSSdk.mContext)).concat(IMSSdk.appSep).concat(IMSSdk.appIndex);
        } else {
            String strConcat2 = baseDN.contains("CN=") ? baseDN.concat(str).concat("@") : baseDN.concat(",CN=").concat(str).concat("@");
            strConcat = (!IMSSdk.isAppIndex || TextUtils.isEmpty(IMSSdk.appIndex)) ? strConcat2.concat(Util.getIdentifier(IMSSdk.mContext)) : strConcat2.concat(Util.getIdentifier(IMSSdk.mContext)).concat(IMSSdk.appSep).concat(IMSSdk.appIndex);
        }
        String str3 = strConcat;
        HashMap map2 = new HashMap();
        map2.put("username", str);
        if (isPairedCert()) {
            String[] strArrCreateP10DoubleCert = this.infosecCert.createP10DoubleCert(str3, str2, certAlgorithm, certKeyLength);
            String str4 = strArrCreateP10DoubleCert[0];
            if (TextUtils.isEmpty(str4)) {
                IMSSdk.mLogger.log(Level.SEVERE, "证书申请失败:生成P10失败", (Object[]) new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)});
                XLog.d("证书申请失败:生成P10失败" + Arrays.toString(new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)}));
                setLatestResult(new Result(Result.CREATE_P10_FAILED));
                return null;
            }
            map2.put("p10", str4);
            map2.put("protectionpubkey", strArrCreateP10DoubleCert[1]);
            map = map2;
        } else {
            String strCreateP10Native = this.infosecCert.createP10Native(str3, str2, certAlgorithm, certKeyLength, false);
            if (TextUtils.isEmpty(strCreateP10Native)) {
                IMSSdk.mLogger.log(Level.SEVERE, "证书申请失败:生成P10失败", (Object[]) new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)});
                XLog.d("证书申请失败:生成P10失败" + Arrays.toString(new String[]{str, str2, certAlgorithm, String.valueOf(certKeyLength)}));
                setLatestResult(new Result(Result.CREATE_P10_FAILED));
                return null;
            }
            map = map2;
            map.put("p10", strCreateP10Native);
        }
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        return map;
    }

    public boolean certExist(String str) {
        return this.infosecCert.checkCertExist(str);
    }

    public Result certFinal(String str, String str2, JSONObject jSONObject) {
        boolean zImportCert;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            String string = jSONObject.getString("p7b");
            if (jSONObject.has("p7dataenc") && jSONObject.has("encprivatekey") && jSONObject.has("tempukey")) {
                zImportCert = this.infosecCert.importDoubleCert(string, jSONObject.getString("p7dataenc"), jSONObject.getString("encprivatekey"), jSONObject.getString("tempukey"), str, str2);
            } else {
                zImportCert = this.infosecCert.importCert(string, str);
            }
            StringBuilder sb = new StringBuilder();
            sb.append("证书申请结果 ");
            String string2 = Result.IMPORT_CERT_FAILED;
            sb.append(zImportCert ? jSONObject.getString("resultcode") : Result.IMPORT_CERT_FAILED);
            XLog.d(sb.toString());
            if (zImportCert) {
                string2 = jSONObject.getString("resultcode");
            }
            return new Result(string2);
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "证书申请失败:JSON异常", (Throwable) e);
            XLog.d("证书申请失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> certForEnvelopBegin(String str) {
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("dn", str);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "获取服务器加密证书:参数不合法", (Object[]) new String[]{str});
        XLog.d("获取服务器加密证书:参数不合法" + Arrays.toString(new String[]{str}));
        setLatestResult(new Result(Result.INVALID_PARAMETERS));
        return null;
    }

    public Result certForEnvelopFinal(JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            resultCheckResponseData.setResultDesc(jSONObject.getString("encCert"));
            XLog.d("获取服务器加密证书成功");
            return resultCheckResponseData;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取服务器加密证书:JSON异常", (Throwable) e);
            XLog.d("获取服务器加密证书:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public boolean changePIN(String str, String str2, String str3) {
        return this.infosecCert.changePINNative(str, str2, str3);
    }

    public boolean clearCertData(String str) {
        return this.infosecCert.clearData(str);
    }

    public Map<String, String> collaborateCertBegin(String str, String str2, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                setLatestResult(resultCheckResponseData);
                return null;
            }
            String str3 = (String) readCacheData("PUB_KEY_LABEL");
            long jLongValue = ((Long) readCacheData("HOMO_KEY_LABEL")).longValue();
            byte[] bArr = (byte[]) readCacheData("COLLABORATE_SESSION");
            byte[] bArr2 = (byte[]) readCacheData("P10_REQ_INFO");
            String string = jSONObject.getString("data");
            if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative" + Arrays.toString(new String[]{str3, String.valueOf(jLongValue), str2, Base64.encodeToString(bArr, 2), string}));
            }
            String strSignFinalNative = this.jointer.signFinalNative(null, str3, jLongValue, str2, bArr, string, true);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.signFinalNative finalSign = " + strSignFinalNative);
            }
            if (isInfosecCollaborative() && 0 != jLongValue) {
                this.jointer.deleteHomoKeyNative(jLongValue);
            }
            if (bArr2 != null && bArr2.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.makeSM2P10Native" + Arrays.toString(new String[]{Base64.encodeToString(bArr2, 2), strSignFinalNative}));
            }
            String strMakeSM2P10Native = this.jointer.makeSM2P10Native(bArr2, strSignFinalNative);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.makeSM2P10Native, p10 = " + strMakeSM2P10Native);
            }
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("p10", strMakeSM2P10Native);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            return map;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同P10失败:JSON异常", (Throwable) e);
            XLog.d("协同P10失败:JSON异常" + e);
            setLatestResult(new Result(Result.JSON_EXCAPTION));
            return null;
        }
    }

    public Map<String, String> collaborateCertByServerBegin(String str, String str2, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                setLatestResult(resultCheckResponseData);
                return null;
            }
            String str3 = (String) readCacheData("PUB_KEY_LABEL");
            writeCacheData("SERVER_PUB_KEY", jSONObject.getString("spub"));
            String string = jSONObject.getString("cdata");
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.doSignForServerNative" + Arrays.toString(new String[]{str3, str2, string}));
            }
            String strDoSignForServerNative = this.jointer.doSignForServerNative(null, str3, str2, string);
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.doSignForServerNative, signData = " + strDoSignForServerNative);
            }
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("cdata", strDoSignForServerNative);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            map.put("flag", "1");
            return map;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同P10失败:JSON异常", (Throwable) e);
            XLog.d("协同P10失败:JSON异常" + e);
            setLatestResult(new Result(Result.JSON_EXCAPTION));
            return null;
        }
    }

    public Result collaborateCertFinal(String str, String str2, JSONObject jSONObject) {
        boolean zImportHomoSignCertNative;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                XLog.d("collaborateCertFinal 协同证书失败： " + resultCheckResponseData.getResultID());
                return resultCheckResponseData;
            }
            String str3 = (String) readCacheData("PUB_KEY_LABEL");
            String strOptString = IMSSdk.genP10Model() == 2 ? jSONObject.optString("spub") : (String) readCacheData("SERVER_PUB_KEY");
            String string = jSONObject.getString("p7b");
            boolean zHas = jSONObject.has("p7dataenc");
            String string2 = Result.IMPORT_CERT_FAILED;
            if (zHas && jSONObject.has("encprivatekey") && jSONObject.has("tempukey") && jSONObject.has("cdata")) {
                if (IMSSdk.enableDebugLog) {
                    XLog.d("双证模式");
                }
                String string3 = jSONObject.getString("p7dataenc");
                String string4 = jSONObject.getString("encprivatekey");
                String string5 = jSONObject.getString("tempukey");
                String string6 = jSONObject.getString("cdata");
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoSignCertNative" + Arrays.toString(new String[]{string, str, str2, str3, strOptString}));
                }
                boolean zImportHomoSignCertNative2 = this.jointer.importHomoSignCertNative(string, str, str2, str3, strOptString);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoSignCertNative" + zImportHomoSignCertNative2);
                }
                if (!zImportHomoSignCertNative2) {
                    IMSSdk.mLogger.log(Level.SEVERE, "协同证书失败:导入协同签名证书失败", (Object[]) new String[]{string, string3, string5, string6});
                    XLog.d("协同证书失败:导入协同签名证书失败" + Arrays.toString(new String[]{string, string3, string5, string6}));
                    return new Result(Result.IMPORT_CERT_FAILED, "导入协同签名证书失败");
                }
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.decryptCipherNative" + Arrays.toString(new String[]{str, str3, str2, string6, string5}));
                }
                byte[] bArrDecryptCipherNative = this.jointer.decryptCipherNative(str, str3, str2, string6, Base64.decode(string5, 2));
                if (bArrDecryptCipherNative != null && bArrDecryptCipherNative.length > 0 && IMSSdk.enableDebugLog) {
                    XLog.d("jointer.decryptCipherNative" + Base64.encodeToString(bArrDecryptCipherNative, 2));
                }
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoEncCertNative" + Arrays.toString(new String[]{str, str3, str2, string3, string4}));
                }
                zImportHomoSignCertNative = this.jointer.importHomoEncCertNative(str, str3, str2, string3, string4, bArrDecryptCipherNative);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoEncCertNative" + zImportHomoSignCertNative);
                }
                if (!zImportHomoSignCertNative) {
                    IMSSdk.mLogger.log(Level.SEVERE, "协同证书失败:导入协同加密证书失败", (Object[]) new String[]{string, string3, string5, string6});
                    XLog.d("协同证书失败:导入协同加密证书失败" + Arrays.toString(new String[]{string, string3, string5, string6}));
                    return new Result(Result.IMPORT_CERT_FAILED, "导入协同加密证书失败");
                }
            } else {
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoSignCertNative" + Arrays.toString(new String[]{string, str, str2, str3, strOptString}));
                }
                zImportHomoSignCertNative = this.jointer.importHomoSignCertNative(string, str, str2, str3, strOptString);
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.importHomoSignCertNative" + zImportHomoSignCertNative);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append("协同证书结果：");
            sb.append(zImportHomoSignCertNative ? jSONObject.getString("resultcode") : Result.IMPORT_CERT_FAILED);
            XLog.d(sb.toString());
            if (zImportHomoSignCertNative) {
                string2 = jSONObject.getString("resultcode");
            }
            return new Result(string2);
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同证书失败:JSON异常", (Throwable) e);
            XLog.d("协同证书失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public Map<String, String> collaborateP10Begin(String str, String str2, String str3, JSONObject jSONObject) {
        String strConcat;
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                setLatestResult(resultCheckResponseData);
                return null;
            }
            if (str2.length() >= 256) {
                XLog.d("获取服务器公钥失败:PIN过长" + Arrays.toString(new String[]{str2}));
                setLatestResult(new Result(Result.INVALID_PARAMETERS));
                return null;
            }
            String string = jSONObject.getString("publickey");
            String baseDN = getBaseDN();
            if (TextUtils.isEmpty(baseDN)) {
                strConcat = (!IMSSdk.isAppIndex || TextUtils.isEmpty(IMSSdk.appIndex)) ? str.concat("@").concat(Util.getIdentifier(IMSSdk.mContext)) : str.concat("@").concat(Util.getIdentifier(IMSSdk.mContext)).concat(IMSSdk.appSep).concat(IMSSdk.appIndex);
            } else {
                String strConcat2 = baseDN.contains("CN=") ? baseDN.concat(str).concat("@") : baseDN.concat(",CN=").concat(str).concat("@");
                strConcat = (!IMSSdk.isAppIndex || TextUtils.isEmpty(IMSSdk.appIndex)) ? strConcat2.concat(Util.getIdentifier(IMSSdk.mContext)) : strConcat2.concat(Util.getIdentifier(IMSSdk.mContext)).concat(IMSSdk.appSep).concat(IMSSdk.appIndex);
            }
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.genHomoP10PubKeyNative" + Arrays.toString(new String[]{str2, string}));
            }
            String[] strArrGenHomoP10PubKeyNative = this.jointer.genHomoP10PubKeyNative(str2, string);
            String str4 = strArrGenHomoP10PubKeyNative[0];
            String str5 = strArrGenHomoP10PubKeyNative[1];
            String str6 = strArrGenHomoP10PubKeyNative[2];
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.genHomoP10PubKeyNative pubKeyLable " + str4);
                XLog.d("jointer.genHomoP10PubKeyNative clientPubKey " + str5);
                XLog.d("jointer.genHomoP10PubKeyNative finalPubKey " + str6);
            }
            writeCacheData("PUB_KEY_LABEL", str4);
            writeCacheData("SERVER_PUB_KEY", string);
            writeCacheData("FINAL_PUB_KEY", str6);
            long jCreateHomoKeyNative = isInfosecCollaborative() ? this.jointer.createHomoKeyNative(1024) : 0L;
            writeCacheData("HOMO_KEY_LABEL", Long.valueOf(jCreateHomoKeyNative));
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.genSM2P10RequestInfoNative" + Arrays.toString(new String[]{strConcat, str6}));
            }
            byte[] bArrGenSM2P10RequestInfoNative = this.jointer.genSM2P10RequestInfoNative(strConcat, str6, false);
            if (bArrGenSM2P10RequestInfoNative != null && bArrGenSM2P10RequestInfoNative.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.genSM2P10RequestInfoNative, p10ReqInfo = " + Base64.encodeToString(bArrGenSM2P10RequestInfoNative, 2));
            }
            writeCacheData("P10_REQ_INFO", bArrGenSM2P10RequestInfoNative);
            if (bArrGenSM2P10RequestInfoNative != null && bArrGenSM2P10RequestInfoNative.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.signPlainInitNative" + Arrays.toString(new String[]{String.valueOf(jCreateHomoKeyNative), Base64.encodeToString(bArrGenSM2P10RequestInfoNative, 2), str6}));
            }
            byte[][] bArrSignPlainInitNative = this.jointer.signPlainInitNative(jCreateHomoKeyNative, bArrGenSM2P10RequestInfoNative, str6);
            byte[] bArr = bArrSignPlainInitNative[0];
            byte[] bArr2 = bArrSignPlainInitNative[1];
            if (IMSSdk.enableDebugLog) {
                if (bArr != null && bArr.length > 0) {
                    XLog.d("jointer.signPlainInitNative, session = " + Base64.encodeToString(bArr, 2));
                }
                if (bArr2 != null && bArr2.length > 0) {
                    XLog.d("jointer.signPlainInitNative, signInitData = " + Base64.encodeToString(bArr2, 2));
                }
            }
            writeCacheData("COLLABORATE_SESSION", bArr);
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("initdata", Base64.encodeToString(bArr2, 2));
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            if (!TextUtils.isEmpty(str3)) {
                map.put("loginReq", str3);
            }
            return map;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取服务器公钥失败:JSON异常", (Throwable) e);
            XLog.d("获取服务器公钥失败:JSON异常" + e);
            setLatestResult(new Result(Result.JSON_EXCAPTION));
            return null;
        }
    }

    public Map<String, String> collaborateP10ByServerBegin(String str, String str2, String str3) {
        if (str2.length() >= 256) {
            XLog.d("获取服务器公钥失败:PIN过长" + Arrays.toString(new String[]{str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.genHomoP10PubKeyNative" + Arrays.toString(new String[]{str2, null}));
        }
        String[] strArrGenHomoP10PubKeyNative = this.jointer.genHomoP10PubKeyNative(str2, null);
        String str4 = strArrGenHomoP10PubKeyNative[0];
        String str5 = strArrGenHomoP10PubKeyNative[1];
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.genHomoP10PubKeyNative pubKeyLable " + str4);
            XLog.d("jointer.genHomoP10PubKeyNative clientPubKey " + str5);
        }
        writeCacheData("PUB_KEY_LABEL", str4);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("cpub", str5);
        map.put("num", new InfosecOTP().getOTP(str.concat("_").concat("COLLABORATIVE_OTP_SEED"), str, "GUOMI", System.currentTimeMillis() / 1000, null, 6, 60));
        map.put("imei", Util.getIdentifier(IMSSdk.mContext));
        if (!TextUtils.isEmpty(str3)) {
            map.put("loginReq", str3);
        }
        return map;
    }

    public byte[] decryptByCert(String str, String str2, byte[] bArr, boolean z) {
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("certDecryptCipherNative " + Arrays.toString(new String[]{str, str2, Base64.encodeToString(bArr, 2), String.valueOf(z)}));
        }
        byte[] bArrCertDecryptCipherNative = this.infosecCert.certDecryptCipherNative(str2, str, bArr, z);
        if (bArrCertDecryptCipherNative != null && bArrCertDecryptCipherNative.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("certDecryptCipherNative " + Base64.encodeToString(bArrCertDecryptCipherNative, 2));
        }
        return bArrCertDecryptCipherNative;
    }

    public Map<String, String> decryptByCertCollaborativeBegin(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同解密失败:参数不合法", (Object[]) new String[]{str, str2});
            XLog.d("协同解密失败:参数不合法" + Arrays.toString(new String[]{str, str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(Base64.decode(str2, 2), 1, 65);
        if (bArrCopyOfRange != null && bArrCopyOfRange.length > 0) {
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            map.put("c1", Base64.encodeToString(bArrCopyOfRange, 2));
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "协同解密失败:解密C1失败", (Object[]) new String[]{str, str2, "C1 is null"});
        XLog.d("协同解密失败:解密C1失败" + Arrays.toString(new String[]{str, str2, "C1 is null"}));
        setLatestResult(new Result(Result.CERT_CRYPTO_FAILED));
        return null;
    }

    public Result decryptByCertCollaborativeFinal(String str, String str2, String str3, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            if (str2.length() >= 256) {
                XLog.d("协同解密失败,PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            byte[] bArrDecode = Base64.decode(str3, 2);
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArrDecode, 1, bArrDecode.length);
            String string = jSONObject.getString("cdata");
            if (bArrCopyOfRange != null && bArrCopyOfRange.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.decryptCipherNative" + Arrays.toString(new String[]{str, null, str2, string, Base64.encodeToString(bArrCopyOfRange, 2)}));
            }
            byte[] bArrDecryptCipherNative = this.jointer.decryptCipherNative(str, null, str2, string, bArrCopyOfRange);
            if (bArrDecryptCipherNative != null && bArrDecryptCipherNative.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("jointer.decryptCipherNative" + Base64.encodeToString(bArrDecryptCipherNative, 2));
            }
            if (bArrDecryptCipherNative == null || bArrDecryptCipherNative.length <= 0) {
                resultCheckResponseData = new Result(Result.CERT_CRYPTO_FAILED);
            } else {
                resultCheckResponseData.setResultDesc(Base64.encodeToString(bArrDecryptCipherNative, 2));
            }
            XLog.d("协同解密成功");
            return resultCheckResponseData;
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同解密失败:JSON异常", (Throwable) e);
            XLog.d("协同解密失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public boolean deleteCert(String str) {
        if (!TextUtils.isEmpty(str) && certExist(str)) {
            return this.infosecCert.deleteCertNative(str);
        }
        return false;
    }

    public byte[] encryptByCert(String str, byte[] bArr) {
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("certEncryptDataNative " + Arrays.toString(new String[]{str, Base64.encodeToString(bArr, 2)}));
        }
        byte[] bArrCertEncryptDataNative = this.infosecCert.certEncryptDataNative(str, bArr);
        if (bArrCertEncryptDataNative != null && bArrCertEncryptDataNative.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("certEncryptDataNative " + Base64.encodeToString(bArrCertEncryptDataNative, 2));
        }
        return bArrCertEncryptDataNative;
    }

    public String getCertField(String str, int i) {
        Date notAfter;
        if (6 == i) {
            Date notBefore = this.infosecCert.getCert(str).getNotBefore();
            if (notBefore != null) {
                return new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(notBefore);
            }
        } else if (7 == i && (notAfter = this.infosecCert.getCert(str).getNotAfter()) != null) {
            return new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss").format(notAfter);
        }
        String certInfoNative = this.infosecCert.getCertInfoNative(getCertString(str), i);
        if (TextUtils.isEmpty(certInfoNative) || !certInfoNative.contains("\\x")) {
            return certInfoNative;
        }
        try {
            return URLDecoder.decode(certInfoNative.replace("\\x", "%"), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public String getCertPubKey(String str) {
        return this.infosecCert.getPublicKey(str);
    }

    public String getCertString(String str) {
        try {
            X509Certificate cert = this.infosecCert.getCert(str);
            if (cert == null) {
                return null;
            }
            return Base64.encodeToString(cert.getEncoded(), 2);
        } catch (CertificateEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getEncCert(String str) {
        return this.infosecCert.getEncryptCertNative(str);
    }

    public String makeEnvelop(String str, String str2, boolean z, byte[] bArr) {
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("makeEnvelopeNative " + Arrays.toString(new String[]{str, str2, String.valueOf(z), Base64.encodeToString(bArr, 2)}));
        }
        String strMakeEnvelopeNative = new InfosecSign().makeEnvelopeNative(str, str2, bArr, z);
        if (IMSSdk.enableDebugLog) {
            XLog.d("makeEnvelopeNative " + strMakeEnvelopeNative);
        }
        return strMakeEnvelopeNative;
    }

    public String makeEnvelopWithCert(String str, String str2, byte[] bArr) {
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("externalMakeEnvelopeNative " + Arrays.toString(new String[]{str, str2, Base64.encodeToString(bArr, 2)}));
        }
        String strExternalMakeEnvelopeNative = new InfosecSign().externalMakeEnvelopeNative(str, str2, bArr);
        if (IMSSdk.enableDebugLog) {
            XLog.d("externalMakeEnvelopeNative " + strExternalMakeEnvelopeNative);
        }
        return strExternalMakeEnvelopeNative;
    }

    public String makeEnvelopWithPubCert(String str, String str2, byte[] bArr) {
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("externalMakeEnvelopeNative " + Arrays.toString(new String[]{str, str2, Base64.encodeToString(bArr, 2)}));
        }
        String strExternalMakeEnvelopeNative = new InfosecSign().externalMakeEnvelopeNative(str, str2, bArr);
        if (IMSSdk.enableDebugLog) {
            XLog.d("externalMakeEnvelopeNative " + strExternalMakeEnvelopeNative);
        }
        return strExternalMakeEnvelopeNative;
    }

    public String makeSignedEnvelop(String str, String str2, String str3, byte[] bArr, String str4, String str5) {
        InfosecSign infosecSign = new InfosecSign();
        if (!isCollaborative()) {
            if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
                XLog.d("makeSignAndEnvelopeNative " + Arrays.toString(new String[]{str2, str, str3, str5, Base64.encodeToString(bArr, 2), str4}));
            }
            String strMakeSignAndEnvelopeNative = infosecSign.makeSignAndEnvelopeNative(str2, str, str3, str5, bArr, str4);
            if (IMSSdk.enableDebugLog) {
                XLog.d("makeSignAndEnvelopeNative " + strMakeSignAndEnvelopeNative);
            }
            return strMakeSignAndEnvelopeNative;
        }
        this.jointer.setUser(str);
        this.jointer.setPIN(str2);
        if (bArr != null && bArr.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("makeXTSignAndEnvelopeNative " + Arrays.toString(new String[]{str2, str, str3, str5, Base64.encodeToString(bArr, 2), str4}));
        }
        String strMakeXTSignAndEnvelopeNative = infosecSign.makeXTSignAndEnvelopeNative(str2, str, str3, str5, bArr, str4, this.jointer);
        if (IMSSdk.enableDebugLog) {
            XLog.d("makeXTSignAndEnvelopeNative " + strMakeXTSignAndEnvelopeNative);
        }
        return strMakeXTSignAndEnvelopeNative;
    }

    public Map<String, String> openCollaorativeEnvelopBegin(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同解密信封失败:参数不合法", (Object[]) new String[]{str, str2});
            XLog.d("协同解密信封失败:参数不合法" + Arrays.toString(new String[]{str, str2}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.PKCS7GetC1WithEnvelopeNative" + Arrays.toString(new String[]{str, str2}));
        }
        String strPKCS7GetC1WithEnvelopeNative = this.jointer.PKCS7GetC1WithEnvelopeNative(str, str2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("jointer.PKCS7GetC1WithEnvelopeNative,C1 = " + strPKCS7GetC1WithEnvelopeNative);
        }
        if (!TextUtils.isEmpty(strPKCS7GetC1WithEnvelopeNative)) {
            HashMap map = new HashMap();
            map.put("username", str);
            map.put("imei", Util.getIdentifier(IMSSdk.mContext));
            map.put("c1", strPKCS7GetC1WithEnvelopeNative);
            return map;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "协同解密信封失败:解密C1失败", (Object[]) new String[]{str, str2, strPKCS7GetC1WithEnvelopeNative});
        XLog.d("协同解密信封失败:解密C1失败" + Arrays.toString(new String[]{str, str2, strPKCS7GetC1WithEnvelopeNative}));
        setLatestResult(new Result(Result.OPEN_ENVELOPE_DATA_FAILED));
        return null;
    }

    public Result openCollaorativeEnvelopFinal(String str, String str2, String str3, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            String string = jSONObject.getString("cdata");
            if (IMSSdk.enableDebugLog) {
                XLog.d("jointer.PKCS7DecryptWithPINNative" + Arrays.toString(new String[]{str, str2, str3, string}));
            }
            byte[] bArrPKCS7DecryptWithPINNative = this.jointer.PKCS7DecryptWithPINNative(str, str2, str3, string);
            if (bArrPKCS7DecryptWithPINNative != null && bArrPKCS7DecryptWithPINNative.length != 0) {
                if (IMSSdk.enableDebugLog) {
                    XLog.d("jointer.PKCS7DecryptWithPINNative,plainBytes = " + Base64.encodeToString(bArrPKCS7DecryptWithPINNative, 2));
                }
                resultCheckResponseData.setResultDesc(Base64.encodeToString(bArrPKCS7DecryptWithPINNative, 2));
                XLog.d("协同解密信封成功");
                return resultCheckResponseData;
            }
            XLog.d("协同解密信封失败， jointer.PKCS7DecryptWithPINNative 返回 null");
            return new Result(Result.OPEN_ENVELOPE_DATA_FAILED);
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "协同解密信封失败:JSON异常", (Throwable) e);
            XLog.d("协同解密信封失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public byte[] openEnvelop(String str, String str2, boolean z, String str3) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("openEnvelopeNative " + Arrays.toString(new String[]{str2, str, str3, String.valueOf(z)}));
        }
        byte[] bArrOpenEnvelopeNative = new InfosecSign().openEnvelopeNative(str2, str, str3, z);
        if (bArrOpenEnvelopeNative != null && bArrOpenEnvelopeNative.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("openEnvelopeNative " + Base64.encodeToString(bArrOpenEnvelopeNative, 2));
        }
        return bArrOpenEnvelopeNative;
    }

    public byte[] openEnvelopWithPriKey(String str, String str2, String str3, String str4) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("externalOpenEnvelopeNative " + Arrays.toString(new String[]{str, str2, str3, str4}));
        }
        byte[] bArrExternalOpenEnvelopeNative = new InfosecSign().externalOpenEnvelopeNative(str, str2, str3, str4);
        if (bArrExternalOpenEnvelopeNative != null && bArrExternalOpenEnvelopeNative.length > 0 && IMSSdk.enableDebugLog) {
            XLog.d("externalOpenEnvelopeNative " + Base64.encodeToString(bArrExternalOpenEnvelopeNative, 2));
        }
        return bArrExternalOpenEnvelopeNative;
    }

    public Map<String, String> serverPubKeyBegin(String str, String str2) {
        if (TextUtils.isEmpty(str) || !isCollaborative()) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取服务器公钥失败:参数不合法", (Object[]) new String[]{str});
            XLog.d("获取服务器公钥失败:参数不合法" + Arrays.toString(new String[]{str}));
            setLatestResult(new Result(Result.INVALID_PARAMETERS));
            return null;
        }
        String certAlgorithm = getCertAlgorithm();
        if (certAlgorithm.endsWith("rsa") || certAlgorithm.endsWith(IHSM.RSA)) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取服务器公钥失败:错误的算法", (Object[]) new String[]{str, certAlgorithm});
            XLog.d("获取服务器公钥失败:错误的算法" + Arrays.toString(new String[]{str, certAlgorithm}));
            setLatestResult(new Result(Result.INVALID_ALGORITHM));
            return null;
        }
        String identifier = Util.getIdentifier(IMSSdk.mContext);
        HashMap map = new HashMap();
        map.put("username", str);
        map.put("isnew", "1");
        map.put("imei", identifier);
        if (!TextUtils.isEmpty(str2)) {
            map.put("loginReq", str2);
        }
        return map;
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

    public Result statusOnLineFinal(String str, JSONObject jSONObject) {
        try {
            Result resultCheckResponseData = checkResponseData(jSONObject);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultCheckResponseData.getResultID())) {
                return resultCheckResponseData;
            }
            JSONObject jSONObject2 = new JSONObject();
            String str2 = "1";
            jSONObject2.put("localCertExist", certExist(str) ? "1" : "0");
            String strOptString = jSONObject.optString("userstate");
            if (!TextUtils.isEmpty(strOptString)) {
                jSONObject2.put("userstate", strOptString);
            }
            String strOptString2 = jSONObject.optString("certstate");
            if (!TextUtils.isEmpty(strOptString2)) {
                jSONObject2.put("certstate", strOptString2);
            }
            String strOptString3 = jSONObject.optString("certNotAfter");
            if (!TextUtils.isEmpty(strOptString3)) {
                jSONObject2.put("certnotafter", strOptString3);
                jSONObject2.put("isexpired", new Date().after(new SimpleDateFormat(WebinarInfoRemote.TIME_PATTERN3).parse(strOptString3)) ? "1" : "0");
            }
            String strOptString4 = jSONObject.optString("sn");
            if (!TextUtils.isEmpty(strOptString4)) {
                jSONObject2.put("sn", strOptString4);
                if (!getCertField(str, 1).equalsIgnoreCase(strOptString4)) {
                    str2 = "0";
                }
                jSONObject2.put("isSame", str2);
            }
            resultCheckResponseData.setResultDesc(jSONObject2.toString());
            XLog.d("获取状态成功：" + resultCheckResponseData.getResultID());
            return resultCheckResponseData;
        } catch (ParseException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取状态失败:日期格式化异常", (Throwable) e);
            XLog.d("获取状态失败:日期格式化异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        } catch (JSONException e2) {
            IMSSdk.mLogger.log(Level.SEVERE, "获取状态失败:JSON异常", (Throwable) e2);
            XLog.d("获取状态失败:JSON异常" + e2);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    public int verifyPIN(String str, String str2) {
        return this.infosecCert.checkPINNative(str, str2);
    }
}
