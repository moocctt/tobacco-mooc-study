package com.zxy.studentapp.business.video;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.zxy.video.ijkvideo.VideoPlayerIJK;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AudioFocusManager implements AudioManager.OnAudioFocusChangeListener {
    Context context;
    private boolean isPausedByFocusLossTransient;
    private AudioAttributes mAudioAttributes;
    private AudioManager mAudioManager;
    private AudioFocusRequest mFocusRequest;
    private int mVolumeWhenFocusLossTransientCanDuck;
    private VideoPlayerIJK videoPlayerIJK;

    /* JADX WARN: Invalid debug info offset */
    public AudioFocusManager(Context context, VideoPlayerIJK videoPlayerIJK) {
    }

    private void forceStop() {
    }

    private boolean willPlay() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void abandonAudioFocus() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int focusChange) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean requestAudioFocus() {
        return false;
    }
}
