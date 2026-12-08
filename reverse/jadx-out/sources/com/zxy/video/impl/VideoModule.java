package com.zxy.video.impl;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.zxy.video.bean.VideoSize;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface VideoModule {
    long getCurrentPosition();

    long getDuration();

    VideoSize getVideoSize();

    float getVolume();

    boolean isPlaying();

    void load(SurfaceView surfaceView);

    void pause();

    boolean playerIdinited();

    void release();

    void reset();

    void seekTo(long cur);

    void setCurrentPath(String path);

    void setDisplay(SurfaceHolder holder);

    void setReferer(String referer);

    void setVideoSpeed(String initSpeed);

    void setVideoSpeedPlay(String initSpeed);

    void setVolume(float left, float right);

    void start();

    void stop();

    void zoomScreen(boolean magnify);
}
