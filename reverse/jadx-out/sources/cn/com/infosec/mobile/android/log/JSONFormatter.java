package cn.com.infosec.mobile.android.log;

import android.content.pm.PackageManager;
import android.os.Build;
import cn.com.infosec.mobile.android.BuildConfig;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.managers.CertManager;
import cn.com.infosec.mobile.android.util.Util;
import cn.jpush.android.api.InAppSlotParams;
import com.alipay.sdk.packet.d;
import com.gensee.offline.GSOLComp;
import com.vhall.vhss.netutils.CoreNetCallback;
import java.util.GregorianCalendar;
import java.util.ResourceBundle;
import java.util.logging.Formatter;
import java.util.logging.LogRecord;
import nl.siegmann.epublib.epub.PackageDocumentBase;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JSONFormatter extends Formatter {
    private void a2(StringBuilder sb, int i) {
        if (i < 10) {
            sb.append('0');
        }
        sb.append(i);
    }

    private void appendISO8601(StringBuilder sb, long j) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.setTimeInMillis(j);
        sb.append(gregorianCalendar.get(1));
        sb.append('-');
        a2(sb, gregorianCalendar.get(2) + 1);
        sb.append('-');
        a2(sb, gregorianCalendar.get(5));
        sb.append('T');
        a2(sb, gregorianCalendar.get(11));
        sb.append(':');
        a2(sb, gregorianCalendar.get(12));
        sb.append(':');
        a2(sb, gregorianCalendar.get(13));
    }

    @Override // java.util.logging.Formatter
    public String format(LogRecord logRecord) {
        try {
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb = new StringBuilder();
            appendISO8601(sb, logRecord.getMillis());
            jSONObject.put(PackageDocumentBase.DCTags.date, sb.toString());
            jSONObject.put("millis", logRecord.getMillis());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(PackageDocumentBase.DCTags.identifier, Util.getIdentifier(IMSSdk.mContext));
            jSONObject2.put("brand", Build.BRAND);
            jSONObject2.put("model", Build.MODEL);
            jSONObject2.put("network_type", Util.getNetWorkType(IMSSdk.mContext));
            jSONObject2.put("platform", "Android");
            jSONObject2.put("sys_version", Build.VERSION.SDK_INT);
            jSONObject.put("device", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            PackageManager packageManager = IMSSdk.mContext.getPackageManager();
            String packageName = IMSSdk.mContext.getPackageName();
            jSONObject3.put("app_version", packageManager.getPackageInfo(packageName, 1).versionName);
            jSONObject3.put("packageName", packageName);
            jSONObject3.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject3.put("core_sdk_version", IMSSdk.version());
            jSONObject.put("app", jSONObject3);
            Object[] parameters = logRecord.getParameters();
            if (parameters != null && parameters.length > 0) {
                for (Object obj : parameters) {
                    if (obj instanceof String) {
                        String str = (String) obj;
                        if (str.startsWith(GSOLComp.SP_USER_NAME)) {
                            String[] strArrSplit = str.split(":");
                            if (strArrSplit.length >= 2) {
                                String str2 = strArrSplit[1];
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put(CoreNetCallback.USER_NAME, str2);
                                jSONObject4.put("cert_dn", new CertManager(IMSSdk.mContext).getCertField(str2, 0));
                                jSONObject.put("user", jSONObject4);
                            }
                        }
                    }
                }
            }
            jSONObject.put(InAppSlotParams.SLOT_KEY.SEQ, logRecord.getSequenceNumber());
            Object loggerName = logRecord.getLoggerName();
            if (loggerName != null) {
                jSONObject.put("mLogger", loggerName);
            }
            jSONObject.put("level", logRecord.getLevel().toString());
            if (logRecord.getSourceClassName() != null) {
                jSONObject.put("class", logRecord.getSourceClassName());
            }
            if (logRecord.getSourceMethodName() != null) {
                jSONObject.put(d.q, logRecord.getSourceMethodName());
            }
            jSONObject.put("thread", logRecord.getThreadID());
            if (logRecord.getMessage() != null) {
                jSONObject.put("message", formatMessage(logRecord));
            }
            ResourceBundle resourceBundle = logRecord.getResourceBundle();
            if (resourceBundle != null) {
                try {
                    if (resourceBundle.getString(logRecord.getMessage()) != null) {
                        jSONObject.put("key", logRecord.getMessage());
                        jSONObject.put("catalog", logRecord.getResourceBundleName());
                    }
                } catch (Exception unused) {
                }
            }
            Object[] parameters2 = logRecord.getParameters();
            if (parameters2 != null && parameters2.length != 0 && logRecord.getMessage().indexOf("{") == -1) {
                for (int i = 0; i < parameters2.length; i++) {
                    jSONObject.put("param_".concat(String.valueOf(i)), parameters2[i].toString());
                }
            }
            if (logRecord.getThrown() != null) {
                Throwable thrown = logRecord.getThrown();
                jSONObject.put("message", thrown.toString());
                StackTraceElement[] stackTrace = thrown.getStackTrace();
                for (int i2 = 0; i2 < stackTrace.length; i2++) {
                    StackTraceElement stackTraceElement = stackTrace[i2];
                    jSONObject.put("class_".concat(String.valueOf(i2)), stackTraceElement.getClassName());
                    jSONObject.put("method_".concat(String.valueOf(i2)), stackTraceElement.getMethodName());
                    if (stackTraceElement.getLineNumber() >= 0) {
                        jSONObject.put("line_".concat(String.valueOf(i2)), stackTraceElement.getLineNumber());
                    }
                }
            }
            return jSONObject.toString().concat("\n");
        } catch (PackageManager.NameNotFoundException | JSONException e) {
            e.printStackTrace();
            return null;
        }
    }
}
