package com.zxy.video.danmuku.danmaku.loader.android;

import com.zxy.video.danmuku.danmaku.loader.ILoader;
import com.zxy.video.danmuku.danmaku.loader.IllegalDataException;
import com.zxy.video.danmuku.danmaku.parser.IDataSource;
import com.zxy.video.danmuku.danmaku.parser.android.JSONSource;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AcFunDanmakuLoader implements ILoader {
    private static volatile AcFunDanmakuLoader instance;
    private JSONSource dataSource;

    /* JADX WARN: Invalid debug info offset */
    private AcFunDanmakuLoader() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0007
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static com.zxy.video.danmuku.danmaku.loader.ILoader instance() {
        /*
            r0 = 0
            return r0
        L14:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.loader.android.AcFunDanmakuLoader.instance():com.zxy.video.danmuku.danmaku.loader.ILoader");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public /* bridge */ /* synthetic */ IDataSource getDataSource() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public JSONSource getDataSource() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public void load(InputStream in) throws IllegalDataException {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.loader.ILoader
    public void load(String uri) throws IllegalDataException {
    }
}
