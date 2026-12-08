package com.zxy.video.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.zxy.video.bean.VideoRatioData;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class QualityView extends FrameLayout {
    private String currentQuality;
    private boolean isMtsSource;
    private BaseAdapter mAdapter;
    private ListView mListView;
    private OnQualityClickListener mOnQualityClickListener;
    private List<VideoRatioData> ratioDatas;
    private VideoView root;
    private int themeColorResId;

    /* JADX INFO: renamed from: com.zxy.video.views.QualityView$1, reason: invalid class name */
    class AnonymousClass1 implements AdapterView.OnItemClickListener {
        final /* synthetic */ QualityView this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final QualityView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        }
    }

    public interface OnQualityClickListener {
        void onQualityClick(VideoRatioData qualityTrackInfo);
    }

    private class QualityAdapter extends BaseAdapter {
        final /* synthetic */ QualityView this$0;

        /* JADX WARN: Invalid debug info offset */
        private QualityAdapter(final QualityView this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ QualityAdapter(QualityView qualityView, AnonymousClass1 anonymousClass1) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public int getCount() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public QualityView(Context context, AttributeSet attrs) {
    }

    /* JADX WARN: Invalid debug info offset */
    public QualityView(Context context, AttributeSet attrs, int defStyleAttr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public QualityView(VideoView root, Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ OnQualityClickListener access$100(QualityView qualityView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ List access$200(QualityView qualityView) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void init() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void hide() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setOnQualityClickListener(OnQualityClickListener l) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setvideoQuality(String currentQuality) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void showAtTop() {
    }
}
