package com.zxy.studentapp.business.asr;

import android.app.Activity;
import com.cordova.utils.BasePlugin;
import com.zhixueyun.commonlib.utils.GsonInstance;
import com.zxy.studentapp.MainActivity;
import com.zxy.studentapp.ZXYApplication;
import com.zxy.studentapp.business.asr.bean.JsResultBean;
import com.zxy.studentapp.business.asr.impl.AsrCallBack;
import com.zxy.studentapp.business.asr.impl.WakeUpCallBack;
import org.apache.cordova.CordovaArgs;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VoiceAsController {
    private Activity activity;

    static {
        C.i(33554549);
    }

    static /* synthetic */ void lambda$null$0() {
    }

    public native void onDestroy();

    public VoiceAsController(final Activity activity, final BasePlugin basePlugin) {
        this.activity = activity;
        AsrManager.getInstance(activity).setCallback(new AsrCallBack() { // from class: com.zxy.studentapp.business.asr.VoiceAsController.1
            @Override // com.zxy.studentapp.business.asr.impl.AsrCallBack
            public void finalResultCallBack(String s) {
                basePlugin.sendMessageToJS(GsonInstance.getIntance().toJson(new JsResultBean.Builder().setType(JsResultBean.ASR_TYPE).setCode("0").setContent(s).Build()));
            }

            @Override // com.zxy.studentapp.business.asr.impl.AsrCallBack
            public void partialResultCallBack(String s) {
                basePlugin.sendMessageToJS(GsonInstance.getIntance().toJson(new JsResultBean.Builder().setType(JsResultBean.ASR_TYPE).setCode("1").setContent(s).Build()));
            }
        });
        WakeUpManager.getInstance(activity).setCallBack(new WakeUpCallBack() { // from class: com.zxy.studentapp.business.asr.-$$Lambda$VoiceAsController$ROd3IH8EQ3THP8QpzOpJ97JUiaY
            @Override // com.zxy.studentapp.business.asr.impl.WakeUpCallBack
            public final void sucCallBack() {
                VoiceAsController.lambda$new$2(activity, basePlugin);
            }
        });
    }

    static /* synthetic */ void lambda$new$2(final Activity activity, final BasePlugin basePlugin) {
        final Activity currentActivity = ((ZXYApplication) activity.getApplication()).getCurrentActivity();
        if (currentActivity != null && !(currentActivity instanceof MainActivity)) {
            currentActivity.runOnUiThread(new Runnable(currentActivity, activity) { // from class: com.zxy.studentapp.business.asr.-$$Lambda$VoiceAsController$f6i_jQ-l_YtJmW9rQOZGYJD70ck
                public final /* synthetic */ Activity f$0;
                public final /* synthetic */ Activity f$1;

                /* JADX WARN: Invalid debug info offset */
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        } else {
            basePlugin.sendMessageToJS(GsonInstance.getIntance().toJson(new JsResultBean.Builder().setType(JsResultBean.WP_TYPE).setCode("0").setContent("0").Build()));
        }
    }

    public void startAsr(CordovaArgs cordovaArgs) {
        AsrManager.getInstance(this.activity).start(this.activity);
    }

    public void stopAsr(CordovaArgs cordovaArgs) {
        AsrManager.getInstance(this.activity).stop();
    }

    public void startWakeup(CordovaArgs cordovaArgs) {
        WakeUpManager.getInstance(this.activity).start(this.activity);
    }

    public void stopWakeup(CordovaArgs cordovaArgs) {
        WakeUpManager.getInstance(this.activity).stop();
    }
}
