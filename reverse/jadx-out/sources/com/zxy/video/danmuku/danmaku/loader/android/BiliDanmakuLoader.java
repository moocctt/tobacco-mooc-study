package com.zxy.video.danmuku.danmaku.loader.android;

import com.zxy.video.danmuku.danmaku.loader.ILoader;
import com.zxy.video.danmuku.danmaku.loader.IllegalDataException;
import com.zxy.video.danmuku.danmaku.parser.IDataSource;
import com.zxy.video.danmuku.danmaku.parser.android.AndroidFileSource;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class BiliDanmakuLoader implements ILoader {
    private static BiliDanmakuLoader _instance;
    private AndroidFileSource dataSource;

    /* JADX WARN: Invalid debug info offset */
    private BiliDanmakuLoader() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static BiliDanmakuLoader instance() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public /* bridge */ /* synthetic */ IDataSource getDataSource() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public AndroidFileSource getDataSource() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public void load(InputStream stream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public void load(String uri) throws IllegalDataException {
    }
}
