package com.zxy.studentapp.business.epub.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.zxy.studentapp.business.epub.activity.EpubMainActivity;
import com.zxy.studentapp.business.epub.util.EpubManipulator;
import com.zxy.studentapp.business.epub.util.EpubMenuAdapter;
import com.zxy.studentapp.business.epub.util.EpubMenuBean;
import com.zxy.studentapp.business.epub.util.EpubNavigator;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EpudDirView extends RelativeLayout implements AdapterView.OnItemClickListener {
    private EpubMainActivity acitivity;
    private final View baseView;
    private TextView btn;
    private EpubManipulator epubManipulator;
    private final EpubMenuAdapter epubMenuAdapter;
    private final ArrayList<EpubMenuBean> epubMenuBeen;
    private EpubNavigator epubNavigator;
    private RelativeLayout rl_bg;
    private final ListView scrollListView;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.ui.EpudDirView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ EpudDirView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final EpudDirView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public EpudDirView(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void closeDir(boolean hasAnim) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setActivity(EpubMainActivity activity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBtn(TextView btn) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setEpubManipulator(EpubManipulator epubManipulator) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setEpubNavigator(EpubNavigator epubNavigator) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showDir() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void updateData(ArrayList<EpubMenuBean> epubMenuBeen) {
    }
}
