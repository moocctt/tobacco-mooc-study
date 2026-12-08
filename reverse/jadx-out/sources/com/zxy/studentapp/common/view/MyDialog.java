package com.zxy.studentapp.common.view;

import android.app.Dialog;
import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.TextView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class MyDialog extends Dialog {
    private static int default_height = 120;
    private static int default_width = 160;
    private DialogDismissImpl dismissImpl;
    private TextView message;

    public interface DialogDismissImpl {
        void dismissControll();
    }

    /* JADX WARN: Invalid debug info offset */
    public MyDialog(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public MyDialog(Context context, int width, int height, int layout, int style) {
    }

    /* JADX WARN: Invalid debug info offset */
    private float getDensity(Context context) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        return false;
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDismissImpl(DialogDismissImpl dismissImpl) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setMessageText(CharSequence hint) {
    }
}
