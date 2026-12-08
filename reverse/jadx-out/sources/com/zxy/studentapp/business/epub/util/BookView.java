package com.zxy.studentapp.business.epub.util;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.zhixueyun.commonlib.watermask.IWaterMask;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class BookView extends SplitPanel {
    public ViewStateEnum state;
    protected float swipeOriginX;
    protected float swipeOriginY;
    protected WebView view;
    protected String viewedPage;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.BookView$1, reason: invalid class name */
    class AnonymousClass1 implements View.OnTouchListener {
        final /* synthetic */ BookView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final BookView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.BookView$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnLongClickListener {
        final /* synthetic */ BookView this$0;

        /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.BookView$2$1, reason: invalid class name */
        class AnonymousClass1 extends Handler {
            final /* synthetic */ AnonymousClass2 this$1;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final AnonymousClass2 this$1) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final BookView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            return false;
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.BookView$3, reason: invalid class name */
    class AnonymousClass3 extends WebViewClient {
        final /* synthetic */ BookView this$0;

        /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.BookView$3$1, reason: invalid class name */
        class AnonymousClass1 implements IWaterMask {
            final /* synthetic */ AnonymousClass3 this$1;
            final /* synthetic */ WebView val$view;

            /* JADX WARN: Invalid debug info offset */
            AnonymousClass1(final AnonymousClass3 this$1, final WebView val$view) {
            }

            @Override // com.zhixueyun.commonlib.watermask.IWaterMask
            public void danmuCallBack(String text, boolean displayDanmu, boolean displaymarquee) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zhixueyun.commonlib.watermask.IWaterMask
            public void imgCallBack(Bitmap bitmap, float opacity) {
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // com.zhixueyun.commonlib.watermask.IWaterMask
            public void textCallBack(String text, float opacity) {
            }
        }

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final BookView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView view, String url) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            return false;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public void loadPage(String path) {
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
    @Override // android.app.Fragment
    public void onDestroy() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel
    public void saveState(SharedPreferences.Editor editor) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0034
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected void swipePage(android.view.View r5, android.view.MotionEvent r6, int r7) {
        /*
            r4 = this;
            return
        L3c:
        L56:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.BookView.swipePage(android.view.View, android.view.MotionEvent, int):void");
    }
}
