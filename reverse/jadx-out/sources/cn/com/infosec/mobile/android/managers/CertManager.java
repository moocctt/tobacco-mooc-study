package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.IMSCertAction;
import cn.com.infosec.mobile.android.IMSError;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.KeyStoreUtil;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Arrays;
import java.util.Map;
import java.util.logging.Level;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertManager {
    private String[] algs = {"des3", "rc4", "sms4-cbc"};
    private IMSCertAction imsCertAction;
    private boolean isUpdate;
    private KeyStoreUtil keyStoreUtil;

    public CertManager(Context context) {
        this.imsCertAction = new IMSCertAction(context);
        this.keyStoreUtil = KeyStoreUtil.getInstance(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collaborateCert(String str, String str2, JSONObject jSONObject, Result.ResultListener resultListener) {
        Map<String, String> mapCollaborateCertBegin = this.imsCertAction.collaborateCertBegin(str, str2, jSONObject);
        if (mapCollaborateCertBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCert" : "/cert/requestCert"), mapCollaborateCertBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.CertManager.10
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str3) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject2) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject2) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collaborateCertByServer(String str, String str2, JSONObject jSONObject, Result.ResultListener resultListener) {
        Map<String, String> mapCollaborateCertByServerBegin = this.imsCertAction.collaborateCertByServerBegin(str, str2, jSONObject);
        if (mapCollaborateCertByServerBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/cert/associateRequestCert"), mapCollaborateCertByServerBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.CertManager.9
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str3) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject2) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject2) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void collaborateP10(String str, String str2, String str3, JSONObject jSONObject, Result.ResultListener resultListener) {
        Map<String, String> mapCollaborateP10Begin = this.imsCertAction.collaborateP10Begin(str, str2, str3, jSONObject);
        if (mapCollaborateP10Begin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateP10Begin, new NetworkInterface.NetworkCallback<JSONObject>(this, str, str2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.8
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str4) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject2) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject2) {
                }
            });
        }
    }

    private void collaborateP10ByServer(String str, String str2, String str3, Result.ResultListener resultListener) {
        Map<String, String> mapCollaborateP10ByServerBegin = this.imsCertAction.collaborateP10ByServerBegin(str, str2, str3);
        if (mapCollaborateP10ByServerBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/initP10"), mapCollaborateP10ByServerBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, str, str2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.6
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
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
        }
    }

    private void collaborateP10ByServerOptimize(String str, String str2, String str3, Result.ResultListener resultListener) {
        Map<String, String> mapAssociateRequestCertOptimizeBegin = this.imsCertAction.associateRequestCertOptimizeBegin(str, str2, str3);
        if (mapAssociateRequestCertOptimizeBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/cert/associateRequestCertOptimize"), mapAssociateRequestCertOptimizeBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.CertManager.7
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void decryptByCertCollaborative(String str, String str2, String str3, Result.ResultListener resultListener) {
        Map<String, String> mapDecryptByCertCollaborativeBegin = this.imsCertAction.decryptByCertCollaborativeBegin(str, str3);
        if (mapDecryptByCertCollaborativeBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getDecryptData"), mapDecryptByCertCollaborativeBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2, str3) { // from class: cn.com.infosec.mobile.android.managers.CertManager.15
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$encryptData;
                final /* synthetic */ Result.ResultListener val$resultListener;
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
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doGetCert(String str, String str2, String str3, Result.ResultListener resultListener) {
        if (!this.imsCertAction.isCollaborative()) {
            Map<String, String> mapCertBegin = this.imsCertAction.certBegin(str, str2);
            if (mapCertBegin == null) {
                resultListener.handleResult(this.imsCertAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCert" : "/cert/requestCert"), mapCertBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.CertManager.5
                    final /* synthetic */ CertManager this$0;
                    final /* synthetic */ String val$PIN;
                    final /* synthetic */ Result.ResultListener val$resultListener;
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
        int iGenP10Model = this.imsCertAction.genP10Model();
        if (iGenP10Model == 0) {
            Map<String, String> mapServerPubKeyBegin = this.imsCertAction.serverPubKeyBegin(str, str3);
            if (mapServerPubKeyBegin == null) {
                resultListener.handleResult(this.imsCertAction.getLatestResult());
                return;
            } else {
                IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/genenrateKey"), mapServerPubKeyBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, str, str2, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.4
                    final /* synthetic */ CertManager this$0;
                    final /* synthetic */ String val$PIN;
                    final /* synthetic */ String val$authParam;
                    final /* synthetic */ Result.ResultListener val$resultListener;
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
        if (iGenP10Model == 1) {
            collaborateP10ByServer(str, str2, str3, resultListener);
        } else if (iGenP10Model != 2) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else {
            collaborateP10ByServerOptimize(str, str2, str3, resultListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Result openEnvelopWithCollaborative(String str, String str2, String str3) {
        try {
            Map<String, String> mapOpenCollaorativeEnvelopBegin = this.imsCertAction.openCollaorativeEnvelopBegin(str, str3);
            if (mapOpenCollaorativeEnvelopBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.openCollaorativeEnvelopFinal(str, str2, str3, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getDecryptData"), mapOpenCollaorativeEnvelopBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public void changePIN(String str, String str2, String str3, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!isCertExist(str)) {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
            return;
        }
        if (str2.length() >= 256) {
            XLog.d("修改PIN失败,旧PIN过长" + Arrays.toString(new String[]{str2}));
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (str3.length() < 256) {
            verifyPIN(str, str2, new Result.ResultListener(this, str, str2, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.12
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$newPIN;
                final /* synthetic */ String val$oldPIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
            return;
        }
        XLog.d("修改PIN失败,新PIN过长" + Arrays.toString(new String[]{str3}));
        resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
    }

    public boolean clearCertData(String str) {
        return this.imsCertAction.clearCertData(str);
    }

    public void decryptByCert(String str, String str2, boolean z, String str3, Result.ResultListener resultListener) {
        verifyPIN(str, str2, new Result.ResultListener(this, z, str, str2, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.13
            final /* synthetic */ CertManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ String val$encryptData;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ boolean val$useSignCert;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public boolean deleteCert(String str) {
        return this.imsCertAction.deleteCert(str);
    }

    public byte[] encryptByCert(String str, byte[] bArr) {
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length <= 0) {
            return null;
        }
        return this.imsCertAction.encryptByCert(str, bArr);
    }

    public String getCert(String str) {
        return this.imsCertAction.getCertString(str);
    }

    public String getCertField(String str, int i) {
        return this.imsCertAction.getCertField(str, i);
    }

    public void getCertForEnvelop(String str, Result.ResultListener resultListener) {
        Map<String, String> mapCertForEnvelopBegin = this.imsCertAction.certForEnvelopBegin(str);
        if (mapCertForEnvelopBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/envelope/getEncCert"), mapCertForEnvelopBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.17
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ Result.ResultListener val$resultListener;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str2) {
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

    public String getCertPubKey(String str) {
        return this.imsCertAction.getCertPubKey(str);
    }

    public String getEncCert(String str) {
        return this.imsCertAction.getEncCert(str);
    }

    public void getStatusOnLine(String str, Result.ResultListener resultListener) {
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                resultListener.handleResult(resultInitCheck);
                return;
            }
        }
        Map<String, String> mapStatusOnLineBegin = this.imsCertAction.statusOnLineBegin(str);
        if (mapStatusOnLineBegin == null) {
            resultListener.handleResult(this.imsCertAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getUserState"), mapStatusOnLineBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str) { // from class: cn.com.infosec.mobile.android.managers.CertManager.11
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str2) {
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

    public boolean isCertExist(String str) {
        return this.imsCertAction.certExist(str);
    }

    public String makeEnvelop(String str, String str2, boolean z, byte[] bArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            return null;
        }
        if (IMSSdk.enablePhoneCopy || this.keyStoreUtil.initCheck(str).getResultID().equals(Result.OPERATION_SUCCEED)) {
            return this.imsCertAction.makeEnvelop(str, str2, z, bArr);
        }
        return null;
    }

    public void makeSignedEnvelop(String str, String str2, String str3, byte[] bArr, String str4, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || bArr == null || bArr.length <= 0 || TextUtils.isEmpty(str4)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (str2.length() < 256) {
            new CertManager(IMSSdk.mContext).verifyPIN(str, str2, new Result.ResultListener(this, resultListener, str, str2, str3, bArr, str4) { // from class: cn.com.infosec.mobile.android.managers.CertManager.18
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$encCert;
                final /* synthetic */ byte[] val$plain;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$symmetricAlgorithm;
                final /* synthetic */ String val$userName;

                /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.CertManager$18$1, reason: invalid class name */
                class AnonymousClass1 extends Handler {
                    final /* synthetic */ AnonymousClass18 this$1;

                    /* JADX WARN: Invalid debug info offset */
                    AnonymousClass1(AnonymousClass18 anonymousClass18) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // android.os.Handler
                    public void handleMessage(Message message) {
                    }
                }

                /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.CertManager$18$2, reason: invalid class name */
                class AnonymousClass2 implements Handler.Callback {
                    final /* synthetic */ AnonymousClass18 this$1;
                    final /* synthetic */ Handler val$mainHandler;

                    /* JADX WARN: Invalid debug info offset */
                    AnonymousClass2(AnonymousClass18 anonymousClass18, Handler handler) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // android.os.Handler.Callback
                    public boolean handleMessage(Message message) {
                        return false;
                    }
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
            return;
        }
        XLog.d("制作带签名的数字信封,PIN过长" + Arrays.toString(new String[]{str2}));
        resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
    }

    public void makeSignedEnvelopForNetSign(String str, String str2, String str3, byte[] bArr, String str4, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || bArr == null || bArr.length <= 0 || TextUtils.isEmpty(str4)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (str2.length() >= 256) {
            XLog.d("制作带签名的数字信封,PIN过长" + Arrays.toString(new String[]{str2}));
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!Arrays.asList(this.algs).contains(str4)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                resultListener.handleResult(resultInitCheck);
                return;
            }
        }
        new SignManager(IMSSdk.mContext).sign(str, str2, bArr, 1, new Result.ResultListener(this, str3, str4, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.16
            final /* synthetic */ CertManager this$0;
            final /* synthetic */ String val$encCert;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ String val$symmetricAlgorithm;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void openEnvelop(String str, String str2, boolean z, String str3, Result.ResultListener resultListener) {
        verifyPIN(str, str2, new Result.ResultListener(this, z, resultListener, str, str2, str3) { // from class: cn.com.infosec.mobile.android.managers.CertManager.14
            final /* synthetic */ CertManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ String val$envelopData;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ boolean val$useSignCert;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public byte[] openEnvelopWithKey(String str, String str2, String str3, String str4) {
        return this.imsCertAction.openEnvelopWithPriKey(str, str2, str3, str4);
    }

    public void requestCert(String str, String str2, Result.ResultListener resultListener) {
        this.isUpdate = false;
        TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
        if (IMSSdk.getSignAndTokenMode() == 0 || tokenManager.isSeedExist(str)) {
            doGetCert(str, str2, null, resultListener);
        } else {
            tokenManager.requestSeed(str, str2, new Result.ResultListener(this, str, str2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.1
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        }
    }

    public Result requestCertSync(String str, String str2) {
        this.isUpdate = false;
        TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
        if (IMSSdk.getSignAndTokenMode() == 0 || tokenManager.isSeedExist(str)) {
            return doGetCert(str, str2, null);
        }
        Result resultRequestSeed = tokenManager.requestSeed(str, str2);
        if (TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestSeed.getResultID())) {
            return doGetCert(str, str2, null);
        }
        XLog.d("下证失败");
        return resultRequestSeed;
    }

    public void requestCertWithAuth(String str, String str2, String str3, Result.ResultListener resultListener) {
        this.isUpdate = false;
        TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
        if (IMSSdk.getSignAndTokenMode() == 0 || tokenManager.isSeedExist(str)) {
            doGetCert(str, str2, str3, resultListener);
        } else {
            tokenManager.requestSeed(str, str2, new Result.ResultListener(this, str, str2, str3, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.2
                final /* synthetic */ CertManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ String val$authParam;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        }
    }

    public void updateCert(String str, String str2, Result.ResultListener resultListener) {
        this.isUpdate = true;
        verifyPIN(str, str2, new Result.ResultListener(this, str, str2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.CertManager.3
            final /* synthetic */ CertManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void verifyPIN(String str, String str2, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!isCertExist(str)) {
            resultListener.handleResult(new Result(Result.NO_CERT_EXIST));
            return;
        }
        if (str2.length() >= 256) {
            XLog.d("尝试验证PIN失败,PIN过长" + Arrays.toString(new String[]{str2}));
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                resultListener.handleResult(resultInitCheck);
                return;
            }
        }
        int iVerifyPIN = this.imsCertAction.verifyPIN(str, str2);
        if (10000 == iVerifyPIN) {
            resultListener.handleResult(new Result(Result.OPERATION_SUCCEED));
            return;
        }
        if (iVerifyPIN > 0) {
            IMSSdk.mLogger.log(Level.SEVERE, "尝试验证PIN,但验证失败", (Object[]) new String[]{str, String.valueOf(iVerifyPIN)});
            XLog.d("尝试验证PIN,但验证失败" + Arrays.toString(new String[]{str, String.valueOf(iVerifyPIN)}));
            resultListener.handleResult(new Result(Result.INCORRECT_CERTPIN, String.valueOf(iVerifyPIN)));
            return;
        }
        if (iVerifyPIN != 0) {
            IMSSdk.mLogger.log(Level.SEVERE, "验证PIN码时发生错误", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            XLog.d("验证PIN码时发生错误" + Arrays.toString(new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail}));
            resultListener.handleResult(new Result(Result.VERIFY_PIN_FAILED));
            return;
        }
        if (new UserManager(IMSSdk.mContext).isLocked(str)) {
            IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定", str);
            XLog.d("PIN尝试次数达到上限,该用户已经被锁定" + str);
            resultListener.handleResult(new Result(Result.USER_LOCKED));
            return;
        }
        Result resultLockUser = new UserManager(IMSSdk.mContext).lockUser(str);
        if (TextUtils.equals(Result.OPERATION_SUCCEED, resultLockUser.getResultID())) {
            IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定", str);
            XLog.d("PIN尝试次数达到上限,该用户已经被锁定" + str);
            resultListener.handleResult(new Result(Result.USER_LOCKED));
            return;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,但用户锁定失败", str);
        XLog.d("PIN尝试次数达到上限,但用户锁定失败" + str);
        resultListener.handleResult(resultLockUser);
    }

    public Result decryptByCert(String str, String str2, boolean z, String str3) {
        Result resultVerifyPIN = verifyPIN(str, str2);
        if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
            return resultVerifyPIN;
        }
        if (z) {
            if (this.imsCertAction.isCollaborative()) {
                return decryptByCertCollaborative(str, str2, str3);
            }
            resultVerifyPIN.setResultDesc(Base64.encodeToString(this.imsCertAction.decryptByCert(str, str2, Base64.decode(str3, 2), true), 2));
            return resultVerifyPIN;
        }
        if (!this.imsCertAction.isPairedCert()) {
            return new Result(Result.NOT_PAIRED_CERT);
        }
        resultVerifyPIN.setResultDesc(Base64.encodeToString(this.imsCertAction.decryptByCert(str, str2, Base64.decode(str3, 2), false), 2));
        return resultVerifyPIN;
    }

    public Result openEnvelop(String str, String str2, boolean z, String str3) {
        Result resultVerifyPIN = verifyPIN(str, str2);
        if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
            return resultVerifyPIN;
        }
        if (z) {
            if (this.imsCertAction.isCollaborative()) {
                return openEnvelopWithCollaborative(str, str2, str3);
            }
            resultVerifyPIN.setResultDesc(Base64.encodeToString(this.imsCertAction.openEnvelop(str, str2, true, str3), 2));
            return resultVerifyPIN;
        }
        if (!this.imsCertAction.isPairedCert()) {
            return new Result(Result.NOT_PAIRED_CERT);
        }
        resultVerifyPIN.setResultDesc(Base64.encodeToString(this.imsCertAction.openEnvelop(str, str2, false, str3), 2));
        return resultVerifyPIN;
    }

    public Result updateCert(String str, String str2) {
        this.isUpdate = true;
        Result resultVerifyPIN = verifyPIN(str, str2);
        if (TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
            return doGetCert(str, str2, null);
        }
        XLog.d("更新证书失败");
        return resultVerifyPIN;
    }

    private Result collaborateCertByServer(String str, String str2, JSONObject jSONObject) {
        try {
            Map<String, String> mapCollaborateCertByServerBegin = this.imsCertAction.collaborateCertByServerBegin(str, str2, jSONObject);
            if (mapCollaborateCertByServerBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.collaborateCertFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/cert/associateRequestCert"), mapCollaborateCertByServerBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result collaborateP10(String str, String str2, String str3, JSONObject jSONObject) {
        try {
            Map<String, String> mapCollaborateP10Begin = this.imsCertAction.collaborateP10Begin(str, str2, str3, jSONObject);
            if (mapCollaborateP10Begin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return collaborateCert(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getSignedValNew"), mapCollaborateP10Begin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result collaborateP10ByServer(String str, String str2, String str3) {
        try {
            Map<String, String> mapCollaborateP10ByServerBegin = this.imsCertAction.collaborateP10ByServerBegin(str, str2, str3);
            if (mapCollaborateP10ByServerBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return collaborateCertByServer(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/initP10"), mapCollaborateP10ByServerBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result collaborateP10ByServerOptimize(String str, String str2, String str3) {
        try {
            Map<String, String> mapAssociateRequestCertOptimizeBegin = this.imsCertAction.associateRequestCertOptimizeBegin(str, str2, str3);
            if (mapAssociateRequestCertOptimizeBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.collaborateCertFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/cert/associateRequestCertOptimize"), mapAssociateRequestCertOptimizeBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    private Result decryptByCertCollaborative(String str, String str2, String str3) {
        try {
            Map<String, String> mapDecryptByCertCollaborativeBegin = this.imsCertAction.decryptByCertCollaborativeBegin(str, str3);
            if (mapDecryptByCertCollaborativeBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.decryptByCertCollaborativeFinal(str, str2, str3, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getDecryptData"), mapDecryptByCertCollaborativeBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result getCertForEnvelop(String str) {
        try {
            Map<String, String> mapCertForEnvelopBegin = this.imsCertAction.certForEnvelopBegin(str);
            if (mapCertForEnvelopBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.certForEnvelopFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/envelope/getEncCert"), mapCertForEnvelopBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public String makeEnvelop(String str, String str2, byte[] bArr) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || bArr == null || bArr.length <= 0) {
            return null;
        }
        return this.imsCertAction.makeEnvelopWithCert(str, str2, bArr);
    }

    private Result collaborateCert(String str, String str2, JSONObject jSONObject) {
        try {
            Map<String, String> mapCollaborateCertBegin = this.imsCertAction.collaborateCertBegin(str, str2, jSONObject);
            if (mapCollaborateCertBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.collaborateCertFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCert" : "/cert/requestCert"), mapCollaborateCertBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result makeSignedEnvelop(String str, String str2, String str3, byte[] bArr, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && bArr != null && bArr.length > 0 && !TextUtils.isEmpty(str4)) {
            if (str2.length() >= 256) {
                XLog.d("制作带签名的数字信封,PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            Result resultVerifyPIN = verifyPIN(str, str2);
            if (TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
                resultVerifyPIN.setResultDesc(this.imsCertAction.makeSignedEnvelop(str, str2, str3, bArr, "sm3", str4));
            }
            return resultVerifyPIN;
        }
        return new Result(Result.INVALID_PARAMETERS);
    }

    public Result getStatusOnLine(String str) {
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                return resultInitCheck;
            }
        }
        try {
            Map<String, String> mapStatusOnLineBegin = this.imsCertAction.statusOnLineBegin(str);
            if (mapStatusOnLineBegin == null) {
                return this.imsCertAction.getLatestResult();
            }
            return this.imsCertAction.statusOnLineFinal(str, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getUserState"), mapStatusOnLineBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result requestCert(String str, String str2) {
        this.isUpdate = false;
        TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
        if (IMSSdk.getSignAndTokenMode() != 0 && !tokenManager.isSeedExist(str)) {
            Result resultRequestSeed = tokenManager.requestSeed(str, str2);
            if (TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestSeed.getResultID())) {
                return doGetCert(str, str2, null);
            }
            XLog.d("下证失败");
            return resultRequestSeed;
        }
        return doGetCert(str, str2, null);
    }

    public Result requestCertWithAuth(String str, String str2, String str3) {
        this.isUpdate = false;
        TokenManager tokenManager = new TokenManager(IMSSdk.mContext);
        if (IMSSdk.getSignAndTokenMode() != 0 && !tokenManager.isSeedExist(str)) {
            Result resultRequestSeed = tokenManager.requestSeed(str, str2);
            if (TextUtils.equals(Result.OPERATION_SUCCEED, resultRequestSeed.getResultID())) {
                return doGetCert(str, str2, str3);
            }
            XLog.d("下证失败");
            return resultRequestSeed;
        }
        return doGetCert(str, str2, str3);
    }

    public Result changePIN(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (!isCertExist(str)) {
                return new Result(Result.NO_CERT_EXIST);
            }
            if (str2.length() >= 256) {
                XLog.d("修改PIN失败,旧PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            if (str3.length() >= 256) {
                XLog.d("修改PIN失败,新PIN过长" + Arrays.toString(new String[]{str3}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            Result resultVerifyPIN = verifyPIN(str, str2);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID()) || this.imsCertAction.changePIN(str, str2, str3)) {
                return resultVerifyPIN;
            }
            IMSSdk.mLogger.log(Level.SEVERE, "修改PIN失败:", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            XLog.d("修改PIN失败:" + Arrays.toString(new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail}));
            return new Result(Result.CHANGE_PIN_FAILED);
        }
        return new Result(Result.INVALID_PARAMETERS);
    }

    public Result makeSignedEnvelopForNetSign(String str, String str2, String str3, byte[] bArr, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && bArr != null && bArr.length > 0 && !TextUtils.isEmpty(str4)) {
            if (str2.length() >= 256) {
                XLog.d("制作带签名的数字信封,PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            if (!Arrays.asList(this.algs).contains(str4)) {
                return new Result(Result.INVALID_PARAMETERS);
            }
            if (!IMSSdk.enablePhoneCopy) {
                Result resultInitCheck = this.keyStoreUtil.initCheck(str);
                if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                    return resultInitCheck;
                }
            }
            Result resultSign = new SignManager(IMSSdk.mContext).sign(str, str2, bArr, 1);
            if (TextUtils.equals(Result.OPERATION_SUCCEED, resultSign.getResultID())) {
                resultSign.setResultDesc(makeEnvelop(str3, str4, Base64.decode(resultSign.getResultDesc(), 2)));
            }
            return resultSign;
        }
        return new Result(Result.INVALID_PARAMETERS);
    }

    public Result verifyPIN(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (!isCertExist(str)) {
                return new Result(Result.NO_CERT_EXIST);
            }
            if (str2.length() >= 256) {
                XLog.d("尝试验证PIN失败,PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            if (!IMSSdk.enablePhoneCopy) {
                Result resultInitCheck = this.keyStoreUtil.initCheck(str);
                if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                    return resultInitCheck;
                }
            }
            int iVerifyPIN = this.imsCertAction.verifyPIN(str, str2);
            if (10000 == iVerifyPIN) {
                return new Result(Result.OPERATION_SUCCEED);
            }
            if (iVerifyPIN > 0) {
                IMSSdk.mLogger.log(Level.SEVERE, "尝试验证PIN,但验证失败", (Object[]) new String[]{str, String.valueOf(iVerifyPIN)});
                XLog.d("尝试验证PIN,但验证失败" + Arrays.toString(new String[]{str, String.valueOf(iVerifyPIN)}));
                return new Result(Result.INCORRECT_CERTPIN, String.valueOf(iVerifyPIN));
            }
            if (iVerifyPIN == 0) {
                UserManager userManager = new UserManager(IMSSdk.mContext);
                if (userManager.isLocked(str)) {
                    IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定", str);
                    XLog.d("PIN尝试次数达到上限,该用户已经被锁定" + str);
                    return new Result(Result.USER_LOCKED);
                }
                Result resultLockUser = userManager.lockUser(str);
                if (TextUtils.equals(Result.OPERATION_SUCCEED, resultLockUser.getResultID())) {
                    IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定", str);
                    XLog.d("PIN尝试次数达到上限,该用户已经被锁定" + str);
                    return new Result(Result.USER_LOCKED);
                }
                IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,但用户锁定失败", str);
                XLog.d("PIN尝试次数达到上限,但用户锁定失败" + str);
                return resultLockUser;
            }
            IMSSdk.mLogger.log(Level.SEVERE, "验证PIN码时发生错误", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            XLog.d("验证PIN码时发生错误" + Arrays.toString(new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail}));
            return new Result(Result.VERIFY_PIN_FAILED);
        }
        return new Result(Result.INVALID_PARAMETERS);
    }

    private Result doGetCert(String str, String str2, String str3) {
        synchronized (IMSSdk.class) {
            try {
                try {
                    if (this.imsCertAction.isCollaborative()) {
                        int iGenP10Model = this.imsCertAction.genP10Model();
                        if (iGenP10Model == 0) {
                            Map<String, String> mapServerPubKeyBegin = this.imsCertAction.serverPubKeyBegin(str, str3);
                            if (mapServerPubKeyBegin == null) {
                                return this.imsCertAction.getLatestResult();
                            }
                            return collaborateP10(str, str2, str3, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/genenrateKey"), mapServerPubKeyBegin));
                        }
                        if (iGenP10Model == 1) {
                            return collaborateP10ByServer(str, str2, str3);
                        }
                        if (iGenP10Model != 2) {
                            return new Result(Result.INVALID_PARAMETERS);
                        }
                        return collaborateP10ByServerOptimize(str, str2, str3);
                    }
                    Map<String, String> mapCertBegin = this.imsCertAction.certBegin(str, str2);
                    if (mapCertBegin == null) {
                        return this.imsCertAction.getLatestResult();
                    }
                    return this.imsCertAction.certFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat(this.isUpdate ? "/cert/updateCert" : "/cert/requestCert"), mapCertBegin));
                } catch (Exception e) {
                    e.printStackTrace();
                    return new Result(Result.IO_EXCEPTION, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
