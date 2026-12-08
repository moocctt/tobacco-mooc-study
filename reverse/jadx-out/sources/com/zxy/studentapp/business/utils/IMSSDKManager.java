package com.zxy.studentapp.business.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.managers.CertAndTokenManager;
import cn.com.infosec.mobile.android.managers.CertManager;
import cn.com.infosec.mobile.android.managers.QRManager;
import cn.com.infosec.mobile.android.managers.SignManager;
import cn.com.infosec.mobile.android.managers.TokenManager;
import cn.com.infosec.mobile.android.managers.UserManager;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.tls.SSL_PROTOCOL;
import cn.com.infosec.mobile.tls.TLSAndroidUtils;
import com.zxy.studentapp.common.http.HttpUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Random;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.cordova.CallbackContext;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class IMSSDKManager {
    private static final String TAG = "IMSSDKManager";
    private static final String[] TRUST_CERTS = {"MIIB0jCCAXegAwIBAgIFFISq6WAwDAYIKoEcz1UBg3UFADA+MQswCQYDVQQGEwJD\nTjEQMA4GA1UECgwHVG9iYWNjbzEdMBsGA1UEAwwU54Of6I2J6KGM5Lia5qC5U00y\nQ0EwHhcNMTkwMjEyMDMwODM1WhcNNDkwMjEyMDMwODM1WjA+MQswCQYDVQQGEwJD\nTjEQMA4GA1UECgwHVG9iYWNjbzEdMBsGA1UEAwwU54Of6I2J6KGM5Lia5qC5U00y\nQ0EwWTATBgcqhkjOPQIBBggqgRzPVQGCLQNCAARQ0OJGt23GBrmJUirhuktCYwH2\nS+ekpz9/SSAEHyurCviLjIJEqHbKZHqyJnVWo9OAvpNRNON1N78puN5ZUaxbo2Aw\nXjAfBgNVHSMEGDAWgBQwn+MD36QFmYw9/g/A5qEdR6w7+jAPBgNVHRMBAf8EBTAD\nAQH/MAsGA1UdDwQEAwIBBjAdBgNVHQ4EFgQUMJ/jA9+kBZmMPf4PwOahHUesO/ow\nDAYIKoEcz1UBg3UFAANHADBEAiBsWcC0KeIBZCgUId2XUcG4xOaZkS6XQDVP8MhD\n3AoqIwIgJ1QjRzWe+R1qmCs7p+yQfE03OLWe6uI0NM//0Hu0lJI=\n", "MIICOjCCAeCgAwIBAgIFFISq6eIwCgYIKoEcz1UBg3UwPjELMAkGA1UEBhMCQ04x\nEDAOBgNVBAoMB1RvYmFjY28xHTAbBgNVBAMMFOeDn+iNieihjOS4muaguVNNMkNB\nMB4XDTI0MDgyMzA2MjMyMloXDTQ5MDIxMjAzMDgzNVowUzELMAkGA1UEBhMCQ04x\nEDAOBgNVBAoMB1RvYmFjY28xMjAwBgNVBAMMKeS4reWbveeDn+iNieaAu+WFrOWP\nuOiBjOW3pei/m+S/ruWtpumZokNBMFkwEwYHKoZIzj0CAQYIKoEcz1UBgi0DQgAE\n+NI6/XuafAdBxkS2p/rp7kmvnE1RGSIFV6tvAWfko1JTRxDVFytmfx+ufSVV4CNM\nt1OAMW+oPhn/w5IlgwA0yaOBtTCBsjAfBgNVHSMEGDAWgBQwn+MD36QFmYw9/g/A\n5qEdR6w7+jATBgNVHRMBAf8ECTAHAQH/AgID5zBOBgNVHR8ERzBFMEOgQaA/pD0w\nOzEMMAoGA1UEAwwDYXJsMQwwCgYDVQQLDANhcmwxEDAOBgNVBAoMB1RvYmFjY28x\nCzAJBgNVBAYTAkNOMAsGA1UdDwQEAwIBBjAdBgNVHQ4EFgQURy56TMeeFYO0FXIA\ncaV4ppR44BMwCgYIKoEcz1UBg3UDSAAwRQIgfJuPIWw2Wl5bICbq+V+SKiefdYlt\ni78vTQNmYguE6T4CIQC2mgJ+JfkutQM9FDuCtf2HPOgjlL1yr7T8Bsje+T8Jag==\n"};
    public static String mHttpsCert = "-----BEGIN CERTIFICATE-----\nMIIB0jCCAXegAwIBAgIFFISq6WAwDAYIKoEcz1UBg3UFADA+MQswCQYDVQQGEwJD\nTjEQMA4GA1UECgwHVG9iYWNjbzEdMBsGA1UEAwwU54Of6I2J6KGM5Lia5qC5U00y\nQ0EwHhcNMTkwMjEyMDMwODM1WhcNNDkwMjEyMDMwODM1WjA+MQswCQYDVQQGEwJD\nTjEQMA4GA1UECgwHVG9iYWNjbzEdMBsGA1UEAwwU54Of6I2J6KGM5Lia5qC5U00y\nQ0EwWTATBgcqhkjOPQIBBggqgRzPVQGCLQNCAARQ0OJGt23GBrmJUirhuktCYwH2\nS+ekpz9/SSAEHyurCviLjIJEqHbKZHqyJnVWo9OAvpNRNON1N78puN5ZUaxbo2Aw\nXjAfBgNVHSMEGDAWgBQwn+MD36QFmYw9/g/A5qEdR6w7+jAPBgNVHRMBAf8EBTAD\nAQH/MAsGA1UdDwQEAwIBBjAdBgNVHQ4EFgQUMJ/jA9+kBZmMPf4PwOahHUesO/ow\nDAYIKoEcz1UBg3UFAANHADBEAiBsWcC0KeIBZCgUId2XUcG4xOaZkS6XQDVP8MhD\n3AoqIwIgJ1QjRzWe+R1qmCs7p+yQfE03OLWe6uI0NM//0Hu0lJI=\n-----END CERTIFICATE-----\n-----BEGIN CERTIFICATE-----\nMIICOjCCAeCgAwIBAgIFFISq6eIwCgYIKoEcz1UBg3UwPjELMAkGA1UEBhMCQ04x\nEDAOBgNVBAoMB1RvYmFjY28xHTAbBgNVBAMMFOeDn+iNieihjOS4muaguVNNMkNB\nMB4XDTI0MDgyMzA2MjMyMloXDTQ5MDIxMjAzMDgzNVowUzELMAkGA1UEBhMCQ04x\nEDAOBgNVBAoMB1RvYmFjY28xMjAwBgNVBAMMKeS4reWbveeDn+iNieaAu+WFrOWP\nuOiBjOW3pei/m+S/ruWtpumZokNBMFkwEwYHKoZIzj0CAQYIKoEcz1UBgi0DQgAE\n+NI6/XuafAdBxkS2p/rp7kmvnE1RGSIFV6tvAWfko1JTRxDVFytmfx+ufSVV4CNM\nt1OAMW+oPhn/w5IlgwA0yaOBtTCBsjAfBgNVHSMEGDAWgBQwn+MD36QFmYw9/g/A\n5qEdR6w7+jATBgNVHRMBAf8ECTAHAQH/AgID5zBOBgNVHR8ERzBFMEOgQaA/pD0w\nOzEMMAoGA1UEAwwDYXJsMQwwCgYDVQQLDANhcmwxEDAOBgNVBAoMB1RvYmFjY28x\nCzAJBgNVBAYTAkNOMAsGA1UdDwQEAwIBBjAdBgNVHQ4EFgQURy56TMeeFYO0FXIA\ncaV4ppR44BMwCgYIKoEcz1UBg3UDSAAwRQIgfJuPIWw2Wl5bICbq+V+SKiefdYlt\ni78vTQNmYguE6T4CIQC2mgJ+JfkutQM9FDuCtf2HPOgjlL1yr7T8Bsje+T8Jag==\n-----END CERTIFICATE-----";
    private String APP_ID;
    private String APP_SECRET;
    private String UID;
    private int currentUserIndex;
    private boolean initialization;
    boolean isAlreadySign;
    private String mHost;
    private String mProtocol;
    private boolean mSeedExist;
    private String mUserName;
    private OkHttpClient okHttpClient;
    private String plainText;
    private List<String> signedUsers;
    private AlertDialog.Builder spUsers;
    private SSLSocketFactory sslSocketFactory;
    private UserManager userManager;

    interface IMSSDKCallback {
        void onFailCallback(Result result);

        void onInitializeCallback(Result result);
    }

    public static class InitializeCallback implements IMSSDKCallback {
        ObservableEmitter<Result> mEmitter;

        /* JADX WARN: Invalid debug info offset */
        public InitializeCallback(ObservableEmitter<Result> emitter) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.business.utils.IMSSDKManager.IMSSDKCallback
        public void onFailCallback(Result result) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.business.utils.IMSSDKManager.IMSSDKCallback
        public void onInitializeCallback(Result result) {
        }
    }

    class ResponseBody {
        public int code;
        public String msg;
        final /* synthetic */ IMSSDKManager this$0;

        /* JADX WARN: Invalid debug info offset */
        ResponseBody(final IMSSDKManager this$0) {
        }
    }

    private IMSSDKManager() {
        this.mProtocol = "https";
        this.mHost = "218.28.144.82:20080";
        this.APP_ID = "APP_JXXY";
        this.APP_SECRET = "BH2akAOmDrnx0A2pW0+Z6u2Ej8nih3GlT+tARewwevIUa1QoKd5VTuGD8V0u6CdSJq1dj42rAeALB2aotWVpot0=";
        this.mUserName = "test1";
        this.plainText = "";
        this.UID = "";
        this.isAlreadySign = false;
    }

    private static class Holder {
        private static IMSSDKManager sIMSSDKManager = new IMSSDKManager();

        private Holder() {
        }
    }

    public static IMSSDKManager getInstance() {
        return Holder.sIMSSDKManager;
    }

    public void IMSSDKstart(final Context activity, String userName, String pin) {
        this.mUserName = userName;
        LightCache.getInstance(activity).set("ims-username", userName);
        LightCache.getInstance(activity).set("ims-pin", userName);
        try {
            this.sslSocketFactory = initSSLSocketFactory();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (GeneralSecurityException e2) {
            e2.printStackTrace();
        }
        try {
            this.okHttpClient = getOkHttpClientBuilder(activity).build();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        access(activity).concatMap(new Function() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$ZsCEbc5gEyuIV0MRnVnAO9WvGb0
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f$0.lambda$IMSSDKstart$0$IMSSDKManager(activity, (Boolean) obj);
            }
        }).concatMap(new Function() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$mIL1lYcKmaBKv4BRYGT6NIbiYKI
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.f$0.lambda$IMSSDKstart$1$IMSSDKManager(activity, (String) obj);
            }
        }).subscribe(new Consumer() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$bAhkGQ_C9FR672imP4sWyk9mnwo
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                IMSSDKManager.lambda$IMSSDKstart$2((String) obj);
            }
        }, new Consumer() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$Tjuc229Ogfq8mTDBq5HxzOGyn-o
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                IMSSDKManager.lambda$IMSSDKstart$3((Throwable) obj);
            }
        });
    }

    public /* synthetic */ ObservableSource lambda$IMSSDKstart$0$IMSSDKManager(final Context activity, Boolean resultID) throws Exception {
        String str = this.mUserName;
        return goRequestCertAndSeed(activity, str, str, resultID);
    }

    public /* synthetic */ ObservableSource lambda$IMSSDKstart$1$IMSSDKManager(final Context activity, String result) throws Exception {
        String str = this.mUserName;
        return goSign(activity, str, str);
    }

    static /* synthetic */ void lambda$IMSSDKstart$2(String result) throws Exception {
        Log.e("IMSSDKstart", "(IMSSDKManager.java:119) --->" + result);
        if (AndroidUtilsController.andUtilPlugin != null) {
            AndroidUtilsController.andUtilPlugin.sendMessageToJS(result);
        }
    }

    static /* synthetic */ void lambda$IMSSDKstart$3(Throwable throwable) throws Exception {
        Log.e("IMSSDKstart", "(IMSSDKManager.java:124) --->" + throwable.getMessage());
        if (AndroidUtilsController.andUtilPlugin != null) {
            AndroidUtilsController.andUtilPlugin.sendErrorMessageToJS(throwable.getMessage());
        }
    }

    public void getStatusOnLine(Context activity, String userName) {
        if (!this.initialization) {
            initSdk(activity, new Result.ResultListener(this, activity, userName) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.1
                final /* synthetic */ IMSSDKManager this$0;
                final /* synthetic */ Context val$activity;
                final /* synthetic */ String val$userName;

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            });
        } else {
            checkStatus(activity, userName);
        }
    }

    public void checkStatus(Context activity, String userName) {
        this.mUserName = userName;
        String string = "";
        Result statusOnLine = new CertAndTokenManager(activity).getStatusOnLine(userName);
        try {
            try {
                JSONObject jSONObject = new JSONObject(statusOnLine.getResultDesc());
                string = jSONObject.toString();
                String strOptString = jSONObject.optString("status");
                if (!TextUtils.isEmpty(strOptString) && strOptString.equals("1")) {
                    this.UID = jSONObject.optString("uid");
                    uploadUID(activity);
                }
                AndroidUtilsController.andUtilPlugin.sendMessageToJS(string);
            } catch (JSONException unused) {
                AndroidUtilsController.andUtilPlugin.sendMessageToJS(statusOnLine.toString());
            }
        } catch (Throwable th) {
            AndroidUtilsController.andUtilPlugin.sendMessageToJS(string);
            throw th;
        }
    }

    private Observable<String> goRequestCertAndSeed(final Context activity, final String mUserName, final String pin, Boolean resultID) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$S6RCViquyp4LBmJs9BI6RDF8JIU
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) throws Exception {
                IMSSDKManager.lambda$goRequestCertAndSeed$4(activity, mUserName, pin, observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    static /* synthetic */ void lambda$goRequestCertAndSeed$4(final Context activity, final String mUserName, final String pin, ObservableEmitter emmiter) throws Exception {
        emmiter.onNext(new CertAndTokenManager(activity).request(mUserName, pin).getResultID());
        emmiter.onComplete();
    }

    private void uploadUID(Context context) {
        new Thread(new Runnable(this, new CertManager(context), context) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.2
            final /* synthetic */ IMSSDKManager this$0;
            final /* synthetic */ CertManager val$certManager;
            final /* synthetic */ Context val$context;

            /* JADX INFO: renamed from: com.zxy.studentapp.business.utils.IMSSDKManager$2$1, reason: invalid class name */
            class AnonymousClass1 implements Result.ResultListener {
                final /* synthetic */ AnonymousClass2 this$1;

                /* JADX INFO: renamed from: com.zxy.studentapp.business.utils.IMSSDKManager$2$1$1, reason: invalid class name and collision with other inner class name */
                class C01221 implements HttpUtils.HttpCallback {
                    final /* synthetic */ AnonymousClass1 this$2;

                    /* JADX WARN: Invalid debug info offset */
                    C01221(final AnonymousClass1 this$2) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
                    public void failedCallback(String msg) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
                    public void sucCallback(Response response) throws IOException {
                    }
                }

                /* JADX WARN: Invalid debug info offset */
                AnonymousClass1(final AnonymousClass2 this$1) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }).start();
    }

    public /* synthetic */ void lambda$signUp$5$IMSSDKManager(final String signCode, final Context context, ObservableEmitter emitter) throws Exception {
        doSignUp(this.mUserName, signCode, context, emitter);
    }

    public Observable<String> signUp(final Context context, final String signCode) {
        return Observable.create(new ObservableOnSubscribe(this, signCode, context) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$hLFUnDkGaI7Z07fQinwGCFeUU_k
            public final /* synthetic */ IMSSDKManager f$0;
            public final /* synthetic */ String f$1;
            public final /* synthetic */ Context f$2;

            /* JADX WARN: Invalid debug info offset */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    public Observable<Boolean> access(final Context context) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$J5SvjffFiU4GoGlrAK3cXDXOMCI
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) throws Exception {
                this.f$0.lambda$access$6$IMSSDKManager(context, observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    private void doSignUp(String userName, String signCode, Context context, ObservableEmitter<String> emitter) {
        new UserManager(context).signUp(userName, signCode, new Result.ResultListener(this, emitter) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.3
            final /* synthetic */ IMSSDKManager this$0;
            final /* synthetic */ ObservableEmitter val$emitter;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void initSdk(Context context, Result.ResultListener listener) {
        IMSSdk.initialization(context.getApplicationContext(), this.mHost, TextUtils.equals(this.mProtocol, "https") ? mHttpsCert : null, this.APP_ID, this.APP_SECRET, listener);
    }

    /* JADX INFO: renamed from: doInit, reason: merged with bridge method [inline-methods] */
    public void lambda$access$6$IMSSDKManager(final Context activity, final ObservableEmitter<Boolean> callback) {
        if (!this.initialization) {
            IMSSdk.mContext = activity.getApplicationContext();
            IMSSdk.setNetworkTimeout(15000);
            Log.i(TAG, "设备标记: ".concat(IMSSdk.deviceIdentifier()));
            IMSSdk.initialization(activity.getApplicationContext(), this.mHost, TextUtils.equals(this.mProtocol, "https") ? mHttpsCert : null, this.APP_ID, this.APP_SECRET, new Result.ResultListener() { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.4
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                    if (Result.OPERATION_SUCCEED.equals(result.getResultID())) {
                        IMSSDKManager.this.initialization = true;
                        Log.i(IMSSDKManager.TAG, "初始化结果: " + result.getResultDesc());
                        IMSSDKManager.this.initUserList(activity, callback);
                        return;
                    }
                    Log.i(IMSSDKManager.TAG, "初始化结果: " + result.getResultDesc() + "  ResultID === " + result.getResultID());
                    callback.onError(new Throwable(result.getResultDesc()));
                }
            });
            return;
        }
        initUserList(activity, callback);
    }

    public void goGenOTP(Context context) {
        TokenManager tokenManager = new TokenManager(context);
        String str = this.mUserName;
        tokenManager.getOTP(str, str, "GUOMI", System.currentTimeMillis() / 1000, null, 6, 60, new Result.ResultListener(this) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.5
            final /* synthetic */ IMSSDKManager this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initUserList(Context context, ObservableEmitter<Boolean> callback) {
        callback.onNext(Boolean.valueOf(!this.mSeedExist));
        callback.onComplete();
    }

    public Observable<String> getStatus(final Context context) {
        return Observable.create(new ObservableOnSubscribe(this, context) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$piNZPblMbBk8ExWVJir6q3FRsVw
            public final /* synthetic */ IMSSDKManager f$0;
            public final /* synthetic */ Context f$1;

            /* JADX WARN: Invalid debug info offset */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    public /* synthetic */ void lambda$getStatus$7$IMSSDKManager(final Context context, ObservableEmitter emitter) throws Exception {
        goGetStatu(this.mUserName, context, emitter);
    }

    public /* synthetic */ void lambda$newUser$8$IMSSDKManager(final Context context, ObservableEmitter emitter) throws Exception {
        goNewUser(this.mUserName, context, emitter);
    }

    public Observable<String> newUser(final Context context) {
        return Observable.create(new ObservableOnSubscribe(this, context) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$nfvpGB9nRA3aQ28vsrR4M8zpGuM
            public final /* synthetic */ IMSSDKManager f$0;
            public final /* synthetic */ Context f$1;

            /* JADX WARN: Invalid debug info offset */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    private void goNewUser(String userName, Context context, ObservableEmitter<String> callback) {
        if (this.userManager == null) {
            this.userManager = new UserManager(context);
        }
        try {
            JSONObject jSONObject = new JSONObject(this.okHttpClient.newCall(new Request.Builder().url("https://".concat(this.mHost).concat("/MAuthServer/user/newUser.do?username=" + userName + "&istoken=2&realname=jxxyuser")).get().build()).execute().body().string());
            callback.onNext(jSONObject.optString("code"));
            String strOptString = jSONObject.optString("uid");
            this.UID = strOptString;
            if (!TextUtils.isEmpty(strOptString)) {
                uploadUID(context);
            }
            callback.onComplete();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }

    private void goGetStatu(String userName, Context context, final ObservableEmitter<String> callback) {
        new CertManager(context).getStatusOnLine(userName, new Result.ResultListener(callback) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$Uy3kgrp4SnihT5QZdSCqXzGVCxE
            public final /* synthetic */ ObservableEmitter f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public final void handleResult(Result result) {
            }
        });
    }

    static /* synthetic */ void lambda$goGetStatu$9(final ObservableEmitter callback, Result result) {
        Log.e("goGetStatu", "(IMSSDKManager.java:276) --->" + result.toString());
        if (result.getResultID().equals(Result.OPERATION_SUCCEED)) {
            String resultID = result.getResultID();
            resultID.hashCode();
            switch (resultID) {
                case "IE1022":
                case "IE1023":
                    callback.onNext(result.getResultID());
                    callback.onComplete();
                    break;
                case "IE1024":
                case "IE1025":
                    callback.onError(new Throwable(result.getResultDesc()));
                    break;
                default:
                    callback.onNext(result.getResultID());
                    callback.onComplete();
                    break;
            }
        }
        callback.onNext(result.getResultID());
        callback.onComplete();
    }

    private Observable<String> goRequestCert(final Context context, final String userName, String PIN, final String resultID) {
        return Observable.create(new ObservableOnSubscribe(this, context, userName, resultID) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$TZpTwfWwW_I8VbRf7I9jOdjAOy4
            public final /* synthetic */ IMSSDKManager f$0;
            public final /* synthetic */ Context f$1;
            public final /* synthetic */ String f$2;
            public final /* synthetic */ String f$3;

            /* JADX WARN: Invalid debug info offset */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    public /* synthetic */ void lambda$goRequestCert$10$IMSSDKManager(final Context context, final String userName, final String resultID, ObservableEmitter emmiter) throws Exception {
        CertManager certManager = new CertManager(context);
        boolean zIsCertExist = certManager.isCertExist(userName);
        if (resultID.equals(Result.STATUS_EFFECTIVE) && zIsCertExist) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy年mm月dd日 hh:mm:ss");
            long time = simpleDateFormat.parse(certManager.getCertField(userName, 6)).getTime();
            long time2 = simpleDateFormat.parse(certManager.getCertField(userName, 7)).getTime();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis >= time && jCurrentTimeMillis <= time2) {
                emmiter.onNext(resultID);
                emmiter.onComplete();
                return;
            }
        }
        new CertManager(context).requestCert(userName, userName, new Result.ResultListener(this, emmiter, context, userName) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.6
            final /* synthetic */ IMSSDKManager this$0;
            final /* synthetic */ Context val$context;
            final /* synthetic */ ObservableEmitter val$emmiter;
            final /* synthetic */ String val$userName;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    private Observable<String> goSign(final Context context, final String userName, final String PIN) {
        return Observable.create(new ObservableOnSubscribe() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$IMSSDKManager$3xBYWMJ6QY393jK3i4qa3dJgCGo
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) throws Exception {
                this.f$0.lambda$goSign$11$IMSSDKManager(context, userName, PIN, observableEmitter);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io());
    }

    public /* synthetic */ void lambda$goSign$11$IMSSDKManager(final Context context, final String userName, final String PIN, final ObservableEmitter emitter) throws Exception {
        new CertManager(context).verifyPIN(userName, PIN, new Result.ResultListener() { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.7
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
                if (TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID())) {
                    IMSSDKManager.this.sign(context, userName, PIN, emitter);
                } else {
                    emitter.onNext(result.getResultID());
                    emitter.onComplete();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sign(final Context context, String userName, String PIN, final ObservableEmitter<String> emitter) {
        System.currentTimeMillis();
        String strValueOf = String.valueOf(new Random().nextLong());
        SignManager signManager = new SignManager(context);
        Result.ResultListener resultListener = new Result.ResultListener() { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.8
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
                if (TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID())) {
                    IMSSDKManager.this.isAlreadySign = true;
                    IMSSDKManager.this.doVerifySign(context, result.getResultDesc(), emitter);
                } else {
                    emitter.onError(new Throwable(result.getResultDesc()));
                }
            }
        };
        String strEncodeToString = Base64.encodeToString((this.mUserName + strValueOf).getBytes(), 2);
        this.plainText = strEncodeToString;
        signManager.sign(userName, PIN, strEncodeToString.getBytes(), 1, resultListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doVerifySign(Context context, String msg, final ObservableEmitter<String> emitter) {
        System.currentTimeMillis();
        String.valueOf(new Random().nextLong());
        new SignManager(context).attachVerifyOnLine(msg, new Result.ResultListener() { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.9
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
                TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID());
                emitter.onNext(result.getResultID());
                emitter.onComplete();
            }
        });
    }

    public void qrLogin(String qrData, Context context, CallbackContext callbackContext) {
        QRManager qRManager = new QRManager(context);
        String str = this.mUserName;
        qRManager.qrLoginByCert(str, str, qrData, 1, new Result.ResultListener(this) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.10
            final /* synthetic */ IMSSDKManager this$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
            public void handleResult(Result result) {
            }
        });
    }

    public void goMakeEnvelopWithCert(Context context, String s) {
        new Thread(new Runnable(this, new CertManager(context), s) { // from class: com.zxy.studentapp.business.utils.IMSSDKManager.11
            final /* synthetic */ IMSSDKManager this$0;
            final /* synthetic */ CertManager val$certManager;
            final /* synthetic */ String val$s;

            /* JADX INFO: renamed from: com.zxy.studentapp.business.utils.IMSSDKManager$11$1, reason: invalid class name */
            class AnonymousClass1 implements Result.ResultListener {
                final /* synthetic */ AnonymousClass11 this$1;

                /* JADX WARN: Invalid debug info offset */
                AnonymousClass1(final AnonymousClass11 this$1) {
                }

                /* JADX WARN: Invalid debug info offset */
                @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
                public void handleResult(Result result) {
                }
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }).start();
    }

    private SSLSocketFactory initSSLSocketFactory() throws GeneralSecurityException, IOException {
        return TLSAndroidUtils.createSSLSocketFactory("GMTLSV1.1", TRUST_CERTS);
    }

    private OkHttpClient.Builder getOkHttpClientBuilder(Context context) throws Exception {
        return TLSAndroidUtils.createOkHttpClientBuilder(SSL_PROTOCOL.GMThenGJ, false, true, TRUST_CERTS);
    }
}
