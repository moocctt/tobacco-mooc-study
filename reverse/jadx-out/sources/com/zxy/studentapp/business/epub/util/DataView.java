package com.zxy.studentapp.business.epub.util;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DataView extends SplitPanel {
    protected String data;
    protected WebView view;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.DataView$1, reason: invalid class name */
    class AnonymousClass1 extends WebViewClient {
        final /* synthetic */ DataView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final DataView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return false;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public void loadData(String source) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel
    public void loadState(SharedPreferences preferences) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel, android.app.Fragment
    public void onActivityCreated(Bundle saved) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel, android.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel
    public void saveState(SharedPreferences.Editor editor) {
    }
}
