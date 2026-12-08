package com.zxy.studentapp.business.score;

import android.content.Context;
import com.google.gson.Gson;
import com.zxy.studentapp.common.http.HttpUtils;
import java.io.IOException;
import okhttp3.Response;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ScoreController {
    private final Context context;
    private final Gson gson;
    private boolean isPosting;
    private final ScoreBusiBean scoreBusiBean;
    private final ScoreCallback scoreCallback;

    /* JADX INFO: renamed from: com.zxy.studentapp.business.score.ScoreController$1, reason: invalid class name */
    class AnonymousClass1 implements HttpUtils.HttpCallback {
        final /* synthetic */ ScoreController this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final ScoreController this$0) {
        }

        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.score.ScoreController$2, reason: invalid class name */
    class AnonymousClass2 implements HttpUtils.HttpCallback {
        final /* synthetic */ ScoreController this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final ScoreController this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.studentapp.business.score.ScoreController$3, reason: invalid class name */
    class AnonymousClass3 implements HttpUtils.HttpCallback {
        final /* synthetic */ ScoreController this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final ScoreController this$0) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zxy.studentapp.common.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    protected interface ScoreCallback {
        void callback(boolean isGet, ScoreResultBean scoreResultBean);
    }

    /* JADX WARN: Invalid debug info offset */
    public ScoreController(String info, Context context, ScoreCallback scoreCallback) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Gson access$000(ScoreController scoreController) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ ScoreCallback access$100(ScoreController scoreController) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ boolean access$202(ScoreController scoreController, boolean z) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ Context access$300(ScoreController scoreController) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void checkScoreBusiness() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void postScoreBusiness(int score) {
    }
}
