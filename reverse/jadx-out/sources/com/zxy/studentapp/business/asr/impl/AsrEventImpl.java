package com.zxy.studentapp.business.asr.impl;

import com.baidu.speech.EventListener;
import com.baidu.speech.asr.SpeechConstant;
import com.zhixueyun.commonlib.utils.GsonInstance;
import com.zxy.studentapp.business.asr.AsrManager;
import com.zxy.studentapp.business.asr.bean.AsrResultBean;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AsrEventImpl implements EventListener {
    private static String TAG = "ASREventImpl";
    private AsrManager asrManager;
    private String finalResult = "";

    public AsrEventImpl(AsrManager asrManager) {
        this.asrManager = asrManager;
    }

    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_LOADED) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_UNLOADED) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_READY) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_BEGIN) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_END)) {
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_PARTIAL)) {
            AsrResultBean asrResultBean = (AsrResultBean) GsonInstance.getIntance().fromJson(params, AsrResultBean.class);
            if ("final_result".equals(asrResultBean.getResult_type())) {
                this.asrManager.onFinalResult(asrResultBean.getOrigin_result().getResult().getWord().get(0));
            }
            if ("partial_result".equals(asrResultBean.getResult_type())) {
                this.asrManager.onPartialResult(asrResultBean.getOrigin_result().getResult().getWord().get(0));
                return;
            }
            return;
        }
        if (name.equals(SpeechConstant.CALLBACK_EVENT_ASR_FINISH) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_LONG_SPEECH) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_EXIT) || name.equals(SpeechConstant.CALLBACK_EVENT_ASR_VOLUME)) {
            return;
        }
        name.equals(SpeechConstant.CALLBACK_EVENT_ASR_AUDIO);
    }
}
