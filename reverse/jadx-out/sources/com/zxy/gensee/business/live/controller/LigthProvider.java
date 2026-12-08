package com.zxy.gensee.business.live.controller;

import android.app.Activity;
import android.os.PowerManager;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class LigthProvider {
    PowerManager.WakeLock liveLOCK;
    PowerManager powerManager;

    private static class Hoder {
        private static LigthProvider ligthProvider = new LigthProvider(null);

        /* JADX WARN: Invalid debug info offset */
        private Hoder() {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ LigthProvider access$100() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private LigthProvider() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ LigthProvider(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static LigthProvider getInstance() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void provideLigtht(Activity activity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void releaseLight() {
    }
}
