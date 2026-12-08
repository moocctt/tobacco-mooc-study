package com.zxy.video.ijkvideo;

import android.view.SurfaceHolder;
import com.zxy.video.ZXYVideoPlayer;
import com.zxy.video.bean.VideoSize;
import com.zxy.video.impl.VideoModule;
import tv.danmaku.ijk.media.player.IMediaPlayer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class IJKVideoModule implements VideoModule {
    private IJKPlayerListener ijkPlayerListener;
    private String initSpeed;
    private IMediaPlayer mMediaPlayer;
    private String mPath;
    private String[] speedDatas;
    private VideoSize videoSize;

    /* JADX WARN: Invalid debug info offset */
    public IJKVideoModule(ZXYVideoPlayer zxyVideoPlayer) {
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
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.impl.VideoModule
    public void load(android.view.SurfaceView r3) {
        /*
            r2 = this;
            return
        L19:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.ijkvideo.IJKVideoModule.load(android.view.SurfaceView):void");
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
    public void setCurrentPath(String mPath) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.impl.VideoModule
    public void setDisplay(SurfaceHolder holder) {
    }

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

    @Override // com.zxy.video.impl.VideoModule
    public void zoomScreen(boolean magnify) {
    }
}
