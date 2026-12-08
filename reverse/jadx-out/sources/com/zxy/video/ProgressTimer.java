package com.zxy.video;

import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ProgressTimer {
    private Timer mTimer;
    private ProgressTask progressTask;
    private ZXYVideoPlayer zxyVideoPlayer;

    class ProgressTask extends TimerTask {
        final /* synthetic */ ProgressTimer this$0;

        /* JADX WARN: Invalid debug info offset */
        ProgressTask(final ProgressTimer this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        public /* synthetic */ void lambda$run$0$ProgressTimer$ProgressTask() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public ProgressTimer(ZXYVideoPlayer zxyVideoPlayer) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ZXYVideoPlayer access$000(ProgressTimer progressTimer) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void start() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void stop() {
    }
}
