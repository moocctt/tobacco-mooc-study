package com.zxy.studentapp.business.asr;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.zxy.studentapp.R;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class TestASRActivity extends Activity {
    static {
        C.i(33554548);
    }

    @Override // android.app.Activity
    protected native void onDestroy();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.test_asr_layout);
    }

    public void startAsr(View view) {
        AsrManager.getInstance(this).start(this);
    }
}
