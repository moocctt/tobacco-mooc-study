package com.zxy.video.danmuku.jni;

import android.graphics.Bitmap;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class NativeBitmapFactory {
    static Field nativeIntField;
    static boolean nativeLibLoaded;
    static boolean notLoadAgain;

    private static native Bitmap createBitmap(int width, int height, int nativeConfig, boolean hasAlpha);

    /* JADX WARN: Invalid debug info offset */
    public static Bitmap createBitmap(int width, int height, Bitmap.Config config) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static synchronized android.graphics.Bitmap createBitmap(int r2, int r3, android.graphics.Bitmap.Config r4, boolean r5) {
        /*
            r0 = 0
            return r0
        L18:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.NativeBitmapFactory.createBitmap(int, int, android.graphics.Bitmap$Config, boolean):android.graphics.Bitmap");
    }

    private static native Bitmap createBitmap19(int width, int height, int nativeConfig, boolean hasAlpha);

    /* JADX WARN: Invalid debug info offset */
    private static Bitmap createNativeBitmap(int width, int height, Bitmap.Config config, boolean hasAlpha) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:5:0x0010
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public static int getNativeConfig(android.graphics.Bitmap.Config r2) {
        /*
            r0 = 0
            return r0
        Lb:
        L10:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.NativeBitmapFactory.getNativeConfig(android.graphics.Bitmap$Config):int");
    }

    private static native boolean init();

    /* JADX WARN: Invalid debug info offset */
    static void initField() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static boolean isInNativeAlloc() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void loadLibs() {
        /*
            return
        L36:
        L3f:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.NativeBitmapFactory.loadLibs():void");
    }

    /* JADX WARN: Invalid debug info offset */
    public static void recycle(Bitmap bitmap) {
    }

    private static native boolean release();

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static synchronized void releaseLibs() {
        /*
            return
        L12:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.NativeBitmapFactory.releaseLibs():void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0007
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private static boolean testLib() {
        /*
            r0 = 0
            return r0
        L6a:
        L6c:
        L73:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.jni.NativeBitmapFactory.testLib():boolean");
    }
}
