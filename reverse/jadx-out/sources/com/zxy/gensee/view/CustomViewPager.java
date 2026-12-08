package com.zxy.gensee.view;

import android.content.Context;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.MotionEvent;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class CustomViewPager extends ViewPager {
    private boolean enabled;

    /* JADX WARN: Invalid debug info offset */
    public CustomViewPager(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.support.v4.view.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.support.v4.view.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setPagingEnabled(boolean enabled) {
    }
}
