package cn.com.infosec.mobile.android.otp;

import android.text.TextUtils;
import cn.com.infosec.mobile.android.IMSSdk;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.Arrays;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class InfosecOTP {
    private native boolean clearDataNative(String str);

    private native String getPubKeyNative(String str);

    private native boolean writeSeedNative(String str, String str2, String str3);

    public native boolean changePINNative(String str, String str2, String str3);

    public native boolean checkSeedNative(String str);

    public boolean clearData(String str) {
        return clearDataNative(str);
    }

    public String getOTP(String str, String str2, String str3, long j, String str4, int i, int i2) {
        if (TextUtils.isEmpty(str3) || 0 == j || i == 0 || i2 == 0) {
            XLog.d("getOTP: 参数不符合要求" + Arrays.toString(new String[]{str, str2, str3, String.valueOf(j), str4, String.valueOf(i), String.valueOf(i2)}));
            return null;
        }
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTP" + Arrays.toString(new String[]{str, str2, str3, String.valueOf(j), str4, String.valueOf(i), String.valueOf(i2)}));
        }
        String oTPNative = getOTPNative(str, str2, str3, j, str4, i, i2);
        if (IMSSdk.enableDebugLog) {
            XLog.d("getOTP " + oTPNative);
        }
        return oTPNative;
    }

    public native String getOTPNative(String str, String str2, String str3, long j, String str4, int i, int i2);

    public String getPubKey(String str) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("getPubKey alias = " + str);
        }
        String pubKeyNative = getPubKeyNative(str);
        if (IMSSdk.enableDebugLog) {
            XLog.d("getPubKey " + pubKeyNative);
        }
        return pubKeyNative;
    }

    public native int verifyPINNative(String str, String str2);

    public boolean writeSeed(String str, String str2, String str3) {
        if (IMSSdk.enableDebugLog) {
            XLog.d("writeSeedNative" + Arrays.toString(new String[]{str, str2, str3}));
        }
        boolean zWriteSeedNative = writeSeedNative(str, str2, str3);
        if (IMSSdk.enableDebugLog) {
            XLog.d("writeSeedNative " + zWriteSeedNative);
        }
        return zWriteSeedNative;
    }
}
