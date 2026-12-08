package com.zxy.studentapp.business.asr;

import android.app.Activity;
import android.content.Context;
import com.baidu.speech.EventManager;
import com.baidu.speech.EventManagerFactory;
import com.baidu.speech.asr.SpeechConstant;
import com.zhixueyun.commonlib.utils.PhoneUtils;
import com.zxy.studentapp.business.asr.bean.JsResultBean;
import com.zxy.studentapp.business.asr.impl.AsrCallBack;
import com.zxy.studentapp.business.asr.impl.AsrEventImpl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AsrManager {
    private AsrCallBack asrCallBack;
    private AsrEventImpl eventListener;
    private EventManager eventManager;

    private AsrManager() {
        this.eventManager = null;
    }

    public void onPartialResult(String s) {
        AsrCallBack asrCallBack = this.asrCallBack;
        if (asrCallBack != null) {
            asrCallBack.partialResultCallBack(s);
        }
    }

    private static class SingletonHolder {
        private static final AsrManager asrManager = new AsrManager();

        private SingletonHolder() {
        }
    }

    public static final AsrManager getInstance(Context context) {
        SingletonHolder.asrManager.initEventManager(context);
        return SingletonHolder.asrManager;
    }

    public void initEventManager(Context context) {
        if (this.eventManager == null) {
            this.eventManager = EventManagerFactory.create(context, JsResultBean.ASR_TYPE);
            AsrEventImpl asrEventImpl = new AsrEventImpl(this);
            this.eventListener = asrEventImpl;
            this.eventManager.registerListener(asrEventImpl);
        }
    }

    public void start(Activity context) {
        this.eventManager.send(SpeechConstant.ASR_START, "{}", null, 0, 0);
        PhoneUtils.checkAudioPermission(context);
    }

    public void onFinalResult(String result) {
        AsrCallBack asrCallBack = this.asrCallBack;
        if (asrCallBack != null) {
            asrCallBack.finalResultCallBack(result);
        }
    }

    public void setCallback(AsrCallBack asrCallBack) {
        this.asrCallBack = asrCallBack;
    }

    public void stop() {
        this.eventManager.send(SpeechConstant.ASR_STOP, null, null, 0, 0);
    }

    public void cancel() {
        this.eventManager.send("asr.cancel", null, null, 0, 0);
    }

    public void release() {
        cancel();
        this.eventManager.unregisterListener(this.eventListener);
        this.asrCallBack = null;
    }
}
