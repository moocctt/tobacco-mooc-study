package com.zxy.gensee.view;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.Locale;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class IndicatorWrapPagerSlider extends HorizontalScrollView {
    private static final int[] ATTRS = {R.attr.textSize, R.attr.textColor};
    private boolean bothSidesGravity;
    private int currentPosition;
    private float currentPositionOffset;
    private LinearLayout.LayoutParams defaultTabLayoutParams;
    public ViewPager.OnPageChangeListener delegatePageListener;
    private int dividerColor;
    private int dividerPadding;
    private Paint dividerPaint;
    private int dividerWidth;
    private LinearLayout.LayoutParams expandedTabLayoutParams;
    private int indicatorColor;
    private int indicatorHeight;
    private int lastScrollX;
    private Locale locale;
    private final PageListener pageListener;
    private ViewPager pager;
    private Paint rectPaint;
    private int scrollOffset;
    private int selectedPosition;
    private int selectedTabTextColor;
    private boolean shouldExpand;
    private int tabBackgroundResId;
    public PagerSlidingTabStrip.TabClickListener tabClickListenser;
    private int tabCount;
    private int tabPadding;
    private int tabTextColor;
    private int tabTextSize;
    private Typeface tabTypeface;
    private int tabTypefaceStyle;
    private LinearLayout tabsContainer;
    private boolean textAllCaps;
    private int underlineColor;
    private int underlineHeight;

    /* JADX INFO: renamed from: com.zxy.gensee.view.IndicatorWrapPagerSlider$1, reason: invalid class name */
    class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ IndicatorWrapPagerSlider this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final IndicatorWrapPagerSlider this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.view.IndicatorWrapPagerSlider$2, reason: invalid class name */
    class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ IndicatorWrapPagerSlider this$0;
        final /* synthetic */ int val$position;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final IndicatorWrapPagerSlider this$0, final int val$position) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public interface IconTabProvider {
        int getPageIconResId(int position);
    }

    private class PageListener implements ViewPager.OnPageChangeListener {
        final /* synthetic */ IndicatorWrapPagerSlider this$0;

        /* JADX WARN: Invalid debug info offset */
        private PageListener(final IndicatorWrapPagerSlider this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ PageListener(IndicatorWrapPagerSlider indicatorWrapPagerSlider, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
        }
    }

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.zxy.gensee.view.IndicatorWrapPagerSlider.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel in) {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState createFromParcel(Parcel in) {
                return null;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int size) {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // android.os.Parcelable.Creator
            public /* bridge */ /* synthetic */ SavedState[] newArray(int size) {
                return null;
            }
        };
        int currentPosition;

        /* JADX WARN: Invalid debug info offset */
        private SavedState(Parcel in) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ SavedState(Parcel parcel, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        public SavedState(Parcelable superState) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
        }
    }

    public interface TabClickListener {
        void onClick(int position);
    }

    /* JADX WARN: Invalid debug info offset */
    public IndicatorWrapPagerSlider(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IndicatorWrapPagerSlider(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IndicatorWrapPagerSlider(Context context, AttributeSet attrs, int defStyle) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$100(IndicatorWrapPagerSlider indicatorWrapPagerSlider) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$102(IndicatorWrapPagerSlider indicatorWrapPagerSlider, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ViewPager access$200(IndicatorWrapPagerSlider indicatorWrapPagerSlider) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$300(IndicatorWrapPagerSlider indicatorWrapPagerSlider, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ float access$402(IndicatorWrapPagerSlider indicatorWrapPagerSlider, float f) {
        return 0.0f;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ LinearLayout access$500(IndicatorWrapPagerSlider indicatorWrapPagerSlider) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ int access$602(IndicatorWrapPagerSlider indicatorWrapPagerSlider, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ void access$700(IndicatorWrapPagerSlider indicatorWrapPagerSlider) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void addIconTab(final int position, int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void addTab(final int position, View tab) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void addTextTab(final int position, String title, int edgeTag) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void scrollToChild(int position, int offset) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void updateTabStyles() {
    }

    /* JADX WARN: Invalid debug info offset */
    public int getDividerColor() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getDividerPadding() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getIndicatorColor() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getIndicatorHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getScrollOffset() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getSelectedTextColor() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean getShouldExpand() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getTabBackground() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getTabPaddingLeftRight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getTextColor() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getTextSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getUnderlineColor() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getUnderlineHeight() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isTextAllCaps() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void notifyDataSetChanged() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable state) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.widget.HorizontalScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setAllCaps(boolean textAllCaps) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBothSidesGravity(boolean bothSidesGravity) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDividerColor(int dividerColor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDividerColorResource(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setDividerPadding(int dividerPaddingPx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIndicatorColor(int indicatorColor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIndicatorColorResource(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setIndicatorHeight(int indicatorLineHeightPx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOnPageChangeListener(ViewPager.OnPageChangeListener listener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setScrollOffset(int scrollOffsetPx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSelectedTextColor(int textColor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSelectedTextColorResource(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setShouldExpand(boolean shouldExpand) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTabBackground(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTabClickListener(PagerSlidingTabStrip.TabClickListener tabClickListener) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTabPaddingLeftRight(int paddingPx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTextColor(int textColor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTextColorResource(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTextSize(int textSizePx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setTypeface(Typeface typeface, int style) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setUnderlineColor(int underlineColor) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setUnderlineColorResource(int resId) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setUnderlineHeight(int underlineHeightPx) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setViewPager(ViewPager pager) {
    }
}
