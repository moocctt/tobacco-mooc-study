package cn.com.infosec.mobile.android;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.text.TextUtils;
import cn.com.infosec.jce.provider.InfosecProvider;
import cn.com.infosec.mobile.android.log.JSONFormatter;
import cn.com.infosec.mobile.android.log.MAuthHandler;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.Util;
import cn.com.infosec.mobile.android.xlog.LogConfiguration;
import cn.com.infosec.mobile.android.xlog.XLog;
import cn.com.infosec.mobile.android.xlog.flattener.ClassicFlattener;
import cn.com.infosec.mobile.android.xlog.interceptor.BlacklistTagsFilterInterceptor;
import cn.com.infosec.mobile.android.xlog.printer.AndroidPrinter;
import cn.com.infosec.mobile.android.xlog.printer.Printer;
import cn.com.infosec.mobile.android.xlog.printer.file.FilePrinter;
import cn.com.infosec.mobile.android.xlog.printer.file.backup.FileSizeBackupStrategy;
import cn.com.infosec.mobile.android.xlog.printer.file.clean.FileLastModifiedCleanStrategy;
import cn.com.infosec.mobile.android.xlog.printer.file.naming.DateFileNameGenerator;
import cn.com.infosec.mobile.android.xlog.printer.file.writer.SimpleWriter;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.security.Security;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.logging.Logger;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSSdk {
    public static String APP_NAME = "MAuthServer";
    public static final String BACKUP_LOG_FILE_NAME = "IMSSDK_LOG_REMAINING.txt";
    public static final String IMSSDK_LOG_NAME = "IMSSDK_LOG";
    private static final String LOG_FILE_NAME = "infosec_log";
    private static final long LOG_MAX_SIZE = 104857600;
    private static final long LOG_MAX_TIME = 604800000;
    public static String appIDentifier = null;
    public static String appIndex = "";
    public static String appSecretKey = null;
    public static String appSep = "";
    public static boolean enableDebugLog;
    public static boolean enableLogRequestTime;
    public static boolean enablePhoneCopy;
    public static int errCode;
    public static String errMessage;
    public static Printer globalFilePrinter;
    public static boolean isAppIndex;
    public static Context mContext;
    public static Logger mLogger;
    private static boolean monitoringNetworkState;
    public static NetworkInterface networkInterface;
    private static NetworkStateReceiver networkStateReceiver;
    public static int timeoutMillSeconds;

    private static final class NetworkStateReceiver extends BroadcastReceiver {
        /* JADX WARN: Invalid debug info offset */
        private NetworkStateReceiver() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ NetworkStateReceiver(AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
        }
    }

    static {
        System.loadLibrary("sm9");
        System.loadLibrary("InfosecMSSL");
        Security.insertProviderAt(new InfosecProvider(), 99);
    }

    public static boolean clientRegistEnable() {
        return new IMSAction(mContext).clientRegistEnable();
    }

    public static boolean deleteLog() {
        File file = new File(getLogFile().getPath(), LOG_FILE_NAME);
        if (file.exists()) {
            return Util.deleteFolder(file);
        }
        return false;
    }

    public static String deviceIdentifier() {
        return Util.getIdentifier(mContext);
    }

    public static void enableDebugLog(boolean z) {
        enableDebugLog = z;
    }

    public static void enableLogRequestTime(boolean z) {
        enableLogRequestTime = z;
    }

    public static native void enableOutputNative(boolean z);

    public static void enablePhoneCopy(boolean z) {
        enablePhoneCopy = z;
    }

    public static int genP10Model() {
        return new IMSAction(mContext).genP10Model();
    }

    private static File getLogFile() {
        return mContext.getExternalCacheDir();
    }

    public static String getLogPath() {
        return new File(getLogFile().getPath(), LOG_FILE_NAME).getPath();
    }

    public static int getOTPLength() {
        return new IMSAction(mContext).getOTPLength();
    }

    public static int getQRCodeExpireMillSeconds() {
        return new IMSAction(mContext).getQRCodeExpireMillSeconds();
    }

    public static int getQRLoginPriority() {
        return new IMSAction(mContext).getQRLoginPriority();
    }

    public static int getSealerImageSize() {
        return new IMSAction(mContext).getSealerImageSize();
    }

    public static int getSignAndTokenMode() {
        return new IMSAction(mContext).getSignAndTokenMode();
    }

    public static int getSignCodeExpireMillSeconds() {
        return new IMSAction(mContext).getSignCodeExpireMillSeconds();
    }

    public static native String getVersionNative();

    private static void initXlog() {
        LogConfiguration logConfigurationBuild = new LogConfiguration.Builder().tag("infosec").addInterceptor(new BlacklistTagsFilterInterceptor("blacklist1", "blacklist2", "blacklist3")).build();
        AndroidPrinter androidPrinter = new AndroidPrinter(true);
        FilePrinter filePrinterBuild = new FilePrinter.Builder(getLogPath()).fileNameGenerator(new DateFileNameGenerator()).backupStrategy(new FileSizeBackupStrategy(LOG_MAX_SIZE)).cleanStrategy(new FileLastModifiedCleanStrategy(LOG_MAX_TIME)).flattener(new ClassicFlattener()).writer(new SimpleWriter() { // from class: cn.com.infosec.mobile.android.IMSSdk.1
            @Override // cn.com.infosec.mobile.android.xlog.printer.file.writer.SimpleWriter
            public void onNewFileCreated(File file) {
                super.onNewFileCreated(file);
                appendLog("\n>>>>>>>>>>>>>>>> File Header >>>>>>>>>>>>>>>>\nDevice Manufacturer: " + Build.MANUFACTURER + "\nDevice Model       : " + Build.MODEL + "\nAndroid Version    : " + Build.VERSION.RELEASE + "\nAndroid SDK        : " + Build.VERSION.SDK_INT + "\nSDK VersionName    : " + IMSSdk.version() + "\n<<<<<<<<<<<<<<<< File Header <<<<<<<<<<<<<<<<\n\n");
            }
        }).build();
        XLog.init(logConfigurationBuild, androidPrinter, filePrinterBuild);
        globalFilePrinter = filePrinterBuild;
    }

    public static void initialization(Context context, String str, String str2, String str3, String str4, Result.ResultListener resultListener) {
        if (context == null) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        } else {
            if (TextUtils.isEmpty(str)) {
                resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
                return;
            }
            mContext = context;
            initXlog();
            initialization(context, new IMSDefaultNetworkImpl(context, str, str2), str3, str4, resultListener);
        }
    }

    public static native boolean initializationNative(Context context, String str);

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized Result initializationOnLine(Context context, IMSAction iMSAction) {
        JSONObject jSONObjectHttpPost;
        try {
            JSONObject jSONObjectHttpPost2 = networkInterface.httpPost("/".concat(APP_NAME).concat(isAppIndex ? "/mobile/registerNew" : "/mobile/register"), iMSAction.initOnLineBegin());
            if (jSONObjectHttpPost2 == null) {
                iMSAction.clearAPICheckType();
                XLog.d("SDK初始化失败");
                return new Result(Result.IO_EXCEPTION, "初始化失败，responseData == null");
            }
            Result resultInitOnLineFinal = iMSAction.initOnLineFinal(jSONObjectHttpPost2);
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, resultInitOnLineFinal.getResultID())) {
                iMSAction.clearAPICheckType();
                if (networkStateReceiver == null) {
                    networkStateReceiver = new NetworkStateReceiver(null);
                }
                if (!monitoringNetworkState) {
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    monitoringNetworkState = context.registerReceiver(networkStateReceiver, intentFilter) != null;
                }
            }
            int aPICheckType = iMSAction.getAPICheckType();
            if (aPICheckType == 2 || aPICheckType == 3) {
                if (isAppIndex) {
                    jSONObjectHttpPost = networkInterface.httpPost("/".concat(APP_NAME).concat("/config/testAppId"), iMSAction.testAppIdBegin());
                } else {
                    jSONObjectHttpPost = networkInterface.httpPost("/".concat(APP_NAME).concat("/config/verifyAppId"), iMSAction.verifyAppIdBegin());
                }
                jSONObjectHttpPost2 = jSONObjectHttpPost;
                resultInitOnLineFinal = iMSAction.commonFinal(jSONObjectHttpPost2);
            }
            XLog.d("SDK初始化结果：" + jSONObjectHttpPost2);
            return resultInitOnLineFinal;
        } catch (Exception e) {
            XLog.d("SDK初始化失败：" + e);
            return new Result(Result.IO_EXCEPTION, e);
        }
    }

    public static void initializationWithAppIndex(Context context, String str, String str2, String str3, String str4, Result.ResultListener resultListener) {
        if (context == null) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        if (TextUtils.isEmpty(str)) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        mContext = context;
        initXlog();
        isAppIndex = true;
        initialization(context, new IMSDefaultNetworkImpl(context, str, str2), str3, str4, resultListener);
    }

    public static boolean isAppForceUpdate() {
        return new IMSAction(mContext).isAppForceUpdate();
    }

    public static boolean isCertAvailable() {
        return new IMSAction(mContext).isCertAvailable();
    }

    public static boolean isCollaborative() {
        return new IMSAction(mContext).isCollaborative();
    }

    public static boolean isInfosecCollaborative() {
        return new IMSAction(mContext).isInfosecCollaborative();
    }

    public static boolean isPDFAvailable() {
        return new IMSAction(mContext).isPDFAvailable();
    }

    public static boolean isPairedCert() {
        return new IMSAction(mContext).isPairedCert();
    }

    public static boolean isServerPDFMode() {
        return new IMSAction(mContext).isServerPDFMode();
    }

    public static boolean isSignAvailable() {
        return new IMSAction(mContext).isSignAvailable();
    }

    public static boolean isTokenAvailable() {
        return new IMSAction(mContext).isTokenAvailable();
    }

    public static void setNetworkTimeout(int i) {
        timeoutMillSeconds = i;
    }

    public static void transferLogRecord(final String str) {
        HashMap map = new HashMap();
        map.put("data", str);
        networkInterface.httpPost("/".concat(APP_NAME).concat("/log/uploadLog"), map, new NetworkInterface.NetworkCallback<JSONObject>() { // from class: cn.com.infosec.mobile.android.IMSSdk.3
            @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
            public void onFailed(String str2) {
                try {
                    File file = new File(IMSSdk.mContext.getCacheDir(), IMSSdk.BACKUP_LOG_FILE_NAME);
                    if (!file.exists()) {
                        file.createNewFile();
                    }
                    FileWriter fileWriter = new FileWriter(file, true);
                    fileWriter.write(str);
                    fileWriter.write("\r\n");
                    fileWriter.flush();
                    fileWriter.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }

            @Override // cn.com.infosec.mobile.android.net.NetworkInterface.NetworkCallback
            public void onSucceed(JSONObject jSONObject) {
                super.decodeFilter(jSONObject);
            }
        });
    }

    private static void uploadRemainingLogs() {
        new Thread() { // from class: cn.com.infosec.mobile.android.IMSSdk.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                super.run();
                try {
                    ArrayList arrayList = new ArrayList();
                    File file = new File(IMSSdk.mContext.getCacheDir(), IMSSdk.BACKUP_LOG_FILE_NAME);
                    if (file.exists()) {
                        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (TextUtils.isEmpty(line)) {
                                break;
                            } else {
                                arrayList.add(line);
                            }
                        }
                        bufferedReader.close();
                        file.delete();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            IMSSdk.transferLogRecord((String) it.next());
                        }
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
        }.start();
    }

    public static String version() {
        return BuildConfig.VERSION_NAME_CODE.concat(":").concat(getVersionNative());
    }

    public static Result initialization(Context context, String str, String str2, String str3, String str4) {
        if (context == null) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        if (TextUtils.isEmpty(str)) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        mContext = context;
        initXlog();
        return initialization(context, new IMSDefaultNetworkImpl(context, str, str2), str3, str4);
    }

    public static void initializationWithAppIndex(Context context, NetworkInterface networkInterface2, String str, String str2, Result.ResultListener resultListener) {
        if (context == null) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        mContext = context;
        isAppIndex = true;
        initXlog();
        initialization(context, networkInterface2, str, str2, resultListener);
    }

    public static void initialization(Context context, NetworkInterface networkInterface2, String str, String str2, Result.ResultListener resultListener) {
        if (context == null) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
            return;
        }
        mContext = context;
        appIDentifier = str;
        appSecretKey = str2;
        IMSAction iMSAction = new IMSAction(context);
        iMSAction.initNative(Util.getIdentifier(context));
        iMSAction.initLogger();
        networkInterface = networkInterface2;
        MAuthHandler mAuthHandler = new MAuthHandler();
        mAuthHandler.setFormatter(new JSONFormatter());
        mLogger.addHandler(mAuthHandler);
        uploadRemainingLogs();
        resultListener.handleResult(initializationOnLine(context, iMSAction));
    }

    public static Result initialization(Context context, NetworkInterface networkInterface2, String str, String str2) {
        if (context == null) {
            return new Result(Result.INVALID_PARAMETERS);
        }
        mContext = context;
        appIDentifier = str;
        appSecretKey = str2;
        IMSAction iMSAction = new IMSAction(context);
        iMSAction.initNative(Util.getIdentifier(context));
        iMSAction.initLogger();
        networkInterface = networkInterface2;
        MAuthHandler mAuthHandler = new MAuthHandler();
        mAuthHandler.setFormatter(new JSONFormatter());
        mLogger.addHandler(mAuthHandler);
        uploadRemainingLogs();
        return initializationOnLine(context, iMSAction);
    }
}
