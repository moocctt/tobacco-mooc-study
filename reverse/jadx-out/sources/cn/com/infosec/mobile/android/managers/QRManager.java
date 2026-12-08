package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import cn.com.infosec.mobile.android.IMSQRAction;
import cn.com.infosec.mobile.android.result.Result;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class QRManager {
    private IMSQRAction imsQRAction;
    private SignManager signManager;
    private TokenManager tokenManager;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.QRManager$1, reason: invalid class name */
    class AnonymousClass1 implements Result.ResultListener {
        final /* synthetic */ QRManager this$0;
        final /* synthetic */ String[] val$parsedQRData;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ int val$type;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(QRManager qRManager, int i, Result.ResultListener resultListener, String str, String[] strArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.QRManager$2, reason: invalid class name */
    class AnonymousClass2 implements Result.ResultListener {
        final /* synthetic */ QRManager this$0;
        final /* synthetic */ String[] val$parsedQRData;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(QRManager qRManager, Result.ResultListener resultListener, String str, String[] strArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public QRManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$000(QRManager qRManager, String str, String[] strArr, String str2, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result doQRLogin(String str, String[] strArr, String str2, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Result qrLoginByCert(String str, String str2, String str3, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void qrLoginByCert(String str, String str2, String str3, int i, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result qrLoginByToken(String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void qrLoginByToken(String str, String str2, String str3, Result.ResultListener resultListener) {
    }
}
