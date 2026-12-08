package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import android.text.TextUtils;
import cn.com.infosec.mobile.android.IMSError;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.IMSTokenAction;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.KeyStoreUtil;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TokenManager {
    private IMSTokenAction imsTokenAction;
    private KeyStoreUtil keyStoreUtil;

    public TokenManager(Context context) {
        this.imsTokenAction = new IMSTokenAction(context);
        this.keyStoreUtil = KeyStoreUtil.getInstance(context);
    }

    public void changePIN(String str, String str2, String str3, Result.ResultListener resultListener) {
        verifyPIN(str, str2, new Result.ResultListener(this, str3, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.6
            final /* synthetic */ TokenManager this$0;
            final /* synthetic */ String val$newPIN;
            final /* synthetic */ String val$oldPIN;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public boolean clearTokenData(String str) {
        return this.imsTokenAction.clearTokenData(str);
    }

    public void getOTP(String str, String str2, String str3, long j, String str4, int i, int i2, Result.ResultListener resultListener) {
        verifyPIN(str, str2, new Result.ResultListener(this, str, str2, str3, j, str4, i, i2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.5
            final /* synthetic */ TokenManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ String val$algorithm;
            final /* synthetic */ String val$challenge;
            final /* synthetic */ int val$digit;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ int val$step;
            final /* synthetic */ long val$time;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void getOTPWithSeed(String str, String str2, String str3, String str4, long j, String str5, int i, int i2, Result.ResultListener resultListener) {
        verifyPINWithID(str, str2, str3, new Result.ResultListener(this, str, str2, str3, str4, j, str5, i, i2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.4
            final /* synthetic */ TokenManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ String val$algorithm;
            final /* synthetic */ String val$challenge;
            final /* synthetic */ int val$digit;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ String val$seedID;
            final /* synthetic */ int val$step;
            final /* synthetic */ long val$time;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public Set<String> getSeedIDs(String str) {
        return this.imsTokenAction.getSeedIDs(str);
    }

    public void getStatusOnLine(String str, Result.ResultListener resultListener) {
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                resultListener.handleResult(resultInitCheck);
                return;
            }
        }
        Map<String, String> mapStatusOnLineBegin = this.imsTokenAction.statusOnLineBegin(str);
        if (mapStatusOnLineBegin == null) {
            resultListener.handleResult(this.imsTokenAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getUserState"), mapStatusOnLineBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.3
                final /* synthetic */ TokenManager this$0;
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

    public boolean isSeedExist(String str) {
        return this.imsTokenAction.checkSeedExist(str);
    }

    public boolean isSeedExistWithID(String str, String str2) {
        return this.imsTokenAction.checkSeedExistWithID(str, str2);
    }

    public void requestSeed(String str, String str2, Result.ResultListener resultListener) {
        Map<String, String> mapSeedBegin = this.imsTokenAction.seedBegin(str, str2);
        if (mapSeedBegin == null) {
            resultListener.handleResult(this.imsTokenAction.getLatestResult());
        } else {
            IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/otp/getOptKey"), mapSeedBegin, new NetworkInterface.NetworkCallback<JSONObject>(this, resultListener, str, str2) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.1
                final /* synthetic */ TokenManager this$0;
                final /* synthetic */ String val$PIN;
                final /* synthetic */ Result.ResultListener val$resultListener;
                final /* synthetic */ String val$userName;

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

    public void updateSeed(String str, String str2, Result.ResultListener resultListener) {
        verifyPIN(str, str2, new Result.ResultListener(this, str, str2, resultListener) { // from class: cn.com.infosec.mobile.android.managers.TokenManager.2
            final /* synthetic */ TokenManager this$0;
            final /* synthetic */ String val$PIN;
            final /* synthetic */ Result.ResultListener val$resultListener;
            final /* synthetic */ String val$userName;

            /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.TokenManager$2$1, reason: invalid class name */
            class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
                final /* synthetic */ AnonymousClass2 this$1;

                /* JADX WARN: Invalid debug info offset */
                AnonymousClass1(AnonymousClass2 anonymousClass2) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public void onFailed(String str) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
                public /* bridge */ /* synthetic */ void onSucceed(JSONObject jSONObject) {
                }

                /* JADX WARN: Invalid debug info offset */
                /* JADX INFO: renamed from: onSucceed, reason: avoid collision after fix types in other method */
                public void onSucceed2(JSONObject jSONObject) {
                }
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void verifyPIN(String str, String str2, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || resultListener == null) {
            IMSSdk.mLogger.log(Level.SEVERE, "参数为空", (Object[]) new String[]{str, str2});
            XLog.d("参数为空" + Arrays.toString(new String[]{str, str2}));
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (str2.length() >= 256) {
            XLog.d("尝试验证PIN,但PIN过长" + Arrays.toString(new String[]{str2}));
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
        int iVerifyPIN = this.imsTokenAction.verifyPIN(str, str2);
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
            IMSSdk.mLogger.log(Level.SEVERE, "验证PIN码时发生错误:", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            XLog.d("验证PIN码时发生错误:" + Arrays.toString(new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail}));
            resultListener.handleResult(new Result(Result.VERIFY_PIN_FAILED));
            return;
        }
        if (!new UserManager(IMSSdk.mContext).isLocked(str)) {
            resultListener.handleResult(new UserManager(IMSSdk.mContext).lockUser(str));
            return;
        }
        IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定:", str);
        XLog.d("PIN尝试次数达到上限,该用户已经被锁定:" + str);
        resultListener.handleResult(new Result(Result.USER_LOCKED));
    }

    public void verifyPINWithID(String str, String str2, String str3, Result.ResultListener resultListener) {
        verifyPIN(str, str3, resultListener);
    }

    public Result changePIN(String str, String str2, String str3) {
        Result resultVerifyPIN = verifyPIN(str, str2);
        if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
            return resultVerifyPIN;
        }
        if (str3.length() < 256) {
            if (this.imsTokenAction.changePIN(str, str2, str3)) {
                return new Result(Result.OPERATION_SUCCEED);
            }
            IMSSdk.mLogger.log(Level.SEVERE, "修改PIN失败:", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            return new Result(Result.CHANGE_PIN_FAILED);
        }
        XLog.d("修改PIN失败，新PIN过长" + Arrays.toString(new String[]{str3}));
        return new Result(Result.CHANGE_PIN_FAILED);
    }

    public Result getOTP(String str, String str2, String str3, long j, String str4, int i, int i2) {
        Result resultVerifyPIN = verifyPIN(str, str2);
        if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultID())) {
            return resultVerifyPIN;
        }
        String otp = this.imsTokenAction.getOTP(str, str2, str3, j, str4, i, i2);
        return !TextUtils.isEmpty(otp) ? new Result(Result.OPERATION_SUCCEED, otp) : new Result(Result.GEN_OTP_FAILED);
    }

    public Result updateSeed(String str, String str2) {
        try {
            Result resultVerifyPIN = verifyPIN(str, str2);
            return TextUtils.equals(Result.OPERATION_SUCCEED, resultVerifyPIN.getResultDesc()) ? requestSeed(str, str2) : resultVerifyPIN;
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result requestSeed(String str, String str2) {
        synchronized (IMSSdk.class) {
            try {
                try {
                    Map<String, String> mapSeedBegin = this.imsTokenAction.seedBegin(str, str2);
                    if (mapSeedBegin == null) {
                        return this.imsTokenAction.getLatestResult();
                    }
                    return this.imsTokenAction.seedFinal(str, str2, IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/otp/getOptKey"), mapSeedBegin));
                } catch (Exception e) {
                    e.printStackTrace();
                    return new Result(Result.IO_EXCEPTION, e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Result getStatusOnLine(String str) {
        if (!IMSSdk.enablePhoneCopy) {
            Result resultInitCheck = this.keyStoreUtil.initCheck(str);
            if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                return resultInitCheck;
            }
        }
        try {
            Map<String, String> mapStatusOnLineBegin = this.imsTokenAction.statusOnLineBegin(str);
            if (mapStatusOnLineBegin == null) {
                return this.imsTokenAction.getLatestResult();
            }
            return this.imsTokenAction.statusOnLineFinal(IMSSdk.networkInterface.httpPost("/".concat(IMSSdk.APP_NAME).concat("/user/getUserState"), mapStatusOnLineBegin));
        } catch (Exception e) {
            e.printStackTrace();
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public Result verifyPIN(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str2.length() >= 256) {
                XLog.d("尝试验证PIN,但PIN过长" + Arrays.toString(new String[]{str2}));
                return new Result(Result.INVALID_PARAMETERS);
            }
            if (!IMSSdk.enablePhoneCopy) {
                Result resultInitCheck = this.keyStoreUtil.initCheck(str);
                if (!resultInitCheck.getResultID().equals(Result.OPERATION_SUCCEED)) {
                    return resultInitCheck;
                }
            }
            int iVerifyPIN = this.imsTokenAction.verifyPIN(str, str2);
            if (10000 == iVerifyPIN) {
                return new Result(Result.OPERATION_SUCCEED);
            }
            if (iVerifyPIN > 0) {
                IMSSdk.mLogger.log(Level.SEVERE, "尝试验证PIN,但验证失败", (Object[]) new String[]{str, String.valueOf(iVerifyPIN)});
                XLog.d("尝试验证PIN,但验证失败" + Arrays.toString(new String[]{str, String.valueOf(iVerifyPIN)}));
                return new Result(Result.INCORRECT_CERTPIN, String.valueOf(iVerifyPIN));
            }
            if (iVerifyPIN == 0) {
                if (new UserManager(IMSSdk.mContext).isLocked(str)) {
                    IMSSdk.mLogger.log(Level.SEVERE, "PIN尝试次数达到上限,该用户已经被锁定:", str);
                    XLog.d("PIN尝试次数达到上限,该用户已经被锁定:" + str);
                    return new Result(Result.USER_LOCKED);
                }
                return new UserManager(IMSSdk.mContext).lockUser(str);
            }
            IMSSdk.mLogger.log(Level.SEVERE, "验证PIN码时发生错误:", (Object[]) new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail});
            XLog.d("验证PIN码时发生错误:" + Arrays.toString(new String[]{str, String.valueOf(IMSError.errCode), IMSError.errMessage, IMSError.errDetail}));
            return new Result(Result.VERIFY_PIN_FAILED);
        }
        IMSSdk.mLogger.log(Level.SEVERE, "参数为空", (Object[]) new String[]{str, str2});
        XLog.d("参数为空" + Arrays.toString(new String[]{str, str2}));
        return new Result(Result.INVALID_PARAMETERS);
    }
}
