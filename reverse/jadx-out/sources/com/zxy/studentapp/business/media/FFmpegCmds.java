package com.zxy.studentapp.business.media;

import VideoHandle.OnEditorListener;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class FFmpegCmds {

    /* JADX INFO: renamed from: com.zxy.studentapp.business.media.FFmpegCmds$1, reason: invalid class name */
    static class AnonymousClass1 implements OnEditorListener {
        final /* synthetic */ CmdCallback val$cmdCallback;
        final /* synthetic */ Activity val$context;
        final /* synthetic */ PopupWindow val$loading;
        final /* synthetic */ String val$newFilepath;

        /* JADX INFO: renamed from: com.zxy.studentapp.business.media.FFmpegCmds$1$1, reason: invalid class name and collision with other inner class name */
        class RunnableC01211 implements Runnable {
            final /* synthetic */ AnonymousClass1 this$0;

            /* JADX WARN: Invalid debug info offset */
            RunnableC01211(final AnonymousClass1 this$0) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* JADX INFO: renamed from: com.zxy.studentapp.business.media.FFmpegCmds$1$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ AnonymousClass1 this$0;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass2(final AnonymousClass1 this$0) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final Activity val$cmdCallback, final PopupWindow val$newFilepath, final String val$loading, final CmdCallback val$context) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // VideoHandle.OnEditorListener
        public void onFailure() {
        }

        @Override // VideoHandle.OnEditorListener
        public void onProgress(float v) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // VideoHandle.OnEditorListener
        public void onSuccess() {
        }
    }

    interface CmdCallback {
        void callback();
    }

    /* JADX WARN: Invalid debug info offset */
    public static void transOption(Activity context, View archor, String path, CmdCallback cmdCallback) {
    }
}
