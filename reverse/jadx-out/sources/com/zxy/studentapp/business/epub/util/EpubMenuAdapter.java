package com.zxy.studentapp.business.epub.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class EpubMenuAdapter extends BaseAdapter {
    private final Context mContext;
    private final ArrayList<EpubMenuBean> mEpubMenuBeen;

    class ViewHolder {
        TextView textView;
        final /* synthetic */ EpubMenuAdapter this$0;

        /* JADX WARN: Invalid debug info offset */
        ViewHolder(final EpubMenuAdapter this$0) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public EpubMenuAdapter(Context context, ArrayList<EpubMenuBean> epubMenuBeen) {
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
