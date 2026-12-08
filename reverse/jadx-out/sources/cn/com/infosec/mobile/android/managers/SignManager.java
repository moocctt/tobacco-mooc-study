package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import android.text.TextUtils;
import cn.com.infosec.mobile.android.IMSCertAction;
import cn.com.infosec.mobile.android.IMSError;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.IMSSignAction;
import cn.com.infosec.mobile.android.Jointer;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.KeyStoreUtil;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Map;
import java.util.logging.Level;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SignManager {
    private IMSCertAction imsCertAction;
    private IMSSignAction imsSignAction;
    private KeyStoreUtil keyStoreUtil;
    private Context mContext;

    public SignManager(Context context) {
        this.mContext = context;
        this.imsSignAction = new IMSSignAction(context);
        this.imsCertAction = new IMSCertAction(context);
        this.keyStoreUtil = KeyStoreUtil.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doHashSign(String str, String str2, byte[] bArr, int i, String str3, Result.ResultListener resultListener) {
        IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
        if (iMSSignAction.isCollaborative()) {
            Jointer jointer = new Jointer();
            Map<String, String> mapCollaborateSignBegin = iMSSignAction.collaborateSignBegin(str, bArr, true, jointer);
            if (mapCollaborateSignBegin == null) {
                resultListener.handleResult(iMSSignAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, iMSSignAction, str, str2, bArr, i, jointer) { // from class: cn.com.infosec.mobile.android.managers.SignManager.4
                    final /* synthetic */ SignManager this$0;
                    final /* synthetic */ String val$PIN;
                    final /* synthetic */ IMSSignAction val$imsSignAction;
                    final /* synthetic */ Jointer val$jointer;
                    final /* synthetic */ byte[] val$plain;
                    final /* synthetic */ Result.ResultListener val$resultListener;
                    final /* synthetic */ int val$type;
                    final /* synthetic */ String val$userName;

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public void onFailed(String str4) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                    public void onSucceed2(JSONObject jSONObject) {
                    }
                });
                return;
            }
        }
        String strSignHash = iMSSignAction.signHash(str, str2, bArr, i, str3);
        if (!TextUtils.isEmpty(strSignHash)) {
            resultListener.handleResult(new Result(Result.OPERATION_SUCCEED, strSignHash));
            return;
        }
        String string = new IMSError().toString();
        IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
        XLog.d("HashSign签名失败:".concat(string));
        resultListener.handleResult(new Result(Result.SIGN_FAILED, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSign(final String str, final String str2, final byte[] bArr, final int i, final Result.ResultListener resultListener) {
        final IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
        if (iMSSignAction.isCollaborative()) {
            final Jointer jointer = new Jointer();
            Map<String, String> mapCollaborateSignBegin = iMSSignAction.collaborateSignBegin(str, bArr, false, jointer);
            if (mapCollaborateSignBegin == null) {
                resultListener.handleResult(iMSSignAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignBegin, new NetworkInterface.NetworkCallback<JSONObject>() { // from class: cn.com.infosec.mobile.android.managers.SignManager.2
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public void onFailed(String str3) {
                        resultListener.handleResult(new Result(Result.SIGN_FAILED, str3));
                        IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(str3));
                        XLog.d("签名失败:".concat(str3));
                    }

                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public void onSucceed(JSONObject jSONObject) {
                        resultListener.handleResult(iMSSignAction.collaborateSignFinal(str, str2, bArr, i, super.decodeFilter(jSONObject), jointer));
                    }
                });
                return;
            }
        }
        String strSign = iMSSignAction.sign(str, str2, bArr, i);
        if (!TextUtils.isEmpty(strSign)) {
            resultListener.handleResult(new Result(Result.OPERATION_SUCCEED, strSign));
            return;
        }
        String string = new IMSError().toString();
        IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
        XLog.d("签名失败，signData = null");
        resultListener.handleResult(new Result(Result.SIGN_FAILED, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSignFrontAuth(String str, String str2, byte[] bArr, int i, long j, String str3, Result.ResultListener resultListener) {
        IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
        if (iMSSignAction.isCollaborative()) {
            Jointer jointer = new Jointer();
            Map<String, String> mapCollaborateSignFrontAuthBegin = iMSSignAction.collaborateSignFrontAuthBegin(str, str2, bArr, j, str3, false, jointer);
            if (mapCollaborateSignFrontAuthBegin == null) {
                resultListener.handleResult(iMSSignAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNewFrontAuthPwd"), mapCollaborateSignFrontAuthBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, iMSSignAction, str, str2, bArr, i, j, str3, jointer) { // from class: cn.com.infosec.mobile.android.managers.SignManager.10
                    final /* synthetic */ SignManager this$0;
                    final /* synthetic */ String val$PIN;
                    final /* synthetic */ IMSSignAction val$imsSignAction;
                    final /* synthetic */ Jointer val$jointer;
                    final /* synthetic */ String val$otpChallenge;
                    final /* synthetic */ long val$otpTime;
                    final /* synthetic */ byte[] val$plain;
                    final /* synthetic */ Result.ResultListener val$resultListener;
                    final /* synthetic */ int val$type;
                    final /* synthetic */ String val$userName;

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public void onFailed(String str4) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                    public void onSucceed2(JSONObject jSONObject) {
                    }
                });
                return;
            }
        }
        String strSign = iMSSignAction.sign(str, str2, bArr, i);
        if (!TextUtils.isEmpty(strSign)) {
            resultListener.handleResult(new Result(Result.OPERATION_SUCCEED, strSign));
            return;
        }
        String string = new IMSError().toString();
        IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
        XLog.d("签名失败:".concat(string));
        resultListener.handleResult(new Result(Result.SIGN_FAILED, string));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSignWithToken(String str, String str2, byte[] bArr, int i, long j, String str3, Result.ResultListener resultListener) {
        IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
        if (iMSSignAction.isCollaborative()) {
            Jointer jointer = new Jointer();
            Map<String, String> mapCollaborateSignWithTokenBegin = iMSSignAction.collaborateSignWithTokenBegin(str, str2, bArr, j, str3, false, jointer);
            if (mapCollaborateSignWithTokenBegin == null) {
                resultListener.handleResult(iMSSignAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignWithTokenBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, iMSSignAction, str, str2, bArr, i, j, str3, jointer) { // from class: cn.com.infosec.mobile.android.managers.SignManager.11
                    final /* synthetic */ SignManager this$0;
                    final /* synthetic */ String val$PIN;
                    final /* synthetic */ IMSSignAction val$imsSignAction;
                    final /* synthetic */ Jointer val$jointer;
                    final /* synthetic */ String val$otpChallenge;
                    final /* synthetic */ long val$otpTime;
                    final /* synthetic */ byte[] val$plain;
                    final /* synthetic */ Result.ResultListener val$resultListener;
                    final /* synthetic */ int val$type;
                    final /* synthetic */ String val$userName;

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public void onFailed(String str4) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                    public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                    public void onSucceed2(JSONObject jSONObject) {
                    }
                });
                return;
            }
        }
        String strSign = iMSSignAction.sign(str, str2, bArr, i);
        if (!TextUtils.isEmpty(strSign)) {
            resultListener.handleResult(new Result(Result.OPERATION_SUCCEED, strSign));
            return;
        }
        String string = new IMSError().toString();
        IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
        XLog.d("签名失败:".concat(string));
        resultListener.handleResult(new Result(Result.SIGN_FAILED, string));
    }

    public boolean attachVerifyLocal(String str) {
        return this.imsSignAction.attachVerifyLocal(str);
    }

    public void attachVerifyOnLine(String str, final Result.ResultListener resultListener) {
        Map<String, String> mapAttachVerifyBegin = this.imsSignAction.attachVerifyBegin(str);
        if (mapAttachVerifyBegin == null) {
            resultListener.handleResult(this.imsSignAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/attachedVerify"), mapAttachVerifyBegin, new NetworkInterface.NetworkCallback<JSONObject>() { // from class: cn.com.infosec.mobile.android.managers.SignManager.7
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str2) {
                    resultListener.handleResult(new Result(Result.VERIFY_SIGNATURE_FAILED, str2));
                    IMSSdk.mLogger.log(Level.SEVERE, "attach验签失败:".concat(str2));
                }

                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onSucceed(JSONObject jSONObject) {
                    resultListener.handleResult(SignManager.this.imsSignAction.verifyFinal(super.decodeFilter(jSONObject)));
                }
            });
        }
    }

    public boolean detachVerifyLocal(String str, byte[] bArr) {
        return this.imsSignAction.detachVerifyLocal(str, bArr);
    }

    public void detachVerifyOnLine(String str, String str2, Result.ResultListener resultListener) {
        Map<String, String> mapDetachVerifyBegin = this.imsSignAction.detachVerifyBegin(str, str2);
        if (mapDetachVerifyBegin == null) {
            resultListener.handleResult(this.imsSignAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/detachedVerify"), mapDetachVerifyBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.6
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ Result.ResultListener val$resultListener;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str3) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject) {
                }
            });
        }
    }

    public boolean rawVerifyLocal(String str, byte[] bArr, String str2) {
        return this.imsSignAction.rawVerifyLocal(str, bArr, str2);
    }

    public void rawVerifyOnLine(String str, String str2, String str3, Result.ResultListener resultListener) {
        Map<String, String> mapRawVerifyBegin = this.imsSignAction.rawVerifyBegin(str, str2, str3);
        if (mapRawVerifyBegin == null) {
            resultListener.handleResult(this.imsSignAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/rawVerify"), mapRawVerifyBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.5
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ Result.ResultListener val$resultListener;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str4) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject) {
                }
            });
        }
    }

    public void sign(final String str, final String str2, final byte[] bArr, final int i, final Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (i != 0 && i != 1 && i != 2) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else if (this.imsCertAction.certExist(str)) {
            new CertManager(this.mContext).verifyPIN(str, str2, new Result.ResultListener() { // from class: cn.com.infosec.mobile.android.managers.SignManager.1
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                    if (TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID())) {
                        SignManager.this.doSign(str, str2, bArr, i, resultListener);
                    } else {
                        resultListener.handleResult(result);
                    }
                }
            });
        } else {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
        }
    }

    public void signFrontAuth(String str, String str2, byte[] bArr, int i, long j, String str3, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0 || 0 == j || j < 0 || TextUtils.isEmpty(str3)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (i != 0 && i != 1 && i != 2) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else if (this.imsCertAction.certExist(str)) {
            new CertManager(this.mContext).verifyPIN(str, str2, new Result.ResultListener(this, str, str2, bArr, i, j, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.8
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$otpChallenge;
                final /* synthetic */ long val$otpTime;
                final /* synthetic */ byte[] val$plain;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ int val$type;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        } else {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
        }
    }

    public void signHash(String str, String str2, byte[] bArr, int i, String str3, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (i != 0 && i != 1 && i != 2) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (TextUtils.isEmpty(str3)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!str3.equalsIgnoreCase("sm3")) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else if (this.imsCertAction.certExist(str)) {
            new CertManager(this.mContext).verifyPIN(str, str2, new Result.ResultListener(this, str, str2, bArr, i, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.3
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$hashAlg;
                final /* synthetic */ byte[] val$plain;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ int val$type;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        } else {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
        }
    }

    public void signWithToken(String str, String str2, byte[] bArr, int i, long j, String str3, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0 || 0 == j || j < 0 || TextUtils.isEmpty(str3)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (i != 0 && i != 1 && i != 2) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else if (this.imsCertAction.certExist(str)) {
            new CertManager(this.mContext).verifyPIN(str, str2, new Result.ResultListener(this, str, str2, bArr, i, j, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.9
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$otpChallenge;
                final /* synthetic */ long val$otpTime;
                final /* synthetic */ byte[] val$plain;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ int val$type;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        } else {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
        }
    }

    public void verifyWithTokenOnLine(String str, String str2, String str3, String str4, String str5, String str6, Result.ResultListener resultListener) {
        Map<String, String> mapVerifyWithTokenBegin = this.imsSignAction.verifyWithTokenBegin(str, str2, str3, str4, str5, str6);
        if (mapVerifyWithTokenBegin == null) {
            resultListener.handleResult(this.imsSignAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/verifyTokenAndSign"), mapVerifyWithTokenBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener) { // from class: cn.com.infosec.mobile.android.managers.SignManager.12
                final /* synthetic */ SignManager this$0;
                final /* synthetic */ Result.ResultListener val$resultListener;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str7) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject) {
                }
            });
        }
    }

    public Result attachVerifyOnLine(String str) {
        try {
            Map<String, String> mapAttachVerifyBegin = this.imsSignAction.attachVerifyBegin(str);
            if (mapAttachVerifyBegin == null) {
                return this.imsSignAction.getLatestResult();
            }
            return this.imsSignAction.verifyFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/attachedVerify"), mapAttachVerifyBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result detachVerifyOnLine(String str, String str2) {
        try {
            Map<String, String> mapDetachVerifyBegin = this.imsSignAction.detachVerifyBegin(str, str2);
            if (mapDetachVerifyBegin == null) {
                return this.imsSignAction.getLatestResult();
            }
            return this.imsSignAction.verifyFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/detachedVerify"), mapDetachVerifyBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result rawVerifyOnLine(String str, String str2, String str3) {
        try {
            Map<String, String> mapRawVerifyBegin = this.imsSignAction.rawVerifyBegin(str, str2, str3);
            if (mapRawVerifyBegin == null) {
                return this.imsSignAction.getLatestResult();
            }
            return this.imsSignAction.verifyFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/rawVerify"), mapRawVerifyBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result verifyWithTokenOnLine(String str, String str2, String str3, String str4, String str5, String str6) {
        try {
            Map<String, String> mapVerifyWithTokenBegin = this.imsSignAction.verifyWithTokenBegin(str, str2, str3, str4, str5, str6);
            if (mapVerifyWithTokenBegin == null) {
                return this.imsSignAction.getLatestResult();
            }
            return this.imsSignAction.verifyFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/sign/verifyTokenAndSign"), mapVerifyWithTokenBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result sign(String str, String str2, byte[] bArr, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (i != 0 && i != 1 && i != 2) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (!this.imsCertAction.certExist(str)) {
            return new Result(Result.NO_CERT_EXIST);
        }
        Result resultVerifyPIN = new CertManager(this.mContext).verifyPIN(str, str2);
        return TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID()) ? doSign(str, str2, bArr, i) : resultVerifyPIN;
    }

    public Result signFrontAuth(String str, String str2, byte[] bArr, int i, long j, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0 || 0 == j || j < 0 || TextUtils.isEmpty(str3)) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (i != 0 && i != 1 && i != 2) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (!this.imsCertAction.certExist(str)) {
            return new Result(Result.NO_CERT_EXIST);
        }
        Result resultVerifyPIN = new CertManager(this.mContext).verifyPIN(str, str2);
        return TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID()) ? doSignFrontAuth(str, str2, bArr, i, j, str3) : resultVerifyPIN;
    }

    public Result signWithToken(String str, String str2, byte[] bArr, int i, long j, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0 || 0 == j || j < 0 || TextUtils.isEmpty(str3)) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (i != 0 && i != 1 && i != 2) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (!this.imsCertAction.certExist(str)) {
            return new Result(Result.NO_CERT_EXIST);
        }
        Result resultVerifyPIN = new CertManager(this.mContext).verifyPIN(str, str2);
        return TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID()) ? doSignWithToken(str, str2, bArr, i, j, str3) : resultVerifyPIN;
    }

    public Result signHash(String str, String str2, byte[] bArr, int i, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (i != 0 && i != 1 && i != 2) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (TextUtils.isEmpty(str3)) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (!str3.equalsIgnoreCase("sm3")) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (!this.imsCertAction.certExist(str)) {
            return new Result(Result.NO_CERT_EXIST);
        }
        Result resultVerifyPIN = new CertManager(this.mContext).verifyPIN(str, str2);
        return TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID()) ? doHashSign(str, str2, bArr, i, str3) : resultVerifyPIN;
    }

    private Result doHashSign(String str, String str2, byte[] bArr, int i, String str3) {
        try {
            IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
            if (iMSSignAction.isCollaborative()) {
                Jointer jointer = new Jointer();
                Map<String, String> mapCollaborateSignBegin = iMSSignAction.collaborateSignBegin(str, bArr, true, jointer);
                if (mapCollaborateSignBegin == null) {
                    return iMSSignAction.getLatestResult();
                }
                return iMSSignAction.collaborateSignFinal(str, str2, bArr, i, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignBegin), jointer);
            }
            String strSignHash = iMSSignAction.signHash(str, str2, bArr, i, str3);
            if (TextUtils.isEmpty(strSignHash)) {
                String string = new IMSError().toString();
                IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
                XLog.d("HashSign签名失败:".concat(string));
                return new Result(Result.SIGN_FAILED, string);
            }
            return new Result(Result.OPERATION_SUCCEED, strSignHash);
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result doSign(String str, String str2, byte[] bArr, int i) {
        IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
        if (iMSSignAction.isCollaborative()) {
            Jointer jointer = new Jointer();
            Map<String, String> mapCollaborateSignBegin = iMSSignAction.collaborateSignBegin(str, bArr, false, jointer);
            if (mapCollaborateSignBegin == null) {
                return iMSSignAction.getLatestResult();
            }
            try {
                return iMSSignAction.collaborateSignFinal(str, str2, bArr, i, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignBegin), jointer);
            } catch (Exception e) {
                return new Result(Result.IO_EXCEPTION, e);
            }
        }
        String strSign = iMSSignAction.sign(str, str2, bArr, i);
        if (TextUtils.isEmpty(strSign)) {
            return new Result(Result.SIGN_FAILED, IMSError.errCode + ":" + IMSError.errMessage);
        }
        return new Result(Result.OPERATION_SUCCEED, strSign);
    }

    private Result doSignFrontAuth(String str, String str2, byte[] bArr, int i, long j, String str3) {
        try {
            try {
                IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
                if (iMSSignAction.isCollaborative()) {
                    Jointer jointer = new Jointer();
                    Map<String, String> mapCollaborateSignFrontAuthBegin = iMSSignAction.collaborateSignFrontAuthBegin(str, str2, bArr, j, str3, false, jointer);
                    if (mapCollaborateSignFrontAuthBegin == null) {
                        return iMSSignAction.getLatestResult();
                    }
                    return iMSSignAction.collaborateSignFrontAuthFinal(str, str2, bArr, i, j, str3, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNewFrontAuthPwd"), mapCollaborateSignFrontAuthBegin), jointer);
                }
                String strSign = iMSSignAction.sign(str, str2, bArr, i);
                if (TextUtils.isEmpty(strSign)) {
                    String string = new IMSError().toString();
                    IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
                    XLog.d("签名失败: signData = null");
                    return new Result(Result.SIGN_FAILED, string);
                }
                return new Result(Result.OPERATION_SUCCEED, strSign);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return new Result(Result.IO_EXCEPTION, e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private Result doSignWithToken(String str, String str2, byte[] bArr, int i, long j, String str3) {
        try {
            try {
                IMSSignAction iMSSignAction = new IMSSignAction(this.mContext);
                if (iMSSignAction.isCollaborative()) {
                    Jointer jointer = new Jointer();
                    Map<String, String> mapCollaborateSignWithTokenBegin = iMSSignAction.collaborateSignWithTokenBegin(str, str2, bArr, j, str3, false, jointer);
                    if (mapCollaborateSignWithTokenBegin == null) {
                        return iMSSignAction.getLatestResult();
                    }
                    return iMSSignAction.collaborateSignWithTokenFinal(str, str2, bArr, i, j, str3, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateSignWithTokenBegin), jointer);
                }
                String strSign = iMSSignAction.sign(str, str2, bArr, i);
                if (TextUtils.isEmpty(strSign)) {
                    String string = new IMSError().toString();
                    IMSSdk.mLogger.log(Level.SEVERE, "签名失败:".concat(string));
                    XLog.d("签名失败:".concat(string));
                    return new Result(Result.SIGN_FAILED, string);
                }
                return new Result(Result.OPERATION_SUCCEED, strSign);
            } catch (Exception e) {
                e = e;
                e.printStackTrace();
                return new Result(Result.IO_EXCEPTION, e);
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
