package com.zxy.video.danmuku.danmaku.parser.android;

import android.net.Uri;
import com.zxy.video.danmuku.danmaku.parser.IDataSource;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class JSONSource implements IDataSource<JSONArray> {
    private InputStream mInput;
    private JSONArray mJSONArray;

    /* JADX WARN: Invalid debug info offset */
    public JSONSource(Uri uri) throws JSONException, IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    public JSONSource(File file) throws JSONException, FileNotFoundException {
    }

    /* JADX WARN: Invalid debug info offset */
    public JSONSource(InputStream in) throws JSONException {
    }

    /* JADX WARN: Invalid debug info offset */
    public JSONSource(String json) throws JSONException {
    }

    /* JADX WARN: Invalid debug info offset */
    public JSONSource(URL url) throws JSONException, IOException {
    }

    /* JADX WARN: Invalid debug info offset */
    private void init(InputStream in) throws JSONException {
    }

    /* JADX WARN: Invalid debug info offset */
    private void init(String json) throws JSONException {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    public /* bridge */ /* synthetic */ JSONArray data() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    /* JADX INFO: renamed from: data, reason: avoid collision after fix types in other method */
    public JSONArray data2() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // com.zxy.video.danmuku.danmaku.parser.IDataSource
    public void release() {
    }
}
