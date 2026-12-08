package com.zxy.studentapp.business.epub.util;

import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.SeekBar;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AudioView extends SplitPanel {
    private String actuallyPlaying;
    String[][] audio;
    ListView list;
    private MediaPlayer player;
    private Button playpause;
    private SeekBar progressBar;
    private Handler progressHandler;
    private Button rew;
    private Runnable update;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.AudioView$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        final /* synthetic */ AudioView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final AudioView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> listView, View itemView, int position, long itemId) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.AudioView$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ AudioView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final AudioView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.AudioView$3, reason: invalid class name */
    class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ AudioView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final AudioView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.AudioView$4, reason: invalid class name */
    class AnonymousClass4 implements SeekBar.OnSeekBarChangeListener {
        final /* synthetic */ AudioView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final AudioView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.epub.util.AudioView$5, reason: invalid class name */
    class AnonymousClass5 implements Runnable {
        final /* synthetic */ AudioView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(final AudioView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ MediaPlayer access$000(AudioView audioView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Button access$100(AudioView audioView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Runnable access$200(AudioView audioView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ SeekBar access$300(AudioView audioView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Handler access$400(AudioView audioView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateButtons() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel
    protected void closeView() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0030
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.studentapp.business.epub.util.SplitPanel
    public void loadState(android.content.SharedPreferences r5) {
        /*
            r4 = this;
            return
        L77:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.AudioView.loadState(android.content.SharedPreferences):void");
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

    /* JADX WARN: Invalid debug info offset */
    public void setAudioList(String[][] audio) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void start(int r6) {
        /*
            r5 = this;
            return
        L63:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.studentapp.business.epub.util.AudioView.start(int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void stop() {
    }
}
