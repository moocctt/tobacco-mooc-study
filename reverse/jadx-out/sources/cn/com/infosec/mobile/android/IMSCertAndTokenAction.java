package cn.com.infosec.mobile.android;

import android.content.Context;
import android.text.TextUtils;
import cn.com.infosec.mobile.android.otp.InfosecOTP;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.xlog.XLog;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSCertAndTokenAction extends IMSCertAction {
    private InfosecOTP infosecOTP;

    public IMSCertAndTokenAction(Context context) {
        super(context);
        this.infosecOTP = new InfosecOTP();
    }

    private Result checkAndImportSeed(String str, String str2, JSONObject jSONObject, Result result) {
        try {
            if (!TextUtils.equals(Result.OPERATION_SUCCEED, result.getResultID())) {
                return result;
            }
            String string = jSONObject.getString("seed");
            String strOptString = jSONObject.optString("seedId");
            if (!TextUtils.isEmpty(strOptString)) {
                this.infosecOTP.writeSeed(str.concat("_").concat(strOptString), string, str2);
                Set<String> stringSet = getUserSP(str).getStringSet("SEED_IDS", null);
                HashSet hashSet = new HashSet();
                if (stringSet != null && stringSet.size() > 0) {
                    hashSet.addAll(stringSet);
                }
                hashSet.add(strOptString);
                getUserSP(str).edit().putStringSet("SEED_IDS", hashSet).apply();
            }
            String strOptString2 = jSONObject.optString("oldSeed");
            String strOptString3 = jSONObject.optString("oldSeedId");
            if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3)) {
                this.infosecOTP.writeSeed(str.concat("_").concat(strOptString3), strOptString2, str2);
                Set<String> stringSet2 = getUserSP(str).getStringSet("SEED_IDS", null);
                HashSet hashSet2 = new HashSet();
                if (stringSet2 != null && stringSet2.size() > 0) {
                    hashSet2.addAll(stringSet2);
                }
                hashSet2.add(strOptString3);
                getUserSP(str).edit().putStringSet("SEED_IDS", hashSet2).apply();
            }
            return new Result(this.infosecOTP.writeSeed(str, string, str2) ? jSONObject.getString("resultcode") : Result.IMPORT_SEED_FAILED);
        } catch (JSONException e) {
            IMSSdk.mLogger.log(Level.SEVERE, "申请种子失败:JSON异常", (Throwable) e);
            XLog.d("申请种子失败:JSON异常" + e);
            return new Result(Result.JSON_EXCAPTION, jSONObject.toString());
        }
    }

    private Map<String, String> reorganizeRequestParams(String str, Map<String, String> map) {
        map.put("sm2pubkey", this.infosecOTP.getPubKey(str));
        return map;
    }

    @Override // cn.com.infosec.mobile.android.IMSCertAction
    public Map<String, String> certBegin(String str, String str2) {
        return reorganizeRequestParams(str, super.certBegin(str, str2));
    }

    @Override // cn.com.infosec.mobile.android.IMSCertAction
    public Result certFinal(String str, String str2, JSONObject jSONObject) {
        return checkAndImportSeed(str, str2, jSONObject, super.certFinal(str, str2, jSONObject));
    }

    @Override // cn.com.infosec.mobile.android.IMSCertAction
    public Map<String, String> collaborateCertBegin(String str, String str2, JSONObject jSONObject) {
        Map<String, String> mapCollaborateCertBegin = super.collaborateCertBegin(str, str2, jSONObject);
        return mapCollaborateCertBegin == null ? mapCollaborateCertBegin : reorganizeRequestParams(str, mapCollaborateCertBegin);
    }

    @Override // cn.com.infosec.mobile.android.IMSCertAction
    public Result collaborateCertFinal(String str, String str2, JSONObject jSONObject) {
        return checkAndImportSeed(str, str2, jSONObject, super.collaborateCertFinal(str, str2, jSONObject));
    }
}
