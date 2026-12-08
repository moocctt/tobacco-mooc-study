package com.zxy.studentapp.common.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ViewReplacer {
    private ViewGroup.LayoutParams frameLayoutParams;
    private View mViewObserved;
    private int usableHeightPrevious;

    /* JADX INFO: renamed from: com.zxy.studentapp.common.utils.ViewReplacer$1, reason: invalid class name */
    class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ ViewReplacer this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final ViewReplacer this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private ViewReplacer(View viewObserving) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$000(ViewReplacer viewReplacer) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$100(ViewReplacer viewReplacer, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void assistActivity(View viewObserving) {
    }

    /* JADX WARN: Invalid debug info offset */
    private int computeUsableHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private void resetLayoutByUsableHeight(int usableHeightNow) {
    }
}
