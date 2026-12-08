package cn.com.infosec.mobile.android.managers;

import android.content.Context;
import cn.com.infosec.mobile.android.IMSOSLoginAction;
import cn.com.infosec.mobile.android.net.NetworkInterface;
import cn.com.infosec.mobile.android.result.Result;
import cn.com.infosec.mobile.android.util.KeyStoreUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OSLoginManager {
    private IMSOSLoginAction imsOSLoginAction;
    private KeyStoreUtil keyStoreUtil;

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.OSLoginManager$1, reason: invalid class name */
    class AnonymousClass1 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ OSLoginManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(OSLoginManager oSLoginManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.OSLoginManager$2, reason: invalid class name */
    class AnonymousClass2 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ OSLoginManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(OSLoginManager oSLoginManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.OSLoginManager$3, reason: invalid class name */
    class AnonymousClass3 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ OSLoginManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(OSLoginManager oSLoginManager, Result.ResultListener resultListener) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.OSLoginManager$4, reason: invalid class name */
    class AnonymousClass4 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ OSLoginManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;
        final /* synthetic */ String val$userName;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(OSLoginManager oSLoginManager, Result.ResultListener resultListener, String str) {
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

    /* JADX INFO: renamed from: cn.com.infosec.mobile.android.managers.OSLoginManager$5, reason: invalid class name */
    class AnonymousClass5 extends NetworkInterface.NetworkCallback<JSONObject> {
        final /* synthetic */ OSLoginManager this$0;
        final /* synthetic */ Result.ResultListener val$resultListener;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(OSLoginManager oSLoginManager, Result.ResultListener resultListener) {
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
    public OSLoginManager(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ IMSOSLoginAction access$000(OSLoginManager oSLoginManager) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result bind(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.OSLoginManager.bind(java.lang.String, java.lang.String, java.lang.String, java.lang.String):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public void bind(String str, String str2, String str3, String str4, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result deviceRegiste(java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.OSLoginManager.deviceRegiste(java.lang.String, java.lang.String, java.lang.String, java.lang.String):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public void deviceRegiste(String str, String str2, String str3, String str4, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result getLoginLog(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.OSLoginManager.getLoginLog(java.lang.String, java.lang.String):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public void getLoginLog(String str, String str2, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result getPCList(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.OSLoginManager.getPCList(java.lang.String):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public void getPCList(String str, Result.ResultListener resultListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result getPushID(java.lang.String r4, java.lang.String r5) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L41:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.managers.OSLoginManager.getPushID(java.lang.String, java.lang.String):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public void getPushID(String str, String str2, Result.ResultListener resultListener) {
    }
}
