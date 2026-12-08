package com.zxy.studentapp.business.asr.impl;

import com.baidu.speech.EventListener;
import com.zxy.studentapp.business.asr.WakeUpManager;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class WPEventImpl implements EventListener {
    private WakeUpManager wakeUpManager;

    /* JADX WARN: Invalid debug info offset */
    public WPEventImpl(WakeUpManager wakeUpManager) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.baidu.speech.EventListener
    public void onEvent(String name, String params, byte[] data, int offset, int length) {
    }
}
