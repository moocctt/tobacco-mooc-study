package com.zxy.studentapp.common.http;

import android.content.Context;
import java.io.IOException;
import java.util.HashMap;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Response;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class HttpUtils {
    private Context mContext;
    private final OkHttpClient mOkHttpClient;

    /* JADX INFO: renamed from: com.zxy.studentapp.common.http.HttpUtils$1, reason: invalid class name */
    class AnonymousClass1 implements Callback {
        final /* synthetic */ HttpUtils this$0;
        final /* synthetic */ HttpCallback val$callback;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final HttpUtils this$0, final HttpCallback val$callback) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.common.http.HttpUtils$2, reason: invalid class name */
    class AnonymousClass2 implements Callback {
        final /* synthetic */ HttpUtils this$0;
        final /* synthetic */ HttpCallback val$httpCallback;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final HttpUtils this$0, final HttpCallback val$httpCallback) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.common.http.HttpUtils$3, reason: invalid class name */
    class AnonymousClass3 implements Callback {
        final /* synthetic */ HttpUtils this$0;
        final /* synthetic */ HttpCallback val$callback;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final HttpUtils this$0, final HttpCallback val$callback) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.common.http.HttpUtils$4, reason: invalid class name */
    class AnonymousClass4 implements Callback {
        final /* synthetic */ HttpUtils this$0;
        final /* synthetic */ HttpCallback val$httpCallback;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final HttpUtils this$0, final HttpCallback val$httpCallback) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.common.http.HttpUtils$5, reason: invalid class name */
    class AnonymousClass5 implements Callback {
        final /* synthetic */ HttpUtils this$0;
        final /* synthetic */ HttpCallback val$httpCallback;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(final HttpUtils this$0, final HttpCallback val$httpCallback) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
        }
    }

    public interface HttpCallback {
        void failedCallback(String msg);

        void sucCallback(Response response) throws IOException;
    }

    private static class SingletonHolder {
        private static final HttpUtils instance = new HttpUtils(null);

        /* JADX WARN: Invalid debug info offset */
        private SingletonHolder() {
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ HttpUtils access$100() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    private HttpUtils() {
    }

    /* JADX WARN: Invalid debug info offset */
    /* synthetic */ HttpUtils(AnonymousClass1 anonymousClass1) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static final HttpUtils getInsatance(Context context) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private String vertifyUrl(String url) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void delectRequest(String url, HashMap<String, String> map, HttpCallback callback) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void errorCallback(int errorCode) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getRequest(String url, HttpCallback callback) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Context getmContext() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void putRequest(String url, HashMap<String, String> map, HttpCallback httpCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setmContext(Context mContext) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void simplePostRequest(String url, HashMap<String, String> paramsMap, HttpCallback httpCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void uploadFile(String url, HashMap<String, String> map, MediaType mediaType, HttpCallback httpCallback) {
    }
}
