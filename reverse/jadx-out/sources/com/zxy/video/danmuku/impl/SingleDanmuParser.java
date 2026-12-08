package com.zxy.video.danmuku.impl;

import android.content.Context;
import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import com.zxy.video.danmuku.danmaku.model.IDisplayer;
import com.zxy.video.danmuku.danmaku.model.android.Danmakus;
import com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser;
import com.zxy.video.danmuku.ui.widget.DanmakuView;
import java.util.Random;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class SingleDanmuParser extends BaseDanmakuParser {
    private String content;
    private long duration;
    private float mDispScaleX;
    private float mDispScaleY;
    private int maxRoute;
    private int maxheigth;
    private int per;
    private Random random;
    private int tranduration;

    /* JADX WARN: Invalid debug info offset */
    public SingleDanmuParser(Context context, String content, long duration) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku addDanmaku(DanmakuView danmakuView, String content) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BaseDanmaku addOneDanmu(DanmakuView danmakuView, String text) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    protected /* bridge */ /* synthetic */ IDanmakus parse() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    protected Danmakus parse() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.BaseDanmakuParser
    public BaseDanmakuParser setDisplayer(IDisplayer disp) {
        return null;
    }
}
