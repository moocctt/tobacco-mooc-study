package com.zxy.studentapp.business.asr;

import android.app.Activity;
import android.content.Context;
import com.baidu.speech.EventManager;
import com.baidu.speech.EventManagerFactory;
import com.baidu.speech.asr.SpeechConstant;
import com.zhixueyun.commonlib.utils.GsonInstance;
import com.zhixueyun.commonlib.utils.PhoneUtils;
import com.zxy.studentapp.business.asr.bean.JsResultBean;
import com.zxy.studentapp.business.asr.impl.WPEventImpl;
import com.zxy.studentapp.business.asr.impl.WakeUpCallBack;
import com.zxy.studentapp.common.utils.ToastUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class WakeUpManager {
    private Activity activity;
    private WPEventImpl eventListener;
    private EventManager eventManager;
    private WakeUpCallBack wakeUpCallBack;

    private void initInstace(Context context) {
    }

    private WakeUpManager() {
    }

    public void onError(String name, String params) {
        ToastUtils.showInMainThread(name + params, this.activity);
    }

    private static class SingleInstanceHolder {
        private static final WakeUpManager wakeUpManager = new WakeUpManager();

        private SingleInstanceHolder() {
        }
    }

    public static WakeUpManager getInstance(Context context) {
        SingleInstanceHolder.wakeUpManager.initInstace(context);
        return SingleInstanceHolder.wakeUpManager;
    }

    public void start(Activity context) {
        this.activity = context;
        EventManager eventManager = this.eventManager;
        if (eventManager != null) {
            eventManager.unregisterListener(this.eventListener);
        }
        this.eventManager = EventManagerFactory.create(context, JsResultBean.WP_TYPE);
        WPEventImpl wPEventImpl = new WPEventImpl(this);
        this.eventListener = wPEventImpl;
        this.eventManager.registerListener(wPEventImpl);
        HashMap map = new HashMap();
        map.put(SpeechConstant.WP_WORDS_FILE, "assets://WakeUp.bin");
        this.eventManager.send(SpeechConstant.WAKEUP_START, GsonInstance.getIntance().toJson(map), null, 0, 0);
        PhoneUtils.checkAudioPermission(context);
    }

    public void stop() {
        EventManager eventManager = this.eventManager;
        if (eventManager != null) {
            eventManager.send(SpeechConstant.WAKEUP_STOP, null, null, 0, 0);
        }
    }

    public void release() {
        stop();
        EventManager eventManager = this.eventManager;
        if (eventManager != null) {
            eventManager.unregisterListener(this.eventListener);
        }
        this.wakeUpCallBack = null;
    }

    public void setCallBack(WakeUpCallBack wakeUpCallBack) {
        this.wakeUpCallBack = wakeUpCallBack;
    }

    public void wakeupSuc() {
        WakeUpCallBack wakeUpCallBack = this.wakeUpCallBack;
        if (wakeUpCallBack != null) {
            wakeUpCallBack.sucCallBack();
        }
    }
}
