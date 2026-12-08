package com.zxy.studentapp.business.media;

import java.util.HashMap;
import okhttp3.MediaType;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VideoUploader extends Uploader {
    private boolean ableUpload;
    private ImgUploader imgUploader;

    /* JADX WARN: Invalid debug info offset */
    public VideoUploader(CordovaInterface cordovaInterface, String imgUrl, MediaController controller, boolean ableUpload) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.media.Uploader
    protected HashMap getParams() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.media.Uploader
    protected MediaType getType() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.media.Uploader
    protected boolean judgeAction() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$judgeAction$0$VideoUploader() {
    }

    /* JADX WARN: Invalid debug info offset */
    public /* synthetic */ void lambda$nextAction$1$VideoUploader(String path) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.media.Uploader
    protected void nextAction() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setImgUploader(ImgUploader imgUploader) {
    }
}
