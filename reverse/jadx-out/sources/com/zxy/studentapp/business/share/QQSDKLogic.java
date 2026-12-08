package com.zxy.studentapp.business.share;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.cordova.utils.QQSDKPlugin;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import java.io.File;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.PluginResult;
import org.json.JSONException;
import org.json.JSONObject;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class QQSDKLogic {
    private Activity activity;
    IUiListener addToQQFavoritesListener;
    private CallbackContext currentCallbackContext;
    private boolean isInit;
    IUiListener loginListener;
    private Tencent mTencent;
    IUiListener qZoneShareListener;
    IUiListener qqShareListener;
    private QQSDKPlugin qqsdkPlugin;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.QQSDKLogic$1, reason: invalid class name */
    class AnonymousClass1 implements IUiListener {
        final /* synthetic */ QQSDKLogic this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final QQSDKLogic this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object response) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError e) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.QQSDKLogic$2, reason: invalid class name */
    class AnonymousClass2 implements IUiListener {
        final /* synthetic */ QQSDKLogic this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final QQSDKLogic this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object response) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError e) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.QQSDKLogic$3, reason: invalid class name */
    class AnonymousClass3 implements IUiListener {
        final /* synthetic */ QQSDKLogic this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final QQSDKLogic this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object response) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError e) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.QQSDKLogic$4, reason: invalid class name */
    class AnonymousClass4 implements IUiListener {
        final /* synthetic */ QQSDKLogic this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final QQSDKLogic this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object response) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError e) {
        }
    }

    private static class SinglonHolder {
        private static QQSDKLogic qqsdkLogic = new QQSDKLogic(null);

        /* JADX WARN: Invalid debug info offset */
        private SinglonHolder() {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ QQSDKLogic access$100() {
            return null;
        }
    }

    static {
        C.i(33554553);
    }

    /* JADX WARN: Invalid debug info offset */
    private QQSDKLogic() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ QQSDKLogic(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$200(QQSDKLogic qQSDKLogic, PluginResult pluginResult) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Tencent access$300(QQSDKLogic qQSDKLogic) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ JSONObject access$400(QQSDKLogic qQSDKLogic, String str, String str2, long j) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean checkClientInstalled(CallbackContext callbackContext) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private Bitmap decodeBase64ToBitmap(String Base64String) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.lang.String getAppName() {
        /*
            r3 = this;
            r0 = 0
            return r0
        L12:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.getAppName():java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    public static Bitmap getBitmapFromURL(String src) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static QQSDKLogic getInstance(Activity activity, QQSDKPlugin qqsdkPlugin) {
        return null;
    }

    private native File getOutputMediaFile();

    /* JADX WARN: Invalid debug info offset */
    private boolean isBase64(String image) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean logout(CallbackContext callbackContext) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x002a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private org.json.JSONObject makeJson(java.lang.String r3, java.lang.String r4, long r5) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L30:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.makeJson(java.lang.String, java.lang.String, long):org.json.JSONObject");
    }

    /* JADX WARN: Invalid debug info offset */
    private String processImage(String image) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.lang.String saveBitmapToFile(android.graphics.Bitmap r5) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L18:
        L34:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.saveBitmapToFile(android.graphics.Bitmap):java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    private void sendPluginResult(PluginResult pluginResult) {
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean ssoLogin(CallbackContext callbackContext) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean execute(String action, final CordovaArgs args, final CallbackContext callbackContext) throws JSONException {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public QQSDKLogic initAPI(Activity activity, QQSDKPlugin qqsdkPlugin) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void initOpenidAndToken(JSONObject jsonObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareAudio$10$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareAudio$11$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareAudio$9$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareImage$3$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareImage$4$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareImage$5$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareNews$6$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareNews$7$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareNews$8$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareText$1$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$shareText$2$QQSDKLogic(final Bundle params) {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$ssoLogin$0$QQSDKLogic() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
    }

    public native void onDestroy();

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0012
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean shareAudio(org.apache.cordova.CordovaArgs r17, org.apache.cordova.CallbackContext r18) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.shareAudio(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean shareImage(org.apache.cordova.CordovaArgs r12, org.apache.cordova.CallbackContext r13) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.shareImage(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean shareNews(org.apache.cordova.CordovaArgs r14, org.apache.cordova.CallbackContext r15) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.shareNews(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean shareText(org.apache.cordova.CordovaArgs r7, org.apache.cordova.CallbackContext r8) {
        /*
            r6 = this;
            r0 = 0
            return r0
        L87:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.QQSDKLogic.shareText(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }
}
