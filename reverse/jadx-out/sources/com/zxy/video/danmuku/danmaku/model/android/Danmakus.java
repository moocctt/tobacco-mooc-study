package com.zxy.video.danmuku.danmaku.model.android;

import com.zxy.video.danmuku.danmaku.model.BaseDanmaku;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class Danmakus implements IDanmakus {
    private BaseDanmaku endItem;
    private BaseDanmaku endSubItem;
    public Collection<BaseDanmaku> items;
    private IDanmakus.BaseComparator mComparator;
    private boolean mDuplicateMergingEnabled;
    private Object mLockObject;
    private volatile AtomicInteger mSize;
    private int mSortType;
    private BaseDanmaku startItem;
    private BaseDanmaku startSubItem;
    private Danmakus subItems;

    /* JADX WARN: Invalid debug info offset */
    public Danmakus() {
    }

    /* JADX WARN: Invalid debug info offset */
    public Danmakus(int sortType) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Danmakus(int sortType, boolean duplicateMergingEnabled) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Danmakus(int sortType, boolean duplicateMergingEnabled, IDanmakus.BaseComparator baseComparator) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Danmakus(Collection<BaseDanmaku> items) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Danmakus(boolean duplicateMergingEnabled) {
    }

    /* JADX WARN: Invalid debug info offset */
    private BaseDanmaku createItem(String text) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void setDuplicateMergingEnabled(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    private Collection<BaseDanmaku> subset(long startTime, long endTime) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public boolean addItem(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L15:
        L1c:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.addItem(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public void clear() {
        /*
            r3 = this;
            return
        L29:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.clear():void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public boolean contains(BaseDanmaku item) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public BaseDanmaku first() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public void forEach(IDanmakus.Consumer<? super BaseDanmaku, ?> consumer) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public void forEachSync(com.zxy.video.danmuku.danmaku.model.IDanmakus.Consumer<? super com.zxy.video.danmuku.danmaku.model.BaseDanmaku, ?> r2) {
        /*
            r1 = this;
            return
        L8:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.forEachSync(com.zxy.video.danmuku.danmaku.model.IDanmakus$Consumer):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public Collection<BaseDanmaku> getCollection() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public BaseDanmaku last() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public Object obtainSynchronizer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0010
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public boolean removeItem(com.zxy.video.danmuku.danmaku.model.BaseDanmaku r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L22:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.removeItem(com.zxy.video.danmuku.danmaku.model.BaseDanmaku):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void setItems(java.util.Collection<com.zxy.video.danmuku.danmaku.model.BaseDanmaku> r4) {
        /*
            r3 = this;
            return
        L1a:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.setItems(java.util.Collection):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public void setSubItemsDuplicateMergingEnabled(boolean enable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public int size() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0023
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public com.zxy.video.danmuku.danmaku.model.IDanmakus sub(long r6, long r8) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L2c:
        L9c:
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zxy.video.danmuku.danmaku.model.android.Danmakus.sub(long, long):com.zxy.video.danmuku.danmaku.model.IDanmakus");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.model.IDanmakus
    public IDanmakus subnew(long startTime, long endTime) {
        return null;
    }
}
