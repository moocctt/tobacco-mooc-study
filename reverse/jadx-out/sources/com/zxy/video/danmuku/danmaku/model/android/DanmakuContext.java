package com.zxy.video.danmuku.danmaku.model.android;

import android.graphics.Typeface;
import com.zxy.video.danmuku.controller.DanmakuFilters;
import com.zxy.video.danmuku.danmaku.model.AbsDanmakuSync;
import com.zxy.video.danmuku.danmaku.model.AbsDisplayer;
import com.zxy.video.danmuku.danmaku.model.GlobalFlagValues;
import com.zxy.video.danmuku.danmaku.model.IDanmakus;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class DanmakuContext implements Cloneable {
    public boolean FBDanmakuVisibility;
    public boolean FTDanmakuVisibility;
    public boolean L2RDanmakuVisibility;
    public boolean R2LDanmakuVisibility;
    public boolean SpecialDanmakuVisibility;
    public CachingPolicy cachingPolicy;
    public AbsDanmakuSync danmakuSync;
    private IDanmakus.BaseComparator mBaseComparator;
    private boolean mBlockGuestDanmaku;
    private BaseCacheStuffer mCacheStuffer;
    private List<WeakReference<ConfigChangedCallback>> mCallbackList;
    List<Integer> mColorValueWhiteList;
    public DanmakuFactory mDanmakuFactory;
    public DanmakuFilters mDanmakuFilters;
    public AbsDisplayer mDisplayer;
    private boolean mDuplicateMergingEnable;
    List<Integer> mFilterTypes;
    public Typeface mFont;
    public GlobalFlagValues mGlobalFlagValues;
    private boolean mIsAlignBottom;
    private boolean mIsMaxLinesLimited;
    private boolean mIsPreventOverlappingEnabled;
    List<String> mUserHashBlackList;
    List<Integer> mUserIdBlackList;
    public int margin;
    public int maximumNumsInScreen;
    public float scaleTextSize;
    public float scrollSpeedFactor;
    public int transparency;
    public byte updateMethod;

    public interface ConfigChangedCallback {
        boolean onDanmakuConfigChanged(DanmakuContext config, DanmakuConfigTag tag, Object... value);
    }

    /* JADX WARN: Invalid debug info offset */
    public static DanmakuContext create() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void notifyConfigureChanged(DanmakuConfigTag tag, Object... values) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void setDanmakuVisible(boolean visible, int type) {
    }

    /* JADX WARN: Invalid debug info offset */
    private <T> void setFilterData(String tag, T data) {
    }

    /* JADX WARN: Invalid debug info offset */
    private <T> void setFilterData(String tag, T data, boolean primary) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext addUserHashBlackList(String... hashes) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext addUserIdBlackList(Integer... ids) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext alignBottom(boolean enable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext blockGuestDanmaku(boolean block) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Object clone() throws CloneNotSupportedException {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public IDanmakus.BaseComparator getBaseComparator() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<Integer> getColorValueWhiteList() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AbsDisplayer getDisplayer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getFBDanmakuVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getFTDanmakuVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getL2RDanmakuVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getR2LDanmakuVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getSpecialDanmakuVisibility() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<String> getUserHashBlackList() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<Integer> getUserIdBlackList() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isAlignBottom() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isDuplicateMergingEnabled() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isMaxLinesLimited() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isPreventOverlappingEnabled() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext preventOverlapping(Map<Integer, Boolean> pairs) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void registerConfigChangedCallback(ConfigChangedCallback listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext registerFilter(DanmakuFilters.BaseDanmakuFilter filter) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext removeUserHashBlackList(String... hashes) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext removeUserIdBlackList(Integer... ids) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext resetContext() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBaseComparator(IDanmakus.BaseComparator baseComparator) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setCacheStuffer(BaseCacheStuffer cacheStuffer, BaseCacheStuffer.Proxy cacheStufferAdapter) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setCachingPolicy(CachingPolicy cachingPolicy) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setColorValueWhiteList(Integer... colors) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDanmakuBold(boolean bold) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDanmakuMargin(int m) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDanmakuStyle(int style, float... values) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDanmakuSync(AbsDanmakuSync danmakuSync) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDanmakuTransparency(float p) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setDuplicateMergingEnabled(boolean enable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setFBDanmakuVisibility(boolean visible) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setFTDanmakuVisibility(boolean visible) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setL2RDanmakuVisibility(boolean visible) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setMarginTop(int m) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setMaximumLines(Map<Integer, Integer> pairs) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setMaximumVisibleSizeInScreen(int maxSize) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Deprecated
    public DanmakuContext setOverlapping(Map<Integer, Boolean> pairs) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setR2LDanmakuVisibility(boolean visible) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setScaleTextSize(float p) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setScrollSpeedFactor(float p) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setSpecialDanmakuVisibility(boolean visible) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setTypeface(Typeface font) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setUserHashBlackList(String... hashes) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext setUserIdBlackList(Integer... ids) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void unregisterAllConfigChangedCallbacks() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void unregisterConfigChangedCallback(ConfigChangedCallback listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DanmakuContext unregisterFilter(DanmakuFilters.BaseDanmakuFilter filter) {
        return null;
    }

    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }
}
