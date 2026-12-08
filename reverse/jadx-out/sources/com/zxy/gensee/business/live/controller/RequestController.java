package com.zxy.gensee.business.live.controller;

import android.app.Activity;
import com.zhixueyun.commonlib.businessbridge.live.LiveGenseeMessagerInter;
import com.zhixueyun.commonlib.http.HttpUtils;
import com.zxy.gensee.business.live.bean.GenssInitBean;
import java.io.IOException;
import okhttp3.Response;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class RequestController {
    private LiveGenseeMessagerInter livePlugin;
    private Activity mActivity;
    private GenssInitBean mGenssInitBean;

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.controller.RequestController$1, reason: invalid class name */
    class AnonymousClass1 implements HttpUtils.HttpCallback {
        final /* synthetic */ RequestController this$0;
        final /* synthetic */ SucCallBack val$sucCallBack;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(final RequestController this$0, final SucCallBack val$sucCallBack) {
        }

        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.controller.RequestController$2, reason: invalid class name */
    class AnonymousClass2 implements HttpUtils.HttpCallback {
        final /* synthetic */ RequestController this$0;
        final /* synthetic */ SucCallBack val$sucCallBack;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass2(final RequestController this$0, final SucCallBack val$sucCallBack) {
        }

        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.controller.RequestController$3, reason: invalid class name */
    class AnonymousClass3 implements HttpUtils.HttpCallback {
        final /* synthetic */ RequestController this$0;
        final /* synthetic */ SucCallBack val$sucCallBack;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass3(final RequestController this$0, final SucCallBack val$sucCallBack) {
        }

        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.controller.RequestController$4, reason: invalid class name */
    class AnonymousClass4 implements HttpUtils.HttpCallback {
        final /* synthetic */ RequestController this$0;
        final /* synthetic */ SucCallBack val$sucCallBack;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass4(final RequestController this$0, final SucCallBack val$sucCallBack) {
        }

        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    /* JADX INFO: renamed from: com.zxy.gensee.business.live.controller.RequestController$5, reason: invalid class name */
    class AnonymousClass5 implements HttpUtils.HttpCallback {
        final /* synthetic */ RequestController this$0;
        final /* synthetic */ SucCallBack val$sucCallBack;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass5(final RequestController this$0, final SucCallBack val$sucCallBack) {
        }

        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void failedCallback(String msg) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // com.zhixueyun.commonlib.http.HttpUtils.HttpCallback
        public void sucCallback(Response response) throws IOException {
        }
    }

    public interface SucCallBack {
        void callBack(String string);
    }

    /* JADX WARN: Invalid debug info offset */
    public RequestController(GenssInitBean genssInitBean, Activity activity, LiveGenseeMessagerInter livePlugin) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void enterUrl(SucCallBack sucCallBack) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getAccess(SucCallBack sucCallBack) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void getDetail(SucCallBack sucCallBack) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean judgeErrorCode(long errorCode) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void judgeLecture(SucCallBack sucCallBack) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void startUpStatus(int code, SucCallBack sucCallBack) {
    }
}
