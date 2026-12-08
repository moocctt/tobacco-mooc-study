package com.zxy.studentapp.business.epub.util;

import android.app.Fragment;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public abstract class SplitPanel extends Fragment {
    protected Button closeButton;
    protected boolean created;
    private RelativeLayout generalLayout;
    protected int index;
    protected RelativeLayout layout;
    protected EpubNavigator navigator;
    protected int screenHeight;
    protected int screenWidth;
    protected float weight;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.SplitPanel$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnClickListener {
        final /* synthetic */ SplitPanel this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final SplitPanel this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public void changeWeight(float value) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void closeView() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void errorMessage(String message) {
    }

    /* JADX WARN: Invalid debug info offset */
    public float getWeight() {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    public void loadState(SharedPreferences preferences) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.Fragment
    public void onActivityCreated(Bundle saved) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void saveState(SharedPreferences.Editor editor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setKey(int value) {
    }
}
