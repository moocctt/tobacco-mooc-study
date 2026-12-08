package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import cn.com.infosec.mobile.android.IMSSymmKeyAction;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SymmetricKeyManager {
    private IMSSymmKeyAction imsSymmKeyAction;
    private Context mContext;
    private String[] stringArray;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.SymmetricKeyManager$1, reason: invalid class name */
    class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ SymmetricKeyManager this$0;
        final /* synthetic */ String val$clientID;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(SymmetricKeyManager symmetricKeyManager, Result.ResultListener resultListener, String str, String str2) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.SymmetricKeyManager$2, reason: invalid class name */
    class AnonymousClass2 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ SymmetricKeyManager this$0;
        final /* synthetic */ String val$clientID;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(SymmetricKeyManager symmetricKeyManager, Result.ResultListener resultListener, String str, String str2) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.SymmetricKeyManager$3, reason: invalid class name */
    class AnonymousClass3 implements Result.ResultListener {
        final /* synthetic */ SymmetricKeyManager this$0;
        final /* synthetic */ String val$PIN;
        final /* synthetic */ String val$cachedDEK;
        final /* synthetic */ String val$clientID;
        final /* synthetic */ String val$dekID;
        final /* synthetic */ int val$mode;
        final /* synthetic */ int val$padding;
        final /* synthetic */ byte[] val$plainBytes;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(SymmetricKeyManager symmetricKeyManager, String str, String str2, String str3, String str4, String str5, int i, int i2, byte[] bArr, Result.ResultListener resultListener) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.SymmetricKeyManager$4, reason: invalid class name */
    class AnonymousClass4 implements Result.ResultListener {
        final /* synthetic */ SymmetricKeyManager this$0;
        final /* synthetic */ String val$PIN;
        final /* synthetic */ byte[] val$cipherBytes;
        final /* synthetic */ String val$clientID;
        final /* synthetic */ String val$dekID;
        final /* synthetic */ int val$mode;
        final /* synthetic */ int val$padding;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(SymmetricKeyManager symmetricKeyManager, String str, String str2, String str3, String str4, int i, int i2, byte[] bArr, Result.ResultListener resultListener) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.SymmetricKeyManager$5, reason: invalid class name */
    class AnonymousClass5 implements Result.ResultListener {
        final /* synthetic */ SymmetricKeyManager this$0;
        final /* synthetic */ String val$PIN;
        final /* synthetic */ String val$clientID;
        final /* synthetic */ String val$dekID;
        final /* synthetic */ String val$hashAlg;
        final /* synthetic */ byte[] val$plainBytes;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(SymmetricKeyManager symmetricKeyManager, String str, String str2, String str3, String str4, String str5, byte[] bArr, Result.ResultListener resultListener) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public SymmetricKeyManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IMSSymmKeyAction access$000(SymmetricKeyManager symmetricKeyManager) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$100(SymmetricKeyManager symmetricKeyManager, String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ byte[] access$200(SymmetricKeyManager symmetricKeyManager, String str, String str2, int i, int i2, boolean z, String str3, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ byte[] access$300(SymmetricKeyManager symmetricKeyManager, String str, String str2, String str3, String str4, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] doCryptoData(String str, String str2, int i, int i2, boolean z, String str3, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] doHmacData(String str, String str2, String str3, String str4, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result getSymmKey(String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Result decryptData(String str, String str2, String str3, String str4, int i, int i2, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void decryptData(String str, String str2, String str3, String str4, int i, int i2, byte[] bArr, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result encryptData(String str, String str2, String str3, String str4, int i, int i2, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void encryptData(String str, String str2, String str3, String str4, int i, int i2, byte[] bArr, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result genSymmKey(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void genSymmKey(String str, String str2, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result getDEKID(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void getDEKID(String str, String str2, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result hmacData(String str, String str2, String str3, String str4, String str5, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void hmacData(String str, String str2, String str3, String str4, String str5, byte[] bArr, Result.ResultListener resultListener) {
    }
}
