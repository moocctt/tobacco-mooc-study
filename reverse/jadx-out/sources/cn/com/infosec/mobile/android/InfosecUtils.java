package cn.com.infosec.mobile.android;

import android.text.TextUtils;
import android.util.Base64;
import cn.com.infosec.mobile.android.result.Result;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class InfosecUtils {
    public static void deriveKeyFromPlain(String str, int i, Result.ResultListener resultListener) {
        if (TextUtils.isEmpty(str) || i == 0) {
            resultListener.handleResult(new Result(Result.INVALID_PARAMETERS));
        }
        resultListener.handleResult(new Result(Result.OPERATION_SUCCEED, Base64.encodeToString(deriveKeyFromPlainNative(str.getBytes(), i), 2)));
    }

    public static native byte[] deriveKeyFromPlainNative(byte[] bArr, int i);
}
