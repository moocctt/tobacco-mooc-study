package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import android.text.TextUtils;
import cn.com.infosec.mobile.android.IMSCertAndTokenAction;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.KeyStoreUtil;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Map;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertAndTokenManager {
    private CertManager certManager;
    private IMSCertAndTokenAction imsCertAndTokenAction;
    private boolean isUpdate;
    private TokenManager tokenManager;

    public CertAndTokenManager(Context context) {
        this.certManager = new CertManager(context);
        this.tokenManager = new TokenManager(context);
        this.imsCertAndTokenAction = new IMSCertAndTokenAction(context);
    }

    private Result collaborateCert(String str, String str2, JSONObject jSONObject) {
        try {
            Map<String, String> mapCollaborateCertBegin = this.imsCertAndTokenAction.collaborateCertBegin(str, str2, jSONObject);
            if (mapCollaborateCertBegin == null) {
                return this.imsCertAndTokenAction.getLatestResult();
            }
            return this.imsCertAndTokenAction.collaborateCertFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCertAndUpdateOptKey" : "/cert/requestCertAndGetOptKey"), mapCollaborateCertBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result collaborateP10(String str, String str2, JSONObject jSONObject) {
        try {
            Map<String, String> mapCollaborateP10Begin = this.imsCertAndTokenAction.collaborateP10Begin(str, str2, null, jSONObject);
            if (mapCollaborateP10Begin == null) {
                return this.imsCertAndTokenAction.getLatestResult();
            }
            return collaborateCert(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateP10Begin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result doGet(String str, String str2) {
        Result resultCertFinal;
        try {
            if (!IMSSdk.isCertAvailable() || !IMSSdk.isTokenAvailable()) {
                IMSSdk.mLogger.log(Level.SEVERE, "获取服务器公钥失败:没有证书或者令牌权限", (Object[]) new String[]{str});
                XLog.d("获取服务器公钥失败:没有证书或者令牌权限" + str);
                new Result(Result.PERMISSION_DENIED);
            } else if (this.imsCertAndTokenAction.genP10Model() != 0) {
                IMSSdk.mLogger.log(Level.SEVERE, "获取服务器公钥失败:不支持服务器端生成P10模式", (Object[]) new String[]{str});
                XLog.d("获取服务器公钥失败:不支持服务器端生成P10模式" + str);
                new Result(Result.INVALID_PARAMETERS, "不支持服务器端生成P10模式");
            }
            if (this.imsCertAndTokenAction.isCollaborative()) {
                Map<String, String> mapServerPubKeyBegin = this.imsCertAndTokenAction.serverPubKeyBegin(str, null);
                if (mapServerPubKeyBegin == null) {
                    this.imsCertAndTokenAction.getLatestResult();
                }
                resultCertFinal = collaborateP10(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/genenrateKey"), mapServerPubKeyBegin));
            } else {
                Map<String, String> mapCertBegin = this.imsCertAndTokenAction.certBegin(str, str2);
                if (mapCertBegin == null) {
                    this.imsCertAndTokenAction.getLatestResult();
                }
                resultCertFinal = this.imsCertAndTokenAction.certFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCertAndUpdateOptKey" : "/cert/requestCertAndGetOptKey"), mapCertBegin));
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", TextUtils.equals(Result.OPERATION_SUCCEED, resultCertFinal.getResultID()) ? "0" : "1");
            jSONObject.put("errmsg", resultCertFinal.getResultDesc());
            resultCertFinal.setResultDesc(jSONObject.toString());
            return resultCertFinal;
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private static Result doUserSignUp(String str) throws JSONException {
        UserManager userManager = new UserManager(IMSSdk.mContext);
        Result signCode = userManager.getSignCode(str, userManager.getUID(str), 4);
        String resultDesc = TextUtils.equals(Result.OPERATION_SUCCEED, signCode.getResultID()) ? signCode.getResultDesc() : null;
        if (TextUtils.isEmpty(resultDesc)) {
            Result resultNewUser = userManager.newUser(str, "jxxyuser", null, null, 4, 2);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultNewUser.getResultID())) {
                return resultNewUser;
            }
            resultDesc = new JSONObject(resultNewUser.getResultDesc()).optString("code");
        }
        if (TextUtils.isEmpty(resultDesc)) {
            return new Result(Result.REQUEST_STATUS_FAILED, "无法获取注册码");
        }
        Result resultSignUp = userManager.signUp(str, resultDesc);
        if (TextUtils.equals(Result.OPERATION_SUCCEED, resultSignUp.getResultID())) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", "1");
            jSONObject.put("uid", userManager.getUID(str));
            resultSignUp.setResultDesc(jSONObject.toString());
        }
        return resultSignUp;
    }

    public Result getStatusOnLine(String str) {
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = KeyStoreUtil.getInstance(IMSSdk.mContext).initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                return resultInitCheck;
            }
        }
        try {
            UserManager userManager = new UserManager(IMSSdk.mContext);
            if (TextUtils.equals("RS0003", userManager.queryCert(str).getResultID())) {
                return doUserSignUp(str);
            }
            Result statusOnLine = this.certManager.getStatusOnLine(str);
            String uid = userManager.getUID(str);
            if (TextUtils.equals("RS0003", statusOnLine.getResultID())) {
                return doUserSignUp(str);
            }
            if (TextUtils.equals(Result.OPERATION_SUCCEED, statusOnLine.getResultID())) {
                JSONObject jSONObject = new JSONObject(statusOnLine.getResultDesc());
                String strOptString = jSONObject.optString("userstate");
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals("1", strOptString)) {
                    String strOptString2 = jSONObject.optString("certstate");
                    if (!TextUtils.isEmpty(strOptString2) && TextUtils.equals("3", strOptString2)) {
                        String strOptString3 = jSONObject.optString("localCertExist");
                        if (!TextUtils.isEmpty(strOptString3) && !TextUtils.equals("1", strOptString3)) {
                            if (TextUtils.isEmpty(uid)) {
                                return doUserSignUp(str);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("status", "1");
                            jSONObject2.put("uid", uid);
                            statusOnLine.setResultDesc(jSONObject2.toString());
                            return statusOnLine;
                        }
                        String strOptString4 = jSONObject.optString("isexpired");
                        if (!TextUtils.isEmpty(strOptString4) && TextUtils.equals("1", strOptString4)) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("status", "1");
                            jSONObject3.put("uid", uid);
                            statusOnLine.setResultDesc(jSONObject3.toString());
                            return statusOnLine;
                        }
                        String strOptString5 = jSONObject.optString("isSame");
                        if (!TextUtils.isEmpty(strOptString5) && !TextUtils.equals("1", strOptString5)) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("status", "1");
                            jSONObject4.put("uid", uid);
                            statusOnLine.setResultDesc(jSONObject4.toString());
                            return statusOnLine;
                        }
                    }
                    JSONObject jSONObject5 = new JSONObject();
                    jSONObject5.put("status", "1");
                    jSONObject5.put("uid", uid);
                    statusOnLine.setResultDesc(jSONObject5.toString());
                    return statusOnLine;
                }
                return doUserSignUp(str);
            }
            TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
            Result statusOnLine2 = tokenManager.getStatusOnLine(str);
            if (TextUtils.equals("RS0003", statusOnLine2.getResultID())) {
                return doUserSignUp(str);
            }
            if (TextUtils.equals(Result.STATUS_NOT_ACQUIRED, statusOnLine2.getResultID()) || TextUtils.equals(Result.STATUS_LOCKED, statusOnLine2.getResultID()) || TextUtils.equals(Result.STATUS_REVOKED, statusOnLine2.getResultID())) {
                Result result = new Result(Result.OPERATION_SUCCEED);
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("status", "1");
                jSONObject6.put("uid", uid);
                result.setResultDesc(jSONObject6.toString());
                return result;
            }
            if (!TextUtils.equals(Result.STATUS_EFFECTIVE, statusOnLine2.getResultID())) {
                return statusOnLine2;
            }
            if (tokenManager.isSeedExist(str)) {
                Result result2 = new Result(Result.OPERATION_SUCCEED);
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("status", "0");
                result2.setResultDesc(jSONObject7.toString());
                return result2;
            }
            Result result3 = new Result(Result.OPERATION_SUCCEED);
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("status", "1");
            jSONObject8.put("uid", uid);
            result3.setResultDesc(jSONObject8.toString());
            return result3;
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public void request(String str, String str2, Result.ResultListener resultListener) {
        this.isUpdate = false;
        resultListener.handleResult(doGet(str, str2));
    }

    public void update(String str, String str2, Result.ResultListener resultListener) {
        this.isUpdate = true;
        resultListener.handleResult(doGet(str, str2));
    }

    public Result request(String str, String str2) {
        try {
            Result resultRequestCert = this.certManager.requestCert(str, str2);
            String str3 = "0";
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestCert.getResultID())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestCert.getResultID()) ? "0" : "1");
                jSONObject.put("errmsg", resultRequestCert.getResultDesc());
                resultRequestCert.setResultDesc(jSONObject.toString());
            }
            Result resultRequestSeed = this.tokenManager.requestSeed(str, str2);
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestSeed.getResultID())) {
                str3 = "1";
            }
            jSONObject2.put("status", str3);
            jSONObject2.put("errmsg", resultRequestSeed.getResultDesc());
            resultRequestSeed.setResultDesc(jSONObject2.toString());
            return resultRequestSeed;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Result update(String str, String str2) {
        try {
            Result resultUpdateCert = this.certManager.updateCert(str, str2);
            String str3 = "0";
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultUpdateCert.getResultID())) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("status", TextUtils.equals(Result.OPERATION_SUCCEED, resultUpdateCert.getResultID()) ? "0" : "1");
                jSONObject.put("errmsg", resultUpdateCert.getResultDesc());
                resultUpdateCert.setResultDesc(jSONObject.toString());
            }
            Result resultUpdateSeed = this.tokenManager.updateSeed(str, str2);
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultUpdateSeed.getResultID())) {
                str3 = "1";
            }
            jSONObject2.put("status", str3);
            jSONObject2.put("errmsg", resultUpdateSeed.getResultDesc());
            resultUpdateSeed.setResultDesc(jSONObject2.toString());
            return resultUpdateSeed;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
