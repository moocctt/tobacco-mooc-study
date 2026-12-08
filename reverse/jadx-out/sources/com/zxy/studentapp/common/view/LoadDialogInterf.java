package com.zxy.studentapp.common.view;

import android.app.Activity;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public interface LoadDialogInterf {
    MyDialog createLoadDialog(Activity activity);

    void loadDialogDismiss();

    void loadDialogShow();

    void loadHint(String hint);
}
