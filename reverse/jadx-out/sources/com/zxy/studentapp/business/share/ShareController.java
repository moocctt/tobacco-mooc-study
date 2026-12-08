package com.zxy.studentapp.business.share;

import android.app.Activity;
import android.content.Intent;
import com.zxy.studentapp.common.http.HttpUtils;
import java.io.IOException;
import okhttp3.Response;
import org.apache.cordova.PluginResult;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ShareController implements ShareCallBack {
    private Activity context;
    private UpdateCallback updateCallback;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.ShareController$1, reason: invalid class name */
    class AnonymousClass1 implements HttpUtils.HttpCallback {
        final /* synthetic */ ShareController this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final ShareController this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.share.ShareController$2, reason: invalid class name */
    class AnonymousClass2 implements HttpUtils.HttpCallback {
        final /* synthetic */ ShareController this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final ShareController this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public ShareController(Activity context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Activity access$000(ShareController shareController) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$100(ShareController shareController, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ UpdateCallback access$200(ShareController shareController) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void cancelCollectBusiness() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void collectBusiness() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void dispatchQQzoneShareBusiness(boolean r10) {
        /*
            r9 = this;
            return
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.ShareController.dispatchQQzoneShareBusiness(boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void dispatchWechatFriendsShareBusiness(boolean r10) {
        /*
            r9 = this;
            return
        L5b:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.ShareController.dispatchWechatFriendsShareBusiness(boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void dispatchWechatShareBusiness(boolean r10) {
        /*
            r9 = this;
            return
        L5a:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.ShareController.dispatchWechatShareBusiness(boolean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void updateCollectStatus(String id) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void dispatchCollectBusiness() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void dispatchShareBusiness(int r2) {
        /*
            r1 = this;
            return
        L11:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.share.ShareController.dispatchShareBusiness(int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void dispatchShareFen() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.share.ShareCallBack
    public void handleIsInstalled(PluginResult result, int code) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.share.ShareCallBack
    public void handleShare(PluginResult result, int code) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isCollected() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$dispatchQQzoneShareBusiness$0$ShareController() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$showResult$1$ShareController(final String result) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
    }

    public void onNewIntent(Intent intent) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setUpdateCallback(UpdateCallback updateCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showResult(final String result) {
    }
}
