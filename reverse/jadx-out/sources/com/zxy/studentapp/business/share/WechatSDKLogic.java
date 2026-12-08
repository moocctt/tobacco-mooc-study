package com.zxy.studentapp.business.share;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.sdk.openapi.IWXAPI;
import org.apache.cordova.CallbackContext;
import org.apache.cordova.CordovaArgs;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class WechatSDKLogic {
    private Context context;
    protected CallbackContext currentCallbackContext;
    private IWXAPI wxAPI;

    public static class SinglonHolder {
        private static final WechatSDKLogic sdkLogic = new WechatSDKLogic(null);

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ WechatSDKLogic access$100() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private WechatSDKLogic() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ WechatSDKLogic(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    private String buildTransaction() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static WechatSDKLogic getInstance(Context context) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private WechatSDKLogic initAPI(Context context) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void sendNoResultPluginResult(CallbackContext callbackContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x00c4
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected com.tencent.mm.sdk.modelmsg.WXMediaMessage buildSharingMessage(org.json.JSONObject r6) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.buildSharingMessage(org.json.JSONObject):com.tencent.mm.sdk.modelmsg.WXMediaMessage");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean execute(String action, CordovaArgs args, CallbackContext callbackContext) throws JSONException {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:5:0x0077
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected android.graphics.Bitmap getBitmap(org.json.JSONObject r10, java.lang.String r11, int r12) {
        /*
            r9 = this;
            r0 = 0
            return r0
        L72:
        L77:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.getBitmap(org.json.JSONObject, java.lang.String, int):android.graphics.Bitmap");
    }

    /* JADX WARN: Invalid debug info offset */
    public CallbackContext getCurrentCallbackContext() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:6:0x00dc
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    protected java.io.InputStream getFileInputStream(java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.getFileInputStream(java.lang.String):java.io.InputStream");
    }

    /* JADX WARN: Invalid debug info offset */
    protected Bitmap getThumbnail(JSONObject message, String key) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IWXAPI getWxAPI() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isInstalled(CallbackContext callbackContext) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public /* synthetic */ void lambda$share$0$WechatSDKLogic(com.tencent.mm.sdk.modelmsg.SendMessageToWX.Req r4, org.json.JSONObject r5, org.apache.cordova.CallbackContext r6, com.tencent.mm.sdk.openapi.IWXAPI r7) {
        /*
            r3 = this;
            return
        La:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.lambda$share$0$WechatSDKLogic(com.tencent.mm.sdk.modelmsg.SendMessageToWX$Req, org.json.JSONObject, org.apache.cordova.CallbackContext, com.tencent.mm.sdk.openapi.IWXAPI):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected boolean sendAuthRequest(org.apache.cordova.CordovaArgs r6, org.apache.cordova.CallbackContext r7) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L18:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.sendAuthRequest(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected boolean sendPaymentRequest(org.apache.cordova.CordovaArgs r10, org.apache.cordova.CallbackContext r11) {
        /*
            r9 = this;
            r0 = 0
            return r0
        L79:
        L85:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.sendPaymentRequest(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0010
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected boolean share(org.apache.cordova.CordovaArgs r9, org.apache.cordova.CallbackContext r10) throws org.json.JSONException {
        /*
            r8 = this;
            r0 = 0
            return r0
        L54:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.WechatSDKLogic.share(org.apache.cordova.CordovaArgs, org.apache.cordova.CallbackContext):boolean");
    }
}
