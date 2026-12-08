package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import cn.com.infosec.mobile.android.IMSAppAction;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AppManager {
    private IMSAppAction imsAppAction;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.AppManager$1, reason: invalid class name */
    class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ AppManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(AppManager appManager, Result.ResultListener resultListener) {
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
    public AppManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IMSAppAction access$000(AppManager appManager) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result checkIntegratorVersion() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void checkIntegratorVersion(Result.ResultListener resultListener) {
    }
}
