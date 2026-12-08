package com.zxy.video.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.widget.RelativeLayout;
import com.zxy.video.impl.TouchListenerImpl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class TouchViews extends RelativeLayout implements ScaleGestureDetector.OnScaleGestureListener, GestureDetector.OnGestureListener, GestureDetector.OnDoubleTapListener {
    private static final int COUNT_MAX = 5;
    private static final String TAG = "TouchViews";
    private static final String TAG_EVENT = "TouchViewEvent";
    private GestureDetector gestureDetector;
    private float lastFactor;
    private float lastOffseX;
    private float lastOffseY;
    private TouchListenerImpl listener;
    private int lrc;
    private boolean lrcFlag;
    private boolean quitseek;
    private boolean scaleFlage;
    private ScaleGestureDetector scaleGestureDetector;
    private int udc;
    private boolean udcFlag;

    /* JADX WARN: Invalid debug info offset */
    public TouchViews(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public TouchViews(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public TouchViews(Context context, AttributeSet attrs, int defStyleAttr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void clearCountindData() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void leftrigthCounting() {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updownCounting() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTap(MotionEvent e) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onDoubleTapEvent(MotionEvent e) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent e) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector detector) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector detector) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector detector) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent e) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setListener(TouchListenerImpl listener) {
    }
}
