package com.zxy.studentapp.business.epub.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import com.zxy.studentapp.business.epub.activity.EpubMainActivity;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EpubNavigator {
    private static Context context;
    private EpubMainActivity activity;
    private int book;
    private EpubManipulator[] books;
    private boolean[] extractAudio;
    public Handler mHandler;
    private int nBooks;
    private boolean parallelText;
    private boolean synchronizedReadingActive;
    private UiInterFace uiInterFace;
    private SplitPanel[] views;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.EpubNavigator$1, reason: invalid class name */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ EpubNavigator this$0;
        final /* synthetic */ int val$book;
        final /* synthetic */ String[] val$settings;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final EpubNavigator this$0, final int val$settings, final String[] val$book) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.EpubNavigator$2, reason: invalid class name */
    class AnonymousClass2 implements Handler.Callback {
        final /* synthetic */ EpubNavigator this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final EpubNavigator this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            return false;
        }
    }

    public interface UiInterFace {
        void afterUIContol();
    }

    /* JADX WARN: Invalid debug info offset */
    public EpubNavigator(int numberOfBooks, EpubMainActivity a) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ EpubManipulator[] access$000(EpubNavigator epubNavigator) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$100(EpubNavigator epubNavigator) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ UiInterFace access$200(EpubNavigator epubNavigator) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private SplitPanel newPanelByClassName(String className) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean atLeastOneBookOpen() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void changeCSS(final int book, final String[] settings, UiInterFace uiInterFace) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void changePanel(SplitPanel p, int index) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void changeViewsSize(float weight) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x006c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void closeView(int r6) {
        /*
            Method dump skipped, instruction units count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubNavigator.closeView(int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean displayMetadata(int book) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean displayTOC(int book) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean exactlyOneBookOpen() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean extractAudio(int book) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean flipSynchronizedReadingActive() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public EpubManipulator[] getBook() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String[] getLanguagesBook(int index) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getS(int id) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void goToNextChapter(int book) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public void goToPrevChapter(int book) throws Exception {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isParallelTextOn() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isSynchronized() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void loadPageIntoView(String pathOfPage, int index) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x00ac
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean loadState(android.content.SharedPreferences r15) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubNavigator.loadState(android.content.SharedPreferences):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    public void loadViews(SharedPreferences preferences) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean openBook(String path, int index) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public boolean parallelText(int r6, int r7, int r8) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L50:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubNavigator.parallelText(int, int, int):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x00c5
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void saveState(android.content.SharedPreferences.Editor r8) {
        /*
            Method dump skipped, instruction units count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.EpubNavigator.saveState(android.content.SharedPreferences$Editor):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBookPage(String page, int index) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setNote(String page, int index) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSynchronizedReadingActive(boolean value) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean synchronizeView(int from, int to) throws Exception {
        return false;
    }
}
