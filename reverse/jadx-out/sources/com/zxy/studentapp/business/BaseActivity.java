package com.zxy.studentapp.business;

import android.os.Bundle;
import android.view.View;
import butterknife.ButterKnife;
import com.zhixueyun.commonlib.utils.InflaterUtils;
import com.zxy.studentapp.R;
import com.zxy.studentapp.common.view.TitleView;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class BaseActivity extends BaseInitActivity {
    protected View baseView;
    protected TitleView titleView;

    protected abstract int getLayout();

    protected abstract void initContent();

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        View viewInflater = InflaterUtils.inflater(this, getLayout());
        this.baseView = viewInflater;
        setContentView(viewInflater);
        ButterKnife.inject(this);
        initTitle();
        initContent();
    }

    private void initTitle() {
        TitleView titleView = (TitleView) this.baseView.findViewById(R.id.title_view);
        this.titleView = titleView;
        titleView.getBackView().setOnClickListener(new View.OnClickListener(this) { // from class: com.zxy.studentapp.business.-$$Lambda$BaseActivity$xC4KSShtPY0XkaJCqD7jA18Kh4E
            public final /* synthetic */ BaseActivity f$0;

            /* JADX WARN: Invalid debug info offset */
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
            }
        });
    }

    public /* synthetic */ void lambda$initTitle$0$BaseActivity(View v) {
        finish();
    }
}
