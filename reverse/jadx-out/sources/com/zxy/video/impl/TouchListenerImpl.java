package com.zxy.video.impl;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface TouchListenerImpl {
    void doubleTip();

    void gestureEnd();

    void gestureStart();

    void horizontalScroll(boolean left);

    void horizontalScrollQuit();

    void horizontalScrolled(boolean scrolled);

    void leftLongPress();

    void leftVerticalScroll(boolean up);

    void rightLongPress();

    void rightVerticalScroll(boolean up);

    void zoomScreen(boolean magnify);
}
