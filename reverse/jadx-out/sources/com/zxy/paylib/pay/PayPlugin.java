package com.zxy.paylib.pay;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import com.example.paylib.R;
import com.tencent.mm.sdk.openapi.IWXAPI;
import com.tencent.mm.sdk.openapi.WXAPIFactory;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class PayPlugin {
    private Context mContext;
    private String TAG = "PayPlugin";
    private Handler mHandler = new Handler() { // from class: com.zxy.paylib.pay.PayPlugin.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (PayPlugin.this.mContext != null) {
                Toast.makeText(PayPlugin.this.mContext, (String) msg.obj, 1).show();
            }
        }
    };

    public PayPlugin(Context context) {
        if (context instanceof Activity) {
            this.mContext = context;
        }
    }

    @JavascriptInterface
    public void sendPayment(String orderInfo, String type) {
        if ("alipay".equals(type)) {
            alipay(orderInfo, true);
        } else if ("weixin".equals(type)) {
            wechatpay(orderInfo);
        }
    }

    public void alipay(final String orderInfo, final boolean isShowPayLoading) {
        new Thread(new Runnable(this, orderInfo, isShowPayLoading) { // from class: com.zxy.paylib.pay.PayPlugin.2
            final /* synthetic */ PayPlugin this$0;
            final /* synthetic */ boolean val$isShowPayLoading;
            final /* synthetic */ String val$orderInfo;

            /* JADX WARN: Invalid debug info offset */
            @Override // java.lang.Runnable
            public void run() {
            }
        }).start();
    }

    public void wechatpay(String orderInfo) {
        Context context = this.mContext;
        if (context == null) {
            return;
        }
        IWXAPI iwxapiCreateWXAPI = WXAPIFactory.createWXAPI(context, null);
        if (!iwxapiCreateWXAPI.isWXAppInstalled()) {
            Context context2 = this.mContext;
            Toast.makeText(context2, context2.getResources().getString(R.string.please_install_wexin), 1).show();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(orderInfo);
            iwxapiCreateWXAPI.registerApp(jSONObject.optString("appid"));
            new Thread(new Runnable(this, jSONObject, iwxapiCreateWXAPI) { // from class: com.zxy.paylib.pay.PayPlugin.3
                final /* synthetic */ PayPlugin this$0;
                final /* synthetic */ JSONObject val$jsonObject;
                final /* synthetic */ IWXAPI val$msgApi;

                /* JADX WARN: Invalid debug info offset */
                @Override // java.lang.Runnable
                public void run() {
                }
            }).start();
        } catch (Exception e) {
            e.printStackTrace();
            Context context3 = this.mContext;
            Toast.makeText(context3, context3.getResources().getString(R.string.order_error), 1).show();
        }
    }
}
