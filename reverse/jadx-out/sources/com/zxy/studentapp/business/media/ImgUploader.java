package com.zxy.studentapp.business.media;

import java.util.HashMap;
import okhttp3.MediaType;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ImgUploader extends Uploader {
    /* JADX WARN: Invalid debug info offset */
    public ImgUploader(CordovaInterface cordovaInterface, String imgUrl, MediaController controller) {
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

    @Override // com.zxy.studentapp.business.media.Uploader
    protected boolean judgeAction() {
        return true;
    }

    @Override // com.zxy.studentapp.business.media.Uploader
    protected void nextAction() {
    }
}
