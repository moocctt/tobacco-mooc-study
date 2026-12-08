package com.zxy.video.danmuku.danmaku.parser.android;

import android.net.Uri;
import com.zxy.video.danmuku.danmaku.parser.IDataSource;
import java.io.File;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class AndroidFileSource implements IDataSource<InputStream> {
    private InputStream inStream;

    /* JADX WARN: Invalid debug info offset */
    public AndroidFileSource(Uri uri) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AndroidFileSource(File file) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AndroidFileSource(InputStream stream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AndroidFileSource(String filepath) {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    public InputStream data() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    public /* bridge */ /* synthetic */ InputStream data() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void fillStreamFromFile(File file) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:4:0x001d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public void fillStreamFromHttpFile(android.net.Uri r2) {
        /*
            r1 = this;
            return
        L18:
        L1d:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.parser.android.AndroidFileSource.fillStreamFromHttpFile(android.net.Uri):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void fillStreamFromUri(Uri uri) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    public void release() {
    }
}
