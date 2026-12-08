package com.zxy.studentapp.business.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import cn.com.infosec.mobile.android.IMSSdk;
import com.alipay.sdk.util.j;
import com.baidu.yeying.kit.YeYingManager;
import com.cordova.utils.AndUtilPlugin;
import com.gensee.routine.UserInfo;
import com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.google.gson.Gson;
import com.zbar.lib.CaptureActivity;
import com.zhixueyun.commonlib.GlobalConstants;
import com.zhixueyun.commonlib.StatusConstants;
import com.zhixueyun.commonlib.utils.ApkDownloader;
import com.zhixueyun.commonlib.utils.DisplayUtils;
import com.zhixueyun.commonlib.utils.NetUtils;
import com.zhixueyun.commonlib.utils.PhoneUtils;
import com.zhixueyun.commonlib.utils.WindowManagerUtils;
import com.zhixueyun.commonlib.view.share.Constants;
import com.zhixueyun.commonlib.watermask.WaterMask;
import com.zxy.studentapp.R;
import com.zxy.studentapp.ZXYApplication;
import com.zxy.studentapp.business.epub.activity.EpubMainActivity;
import com.zxy.studentapp.business.live.VhallMiddleLauncher;
import com.zxy.studentapp.business.pdf.SimplePDFActivity;
import com.zxy.studentapp.business.web.WebViewActivity;
import com.zxy.studentapp.common.http.HttpUtils;
import com.zxy.studentapp.common.utils.StringUtils;
import java.io.File;
import java.util.HashMap;
import java.util.Locale;
import nl.siegmann.epublib.domain.Metadata;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AndroidUtilsController {
    public static AndUtilPlugin andUtilPlugin;
    private CordovaInterface cordovaInterface;
    private Gson mGson = new Gson();
    private final AndUtilPlugin plugin;
    private CallbackContext scannerCb;
    private CallbackContext webUrlCB;

    static {
        C.i(33554554);
    }

    public native ActivityInfo getDefaultWebViewInfo();

    public native void goBack();

    public native void onDestroy();

    public void statusbartext(CordovaArgs args) {
    }

    public AndroidUtilsController(CordovaInterface cordovaInterface, AndUtilPlugin basePlugin) {
        this.cordovaInterface = cordovaInterface;
        this.plugin = basePlugin;
    }

    public void saveImageByUrl(CordovaArgs args) {
        final String strOptString = args.optString(0);
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this, strOptString) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$wf5LFTO6XxQkNuO4GfQEhwMKZCA
            public final /* synthetic */ AndroidUtilsController f$0;
            public final /* synthetic */ String f$1;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    public /* synthetic */ void lambda$saveImageByUrl$1$AndroidUtilsController(final String url) {
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this, url) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$3V28Uw9km5Z2ChQ1akCAwUJEX-U
            public final /* synthetic */ AndroidUtilsController f$0;
            public final /* synthetic */ String f$1;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    public /* synthetic */ void lambda$null$0$AndroidUtilsController(final String url) {
        HttpUtils.getInsatance(this.cordovaInterface.getActivity()).getRequest(url, new HttpUtils.HttpCallback(this) { // from class: com.zxy.studentapp.business.utils.AndroidUtilsController.1
            final /* synthetic */ AndroidUtilsController this$0;

            @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
            public void failedCallback(String msg) {
            }

            /* JADX WARN: Invalid debug info offset */
            /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
                jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001b
                	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
                	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
                */
            @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
            public void sucCallback(okhttp3.Response r3) throws java.io.IOException {
                /*
                    r2 = this;
                    return
                L32:
                */
                throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.utils.AndroidUtilsController.AnonymousClass1.sucCallback(okhttp3.Response):void");
            }
        });
    }

    public void netinfo(CordovaArgs args) {
        sendMsgToJS(NetUtils.isConnected(this.cordovaInterface.getActivity()) + "");
    }

    public void videoDisplay(final CordovaArgs args) {
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this, args) { // from class: com.zxy.studentapp.business.utils.AndroidUtilsController.2
            final /* synthetic */ AndroidUtilsController this$0;
            final /* synthetic */ CordovaArgs val$args;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void vhallBusiness(CordovaArgs args) throws JSONException {
        String strOptString;
        if (PhoneUtils.checkAudioPermission(this.cordovaInterface.getActivity()) && PhoneUtils.checkCameraPermission(this.cordovaInterface.getActivity()) && (strOptString = args.optString(0)) != null) {
            JSONObject jSONObject = new JSONObject(strOptString);
            JSONArray jSONArray = new JSONArray(jSONObject.optString("shareInfo"));
            Constants.packageShareInfo(jSONArray.optJSONObject(0), jSONArray.optJSONObject(1), jSONArray.optJSONObject(2), jSONArray.optJSONObject(3), jSONArray.optJSONObject(4));
            boolean zOptBoolean = jSONObject.optBoolean("needMobilePublish");
            int iOptInt = jSONObject.optInt("status");
            if (iOptInt < 3 && zOptBoolean) {
                VhallMiddleLauncher.getInstance().startAppPush(this.plugin.cordova.getActivity(), strOptString);
            } else if (iOptInt == 3) {
                VhallMiddleLauncher.getInstance().startWatchPlayBack(this.plugin.cordova.getActivity(), strOptString);
            } else if (iOptInt > 1) {
                VhallMiddleLauncher.getInstance().startPcWatch(this.plugin.cordova.getActivity(), strOptString);
            }
        }
    }

    public void setLanguage(CordovaArgs args) {
        String strOptString = args.optString(0);
        if (Build.VERSION.SDK_INT < 17) {
            return;
        }
        Resources resources = this.cordovaInterface.getActivity().getResources();
        Configuration configuration = resources.getConfiguration();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        strOptString.hashCode();
        if (strOptString.equals(Metadata.DEFAULT_LANGUAGE)) {
            configuration.setLocale(Locale.ENGLISH);
        } else if (strOptString.equals("zh")) {
            configuration.setLocale(Locale.SIMPLIFIED_CHINESE);
        }
        resources.updateConfiguration(configuration, displayMetrics);
    }

    public void transColor(CordovaArgs args) {
        try {
            JSONObject jSONObject = new JSONObject(args.getString(0));
            String string = jSONObject.getString("themeColor");
            String string2 = jSONObject.getString("navBg");
            String string3 = jSONObject.getString("navIcon");
            int iColorNumTrans = StringUtils.colorNumTrans(string.replace("#", ""));
            int iColorNumTrans2 = StringUtils.colorNumTrans(string2.replace("#", ""));
            int iColorNumTrans3 = StringUtils.colorNumTrans(string3.replace("#", ""));
            GlobalConstants.DEFAULT_IMG_COLOR = iColorNumTrans3;
            GlobalConstants.DEFAULT_TEXT_COLOR = iColorNumTrans3;
            GlobalConstants.DEFAULT_BG_COLOR = iColorNumTrans2;
            GlobalConstants.DEFAULT_SCANNER_COLOR = iColorNumTrans;
            GlobalConstants.DEFAULT_SCANNER_PRE_COLOR = iColorNumTrans;
        } catch (JSONException e) {
            GlobalConstants.DEFAULT_IMG_COLOR = -16777216;
            GlobalConstants.DEFAULT_TEXT_COLOR = -16777216;
            GlobalConstants.DEFAULT_BG_COLOR = -1;
            GlobalConstants.DEFAULT_SCANNER_COLOR = GlobalConstants.STATIC_MAIN_COLOR;
            GlobalConstants.DEFAULT_SCANNER_PRE_COLOR = GlobalConstants.STATIC_MAIN_COLOR;
            e.printStackTrace();
        }
    }

    public void orientation(CordovaArgs args) {
        try {
            this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this, args.getBoolean(0), args.getInt(1)) { // from class: com.zxy.studentapp.business.utils.AndroidUtilsController.3
                final /* synthetic */ AndroidUtilsController this$0;
                final /* synthetic */ boolean val$aBoolean;
                final /* synthetic */ int val$anInt;

                /* JADX WARN: Invalid debug info offset */
                @Override // java.lang.Runnable
                public void run() {
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void fullScreen(final CordovaArgs args) {
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this, args) { // from class: com.zxy.studentapp.business.utils.AndroidUtilsController.4
            final /* synthetic */ AndroidUtilsController this$0;
            final /* synthetic */ CordovaArgs val$args;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        });
    }

    public void immersive(CordovaArgs args) {
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable(this) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$vQDmlGS3B5Zx8cl6rENbJS-l4R8
            public final /* synthetic */ AndroidUtilsController f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
    }

    public /* synthetic */ void lambda$immersive$2$AndroidUtilsController() {
        PhoneUtils.immersive(this.cordovaInterface.getActivity());
    }

    public void scanner(CordovaArgs args) {
        Intent intent = new Intent(this.cordovaInterface.getActivity(), (Class<?>) CaptureActivity.class);
        intent.setFlags(UserInfo.Privilege.CAN_GLOBAL_MESSAGE);
        this.scannerCb = this.plugin.currentCallbackContext;
        this.cordovaInterface.startActivityForResult(this.plugin, intent, 4368);
    }

    public void sdSize(CordovaArgs args) {
        HashMap map = new HashMap();
        map.put(StatusConstants.SD_USEFUL_SIZE, PhoneUtils.getSDUsefulSize(this.cordovaInterface.getActivity()));
        map.put(StatusConstants.SD_USED_SIZE, PhoneUtils.getSDUsedSize(this.cordovaInterface.getActivity()));
        map.put(StatusConstants.DOWNLOAD_SIZE, PhoneUtils.getDownloadFileSize(this.cordovaInterface.getActivity()));
        sendMsgToJS(new Gson().toJson(map));
    }

    public void startYeying(CordovaArgs args) {
        YeYingManager yeYingManagerSharedYYSDK = YeYingManager.sharedYYSDK();
        yeYingManagerSharedYYSDK.initWithToken("mooc", ".baidu.com");
        yeYingManagerSharedYYSDK.configTitleBar(null, null, 2131165865);
        try {
            yeYingManagerSharedYYSDK.show(this.cordovaInterface.getActivity(), "online");
        } catch (Exception e) {
            new AlertDialog.Builder(this.cordovaInterface.getActivity()).setTitle("调起夜莺客服页面失败").setMessage(e.getMessage()).show();
        }
    }

    public void setToken(CordovaArgs args) {
        GlobalConstants.token = args.optString(0);
        GlobalConstants.token = GlobalConstants.token.substring(GlobalConstants.token.indexOf("=") + 1, GlobalConstants.token.length());
    }

    public void setBackendUrl(CordovaArgs args) {
        GlobalConstants.backendUrl = args.optString(0);
    }

    public void setWaterMask(CordovaArgs args) {
        WaterMask.getInsatance().init(args.optString(0), args.optString(1), this.cordovaInterface.getActivity());
    }

    public void inputState(CordovaArgs args) {
        Log.v("WebViewActivity", args.optString(0));
        WindowManagerUtils.inputResize(this.cordovaInterface.getActivity(), args.optString(0));
    }

    public void getStatusHeight(CordovaArgs args, final CallbackContext callbackContext) {
        final Activity activity = this.cordovaInterface.getActivity();
        activity.runOnUiThread(new Runnable() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$VLzymfpDNBhAaMrBdRHQsURAXnw
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$getStatusHeight$4$AndroidUtilsController(activity, callbackContext);
            }
        });
    }

    public /* synthetic */ void lambda$getStatusHeight$4$AndroidUtilsController(final Activity activity, final CallbackContext callbackContext) {
        View decorView = activity.getWindow().getDecorView();
        Runnable runnable = new Runnable() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$Fi79GtC81qxCbH9bSllwDpV8GhQ
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$null$3$AndroidUtilsController(activity, callbackContext);
            }
        };
        if (decorView.getRootWindowInsets() != null) {
            runnable.run();
        } else {
            decorView.post(runnable);
        }
    }

    public /* synthetic */ void lambda$null$3$AndroidUtilsController(final Activity activity, final CallbackContext callbackContext) {
        int iPx2dip = DisplayUtils.px2dip(activity, PhoneUtils.getSafeInsetTop(activity));
        if (iPx2dip <= 0) {
            iPx2dip = DisplayUtils.px2dip(activity, PhoneUtils.getStatusBarHeight(activity));
        }
        this.plugin.sendMessageToJSBySelfCallback(String.valueOf(Math.max(iPx2dip, 0)), callbackContext);
    }

    public void getNetWorkState(CordovaArgs args) {
        if (NetUtils.isConnected(this.cordovaInterface.getActivity())) {
            sendMsgToJS("0");
        } else {
            sendMsgToJS("1");
        }
    }

    public void enablePrevent(final CordovaArgs args) {
        this.cordovaInterface.getActivity().runOnUiThread(new Runnable() { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$BPE6_e0p3Ov9L6k2eaE3yqBlySc
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$enablePrevent$5$AndroidUtilsController(args);
            }
        });
    }

    public /* synthetic */ void lambda$enablePrevent$5$AndroidUtilsController(final CordovaArgs args) {
        if (args.optBoolean(0)) {
            this.cordovaInterface.getActivity().getWindow().setFlags(8192, 8192);
        } else {
            this.cordovaInterface.getActivity().getWindow().clearFlags(8192);
        }
    }

    public void docTurnTo(CordovaArgs args) {
        String strOptString = args.optString(0);
        Log.v("OkHttp", strOptString);
        Constants.packageShareInfo(args.optJSONObject(1), args.optJSONObject(2), args.optJSONObject(3), args.optJSONObject(4), args.optJSONObject(5));
        Intent intent = new Intent(this.cordovaInterface.getActivity(), (Class<?>) EpubMainActivity.class);
        intent.putExtra("path", strOptString);
        this.cordovaInterface.startActivityForResult(this.plugin, intent, StatusConstants.DOC_REQUEST_CODE);
        andUtilPlugin = this.plugin;
    }

    public void pdfTurnTo(CordovaArgs args) {
        try {
            Constants.packageShareInfo(args.optJSONObject(2), args.optJSONObject(3), args.optJSONObject(4), args.optJSONObject(5), args.optJSONObject(6));
            Intent intent = new Intent(this.cordovaInterface.getActivity(), (Class<?>) SimplePDFActivity.class);
            intent.putExtra("path", PhoneUtils.getDownloadPath(this.cordovaInterface.getActivity()) + File.separator + StringUtils.getUrlName(args.getString(0)));
            intent.putExtra("title", args.getString(1));
            this.cordovaInterface.startActivityForResult(this.plugin, intent, StatusConstants.PDF_REQUEST_CODE);
            andUtilPlugin = this.plugin;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void versionDownload(CordovaArgs args) {
        String strOptString = args.optString(0);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(strOptString));
        if (getDefaultWebViewInfo() != null) {
            this.cordovaInterface.getActivity().startActivity(Intent.createChooser(intent, "请选择浏览器"));
        }
    }

    public void apkDownloader(CordovaArgs args) {
        if (Build.VERSION.SDK_INT >= 23) {
            if (PermissionUtils.hasAlwaysDeniedPermission(this.cordovaInterface.getActivity(), "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE")) {
                PermissionUtils.requestPermissions(this.cordovaInterface.getActivity(), 17, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"}, new PermissionUtils.OnPermissionListener(this, args) { // from class: com.zxy.studentapp.business.utils.AndroidUtilsController.5
                    final /* synthetic */ AndroidUtilsController this$0;
                    final /* synthetic */ CordovaArgs val$args;

                    @Override // com.zxy.studentapp.business.utils.PermissionUtils.OnPermissionListener
                    public void onPermissionDenied(String[] deniedPermissions) {
                    }

                    /* JADX WARN: Invalid debug info offset */
                    @Override // com.zxy.studentapp.business.utils.PermissionUtils.OnPermissionListener
                    public void onPermissionGranted() {
                    }
                });
            }
        } else {
            ApkDownloader.getInstance().judgeNetType(this.cordovaInterface.getActivity(), args.optString(0), BitmapFactory.decodeResource(this.cordovaInterface.getActivity().getResources(), R.mipmap.icon));
        }
    }

    public void closeActivity(CordovaArgs args) {
        ZXYApplication zXYApplication = (ZXYApplication) this.cordovaInterface.getActivity().getApplication();
        if ((zXYApplication.getCurrentActivity() instanceof SimplePDFActivity) || (zXYApplication.getCurrentActivity() instanceof EpubMainActivity)) {
            zXYApplication.getCurrentActivity().finish();
        }
    }

    public void webUrl(CordovaArgs args, CallbackContext callbackContext) {
        this.webUrlCB = callbackContext;
        String strOptString = args.optString(0);
        String strOptString2 = args.optString(1);
        String strOptString3 = args.optString(2);
        Intent intent = new Intent(this.cordovaInterface.getActivity(), (Class<?>) WebViewActivity.class);
        intent.putExtra("webUrl", strOptString);
        intent.putExtra(StatusConstants.WEB_DISPLAY_TITLE, strOptString2);
        intent.putExtra("token", strOptString3);
        this.cordovaInterface.startActivityForResult(this.plugin, intent, 144);
        andUtilPlugin = this.plugin;
    }

    public void getCurrentRunningForeground(CordovaArgs args) {
        new Thread(new Runnable(this) { // from class: com.zxy.studentapp.business.utils.-$$Lambda$AndroidUtilsController$k6TFE42EjVlWigwtJn9buQRSUcg
            public final /* synthetic */ AndroidUtilsController f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public final void run() {
            }
        }).start();
    }

    public /* synthetic */ void lambda$getCurrentRunningForeground$6$AndroidUtilsController() {
        try {
            Thread.sleep(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) this.cordovaInterface.getActivity().getSystemService("activity")).getRunningAppProcesses()) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(this.cordovaInterface.getActivity().getApplicationInfo().processName)) {
                sendMsgToJS("0");
                return;
            }
        }
        sendMsgToJS("1");
    }

    public void IMSSign(CordovaArgs args) {
        andUtilPlugin = this.plugin;
        IMSSDKManager.getInstance().IMSSDKstart(this.cordovaInterface.getActivity(), args.optString(0), args.optString(0));
    }

    public void getStatusOnLine(CordovaArgs args) {
        andUtilPlugin = this.plugin;
        IMSSDKManager.getInstance().getStatusOnLine(this.cordovaInterface.getActivity(), args.optString(0));
    }

    public void getIMSOTP(CordovaArgs args) {
        andUtilPlugin = this.plugin;
        IMSSDKManager.getInstance().goGenOTP(this.cordovaInterface.getActivity());
    }

    public void makeEnvelopWithCert(CordovaArgs args) {
        andUtilPlugin = this.plugin;
        IMSSDKManager.getInstance().goMakeEnvelopWithCert(this.cordovaInterface.getActivity(), args.optString(0));
    }

    public void getIMEI(CordovaArgs args) {
        sendMsgToJS(IMSSdk.deviceIdentifier());
    }

    public boolean permission(CordovaArgs args) {
        if (!PhoneUtils.checkPermission(this.cordovaInterface.getActivity(), 0)) {
            return true;
        }
        this.plugin.currentCallbackContext.success();
        return true;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        String string;
        if (requestCode != 144) {
            switch (requestCode) {
                case 4368:
                    if (intent != null && intent.getExtras() != null && (string = intent.getExtras().getString(j.c)) != null) {
                        if (string.startsWith("infosec")) {
                            IMSSDKManager.getInstance().qrLogin(string, this.cordovaInterface.getActivity(), this.scannerCb);
                        }
                        HashMap map = new HashMap();
                        map.put("text", string);
                        map.put("code", resultCode + "");
                        this.plugin.sendMessageToJSBySelfCallback(this.mGson.toJson(map), this.scannerCb);
                        break;
                    }
                    break;
                case StatusConstants.DOC_REQUEST_CODE /* 4369 */:
                    if (resultCode == -1) {
                        sendMsgToJS("1");
                    } else {
                        sendMsgToJS("0");
                    }
                    break;
                case StatusConstants.PDF_REQUEST_CODE /* 4370 */:
                    sendMsgToJS("0");
                    break;
            }
            return;
        }
        Log.v("VideoControllerImpl", "回调");
        if (intent != null) {
            this.plugin.sendMessageToJSBySelfCallback(intent.getStringExtra(StatusConstants.SPECAIL_URL), this.webUrlCB);
        } else {
            this.plugin.sendMessageToJSBySelfCallback("", this.webUrlCB);
        }
    }

    public void onConfigurationChanged(Configuration newConfig) {
        if (newConfig.orientation == 1) {
            sendMsgToJS("por");
        }
    }

    public void sendMsgToJS(String s) {
        Log.v("VideoControllerImpl", "回调111" + s);
        this.plugin.sendMessageToJS(s);
    }
}
