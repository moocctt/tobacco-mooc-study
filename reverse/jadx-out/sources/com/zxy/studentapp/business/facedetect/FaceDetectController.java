package com.zxy.studentapp.business.facedetect;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.baidu.idl.face.platform.LivenessTypeEnum;
import com.cordova.utils.BasePlugin;
import java.util.ArrayList;
import java.util.List;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class FaceDetectController {
    public static List<LivenessTypeEnum> livenessList = new ArrayList();
    private CordovaInterface cordovaInterface;
    private BasePlugin cordovaPlugin;

    /* JADX WARN: Invalid debug info offset */
    public FaceDetectController(BasePlugin faceDetectPlugin, CordovaInterface cordova) {
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean checkoutPermission(Activity activity) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private void setFaceConfig(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void login(CordovaArgs args) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void register(CordovaArgs args) {
    }
}
