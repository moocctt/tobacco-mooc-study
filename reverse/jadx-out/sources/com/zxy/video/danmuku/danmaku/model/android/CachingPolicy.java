package com.zxy.video.danmuku.danmaku.model.android;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class CachingPolicy {
    public static final int BMP_BPP_ARGB_4444 = 16;
    public static final int BMP_BPP_ARGB_8888 = 32;
    public static final int CACHE_PERIOD_AUTO = 0;
    public static final int CACHE_PERIOD_NOT_RECYCLE = -1;
    public static final CachingPolicy POLICY_DEFAULT;
    public static final CachingPolicy POLICY_GREEDY;
    public static final CachingPolicy POLICY_LAZY;
    public int bitsPerPixelOfCache;
    public float forceRecyleThreshold;
    public float maxCachePoolSizeFactorPercentage;
    public int maxTimesOfReusableFinds;
    public int maxTimesOfStrictReusableFinds;
    public long periodOfRecycle;
    public int reusableOffsetPixel;

    /* JADX WARN: Invalid debug info offset */
    public CachingPolicy(int bitsPerPixelOfCache, float maxCachePoolSizeFactorPercentage, long periodOfRecycle, int reusableOffsetPixel, float forceRecyleThreshold) {
    }

    static {
        CachingPolicy cachingPolicy = new CachingPolicy(16, 0.3f, 0L, 50, 0.01f);
        POLICY_LAZY = cachingPolicy;
        POLICY_GREEDY = new CachingPolicy(16, 0.5f, -1L, 50, 0.005f);
        POLICY_DEFAULT = cachingPolicy;
    }
}
