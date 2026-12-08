package cn.com.infosec.mobile.android;

import android.content.Context;
import cn.com.infosec.mobile.android.cert.InfosecCert;
import cn.com.infosec.mobile.android.result.Result;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSSymmKeyAction extends IMSAction {
    private InfosecCert infosecCert;
    private Jointer jointer;

    /* JADX WARN: Invalid debug info offset */
    public IMSSymmKeyAction(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] crypto(String str, String str2, int i, int i2, boolean z, String str3, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> genDEKBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public Result genDEKFinal(String str, String str2, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getCachedDEK(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getDEKBegin(String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public Result getDEKFinal(String str, String str2, String str3, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getDEKIDBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public Result getDEKIDFinal(String str, String str2, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] hmac(String str, String str2, String str3, String str4, byte[] bArr) {
        return null;
    }
}
