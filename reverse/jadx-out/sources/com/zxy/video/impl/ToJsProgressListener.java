package com.zxy.video.impl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface ToJsProgressListener {
    void fullScreen();

    void onComplete();

    void onPause();

    void onPlay();

    void onPlaying();

    void onPrepare();

    void onProgressCallback(long duration, long cur);

    void onStart();

    void videoBack();

    void videoChangeAudio();
}
