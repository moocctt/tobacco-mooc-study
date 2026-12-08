package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class GroupSignManager {
    byte[] A_out_x;
    byte[] A_out_y;
    byte[] A_x;
    byte[] A_y;
    byte[] B_out_x;
    byte[] B_out_y;
    byte[] B_x;
    byte[] B_y;
    byte[] C1_x;
    byte[] C1_y;
    byte[] C2_x;
    byte[] C2_y;
    byte[] C3_x;
    byte[] C3_y;
    byte[] C_out_x;
    byte[] C_out_y;
    byte[] C_x;
    byte[] C_y;
    byte[] D_out_x;
    byte[] D_out_y;
    byte[] D_x;
    byte[] D_y;
    byte[] F_x;
    byte[] F_y;
    byte[] J_x;
    byte[] J_y;
    byte[] K_x;
    byte[] K_y;
    byte[] P1_x;
    byte[] P1_y;
    byte[] P2_x;
    byte[] P2_y;
    byte[] PK_X_x;
    byte[] PK_X_y;
    byte[] PK_Y_x;
    byte[] PK_Y_y;
    byte[] a;
    byte[] b;
    byte[] c;
    byte[] c1;
    Context context;
    long[] handleArray;
    private Result latestResult;
    byte[] opk_Q_x;
    byte[] opk_Q_y;
    byte[] opk_V_x;
    byte[] opk_V_y;
    byte[] opk_W_x;
    byte[] opk_W_y;
    byte[] opk_alpha;
    byte[] opk_beta;
    byte[] p;
    byte[] prikey_f;
    byte[] publish_x;
    byte[] publish_y;
    byte[] q;
    String random;
    byte[] s;
    byte[] s1;
    byte[] t;
    byte[] v;
    byte[] w;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.GroupSignManager$1, reason: invalid class name */
    class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ GroupSignManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(GroupSignManager groupSignManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.GroupSignManager$2, reason: invalid class name */
    class AnonymousClass2 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ GroupSignManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(GroupSignManager groupSignManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.GroupSignManager$3, reason: invalid class name */
    class AnonymousClass3 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ GroupSignManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(GroupSignManager groupSignManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.GroupSignManager$4, reason: invalid class name */
    class AnonymousClass4 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ GroupSignManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(GroupSignManager groupSignManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.GroupSignManager$5, reason: invalid class name */
    class AnonymousClass5 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ GroupSignManager this$0;
        final /* synthetic */ String val$groupId;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(GroupSignManager groupSignManager, Result.ResultListener resultListener, String str) {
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
    public GroupSignManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$000(GroupSignManager groupSignManager, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$100(GroupSignManager groupSignManager, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$200(GroupSignManager groupSignManager, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$300(GroupSignManager groupSignManager, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Result access$400(GroupSignManager groupSignManager, String str, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> createGroupBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result createGroupFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> deleteGroupBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result deleteGroupFinal(String str, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> getGroupInfoBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result getGroupInfoFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> openGroupSignatureBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result openGroupSignatureFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void parseGroupInfo(JSONObject jSONObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x01ca
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.util.Map<java.lang.String, java.lang.String> publishMemberEndBegin(java.lang.String r25, java.lang.String r26) {
        /*
            Method dump skipped, instruction units count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.GroupSignManager.publishMemberEndBegin(java.lang.String, java.lang.String):java.util.Map");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0024
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.mobile.android.result.Result publishMemberEndFinal(org.json.JSONObject r22) {
        /*
            Method dump skipped, instruction units count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.GroupSignManager.publishMemberEndFinal(org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> publishMemberStartBegin(String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.mobile.android.result.Result publishMemberStartFinal(java.lang.String r5, org.json.JSONObject r6) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.GroupSignManager.publishMemberStartFinal(java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] retrieveByteArray(Context context, String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private long retrieveLong(Context context, String str, String str2) {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    private String retrieveString(Context context, String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void storeByteArray(Context context, String str, String str2, String str3) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void storeByteArray(Context context, String str, String str2, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void storeLong(Context context, String str, String str2, long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    private Map<String, String> verifyGroupSignatureBegin(String str, String str2, byte[] bArr, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private Result verifyGroupSignatureFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean changePIN(String str, String str2, String str3, String str4) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected Result checkResponseData(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void createGroup(String str, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void deleteGroup(String str, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getGroupInfo(String str, String str2, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result getLatestResult() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x03dc
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void groupSignature(java.lang.String r56, byte[] r57, byte[] r58, byte[] r59, java.lang.String r60, java.lang.String r61, cn.com.infosec.mobile.android.result.Result.ResultListener r62) {
        /*
            Method dump skipped, instruction units count: 1562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.GroupSignManager.groupSignature(java.lang.String, byte[], byte[], byte[], java.lang.String, java.lang.String, cn.com.infosec.mobile.android.result.Result$ResultListener):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void openGroupSignature(String str, String str2, String str3, String str4, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Result publishMember(String str, String str2, String str3, String str4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLatestResult(Result result) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void verifyGroupSignature(String str, String str2, byte[] bArr, byte[] bArr2, Result.ResultListener resultListener) {
    }
}
