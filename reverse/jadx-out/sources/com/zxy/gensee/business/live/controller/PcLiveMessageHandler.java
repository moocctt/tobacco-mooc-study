package com.zxy.gensee.business.live.controller;

import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class PcLiveMessageHandler {
    public static final String LIVE_ALL_CHAT_JINYAN = "14";
    public static final String LIVE_ALL_QA_JINYAN = "15";
    public static final String LIVE_BACK = "5";
    public static final String LIVE_CANCEL_QA = "8";
    public static final String LIVE_CANCEL_VOD = "11";
    public static final String LIVE_CHAT = "3";
    public static final String LIVE_CHAT_JINYAN = "12";
    public static final String LIVE_COLLECT = "7";
    public static final String LIVE_DETAIL = "1";
    public static final String LIVE_INPUT = "9";
    public static final String LIVE_JS_TOAST = "10";
    public static final String LIVE_QA = "4";
    public static final String LIVE_QA_JINYAN = "13";
    public static final String LIVE_SHARE = "6";
    public static final String LIVE_TIP = "0";
    LiveGenseeMessagerInter mLivePlugin;
    Map<String, Object> msgMap;

    private static class Holder {
        private static PcLiveMessageHandler pcLiveMessageHandler = new PcLiveMessageHandler(null);

        /* JADX WARN: Invalid debug info offset */
        private Holder() {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ PcLiveMessageHandler access$100() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private PcLiveMessageHandler() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ PcLiveMessageHandler(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static PcLiveMessageHandler getInstance() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public synchronized void sendChatMsgToJs(com.gensee.routine.UserInfo r3, java.lang.String r4, java.lang.String r5, long r6) {
        /*
            r2 = this;
            return
        L34:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.controller.PcLiveMessageHandler.sendChatMsgToJs(com.gensee.routine.UserInfo, java.lang.String, java.lang.String, long):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void sendMsgToJs(java.lang.String r2, java.lang.Object r3) {
        /*
            r1 = this;
            return
        L8:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.gensee.business.live.controller.PcLiveMessageHandler.sendMsgToJs(java.lang.String, java.lang.Object):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void setLivePlugin(LiveGenseeMessagerInter livePlugin) {
    }
}
