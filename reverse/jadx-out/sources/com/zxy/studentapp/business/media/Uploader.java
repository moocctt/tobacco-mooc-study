package com.zxy.studentapp.business.media;

import android.os.Handler;
import com.zxy.studentapp.common.http.HttpUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import okhttp3.MediaType;
import okhttp3.Response;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class Uploader {
    private ArrayList<String> MediaList;
    private MediaController controller;
    protected CordovaInterface cordovaInterface;
    private final Handler jsHander;
    private String mediaUrl;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.media.Uploader$1, reason: invalid class name */
    class AnonymousClass1 implements HttpUtils.HttpCallback {
        final /* synthetic */ Uploader this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final Uploader this$0) {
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

    class UploadHandler extends Handler {
        ArrayList<String> resList;
        final /* synthetic */ Uploader this$0;

        /* JADX WARN: Invalid debug info offset */
        public UploadHandler(final Uploader this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0011
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // android.os.Handler
        public void handleMessage(android.os.Message r4) {
            /*
                r3 = this;
                return
            L24:
            */
            throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.media.Uploader.UploadHandler.handleMessage(android.os.Message):void");
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public Uploader(CordovaInterface cordovaInterface, String imgUrl, MediaController controller) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Handler access$000(Uploader uploader) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ MediaController access$100(Uploader uploader) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ArrayList access$200(Uploader uploader) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$300(Uploader uploader, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void startUp(String file) {
    }

    protected abstract HashMap getParams();

    protected abstract MediaType getType();

    protected abstract boolean judgeAction();

    protected abstract void nextAction();

    /* JADX WARN: Invalid debug info offset */
    public void upload(String path) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void upload(final ArrayList<String> lists) {
    }
}
