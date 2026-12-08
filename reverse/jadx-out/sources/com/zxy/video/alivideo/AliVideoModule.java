package com.zxy.video.alivideo;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.aliyun.player.AliPlayer;
import com.aliyun.player.bean.InfoBean;
import com.zxy.video.ZXYVideoPlayer;
import com.zxy.video.bean.VideoSize;
import com.zxy.video.impl.VideoModule;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AliVideoModule implements VideoModule {
    private static final int ACCURATE = 300000;
    private AliPlayer aliPlayer;
    private final AliyunPlayerListener aliyunPlayerListener;
    private long currentPostion;
    private int[] infodata;
    private String initSpeed;
    private boolean isComplete;
    private boolean isPlaying;
    private Context mContext;
    private String mPath;
    private String mReferer;
    private int playCount;
    private VideoSize videoSize;
    private ZXYVideoPlayer zxyVideoPlayer;

    /* JADX WARN: Invalid debug info offset */
    public AliVideoModule(ZXYVideoPlayer zxyVideoPlayer, Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void createPlayer() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public long getCurrentPosition() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public long getDuration() {
        return 0L;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public VideoSize getVideoSize() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public float getVolume() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public boolean isPlaying() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public synchronized void judgeIsPlaying(com.aliyun.player.bean.InfoBean r3) {
        /*
            r2 = this;
            return
        L1d:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.alivideo.AliVideoModule.judgeIsPlaying(com.aliyun.player.bean.InfoBean):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void load(SurfaceView surfaceView) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onComplete(boolean b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void onInfo(InfoBean infoBean) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void pause() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public boolean playerIdinited() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void seekTo(long cur) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setCurrentPath(String path) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setDisplay(SurfaceHolder holder) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setReferer(String referer) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setVideoSpeed(String initSpeed) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setVideoSpeedPlay(String initSpeed) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setVolume(float left, float right) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void start() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void stop() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void zoomScreen(boolean magnify) {
    }
}
