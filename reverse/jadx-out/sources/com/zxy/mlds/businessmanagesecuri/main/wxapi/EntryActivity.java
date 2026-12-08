package com.zxy.mlds.businessmanagesecuri.main.wxapi;

import android.app.Activity;
import com.tencent.mm.sdk.modelbase.BaseReq;
import com.tencent.mm.sdk.modelbase.BaseResp;
import com.tencent.mm.sdk.openapi.IWXAPIEventHandler;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EntryActivity extends Activity implements IWXAPIEventHandler {
    static {
        C.i(33554542);
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0010
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected void auth(com.tencent.mm.sdk.modelbase.BaseResp r5) {
        /*
            r4 = this;
            return
        L2d:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.mlds.businessmanagesecuri.main.wxapi.EntryActivity.auth(com.tencent.mm.sdk.modelbase.BaseResp):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // android.app.Activity
    public void onCreate(android.os.Bundle r2) {
        /*
            r1 = this;
            return
        L21:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.mlds.businessmanagesecuri.main.wxapi.EntryActivity.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // android.app.Activity
    protected void onNewIntent(android.content.Intent r2) {
        /*
            r1 = this;
            return
        L1f:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.mlds.businessmanagesecuri.main.wxapi.EntryActivity.onNewIntent(android.content.Intent):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.tencent.mm.sdk.openapi.IWXAPIEventHandler
    public void onReq(BaseReq req) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.tencent.mm.sdk.openapi.IWXAPIEventHandler
    public void onResp(BaseResp resp) {
    }

    protected native void startMainActivity();
}
