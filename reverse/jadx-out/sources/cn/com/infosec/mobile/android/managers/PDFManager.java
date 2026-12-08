package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import android.graphics.Rect;
import cn.com.infosec.mobile.android.IMSPDFAction;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PDFManager {
    private IMSPDFAction imsPDFAction;
    private SignManager signManager;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$1, reason: invalid class name */
    class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(PDFManager pDFManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$2, reason: invalid class name */
    class AnonymousClass2 implements Result.ResultListener {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ String val$companyName;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$sealerPlain;
        final /* synthetic */ int val$sealerType;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(PDFManager pDFManager, Result.ResultListener resultListener, String str, String str2, int i, String str3) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$3, reason: invalid class name */
    class AnonymousClass3 implements Result.ResultListener {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ String val$companyName;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$sealerPlain;
        final /* synthetic */ int val$sealerType;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(PDFManager pDFManager, Result.ResultListener resultListener, String str, String str2, int i, String str3) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$4, reason: invalid class name */
    class AnonymousClass4 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(PDFManager pDFManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$5, reason: invalid class name */
    class AnonymousClass5 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(PDFManager pDFManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$6, reason: invalid class name */
    class AnonymousClass6 implements Result.ResultListener {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ String val$PIN;
        final /* synthetic */ String val$fileHash;
        final /* synthetic */ int val$pageNumber;
        final /* synthetic */ String val$random;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ Rect val$sealerRegion;
        final /* synthetic */ int val$sealerType;
        final /* synthetic */ String val$signReason;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass6(PDFManager pDFManager, Result.ResultListener resultListener, String str, String str2, int i, String str3, String str4, int i2, Rect rect, String str5) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.result.Result.ResultListener
        public void handleResult(Result result) {
        }
    }

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.PDFManager$7, reason: invalid class name */
    class AnonymousClass7 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ PDFManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass7(PDFManager pDFManager, Result.ResultListener resultListener) {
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
    public PDFManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IMSPDFAction access$000(PDFManager pDFManager) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$100(PDFManager pDFManager, String str, String str2, String str3, int i, String str4, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$200(PDFManager pDFManager, String str, String str2, int i, String str3, String str4, int i2, Rect rect, String str5) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private Result doPDFDigest(String str, String str2, int i, String str3, String str4, int i2, Rect rect, String str5) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result doPDFcollaborateSign(String str, String str2, String str3, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    private Result doSealerUpload(String str, String str2, String str3, int i, String str4, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result doSignPDF(String str, String str2, String str3, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result downloadPDF(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void downloadPDF(String str, String str2, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result downloadSealer(String str, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void downloadSealer(String str, int i, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result randomFromFile(String str, File file) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void randomFromFile(String str, File file, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public String randomFromQR(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Result registeSealer(String str, String str2, File file, int i, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void registeSealer(String str, String str2, File file, int i, String str3, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result signPDF(String str, String str2, int i, String str3, String str4, int i2, Rect rect, String str5) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void signPDF(String str, String str2, int i, String str3, String str4, int i2, Rect rect, String str5, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result updateSealer(String str, String str2, File file, int i, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void updateSealer(String str, String str2, File file, int i, String str3, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result verifyPDFFile(String str, File file) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void verifyPDFFile(String str, File file, Result.ResultListener resultListener) {
    }
}
