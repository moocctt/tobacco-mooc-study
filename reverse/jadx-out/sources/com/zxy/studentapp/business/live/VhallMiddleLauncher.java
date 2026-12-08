package com.zxy.studentapp.business.live;

import android.app.Activity;
import android.content.Context;
import com.zhixueyun.commonlib.businessbridge.live.LiveVhallBusinessInter;
import com.zhixueyun.commonlib.businessbridge.live.LiveVhallMessagerInter;
import com.zhixueyun.commonlib.utils.ReflectUtils;
import com.zhixueyun.commonlib.utils.ToastUtils;
import com.zxy.studentapp.business.share.SharePopupWindow;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class VhallMiddleLauncher {
    private LiveVhallBusinessInter launcher;

    private VhallMiddleLauncher() {
        Object objNewInstance = ReflectUtils.newInstance("com.vhall.uilibs.VhallLauncherImpl");
        if (objNewInstance != null) {
            this.launcher = (LiveVhallBusinessInter) objNewInstance;
        }
    }

    private static class SINGLETON {
        private static VhallMiddleLauncher launcher = new VhallMiddleLauncher();

        private SINGLETON() {
        }
    }

    public static VhallMiddleLauncher getInstance() {
        return SINGLETON.launcher;
    }

    public void register(Context context) {
        LiveVhallBusinessInter liveVhallBusinessInter = this.launcher;
        if (liveVhallBusinessInter == null) {
            return;
        }
        liveVhallBusinessInter.register(context, "95d675a57ac4b2f3c0b347764580fcdd", "313e6b00a15fe04d4056f33975e0b600");
    }

    public void startPcWatch(Activity context, String detailInfo) {
        LiveVhallBusinessInter liveVhallBusinessInter = this.launcher;
        if (liveVhallBusinessInter == null) {
            ToastUtils.showInMainThread(context.getString(2131559172), context);
        } else {
            liveVhallBusinessInter.startPcWatch(context, detailInfo, new LiveVhallMessagerInter() { // from class: com.zxy.studentapp.business.live.-$$Lambda$VhallMiddleLauncher$pJt5U3L-gLsaIbhB6JWXneRI94w
                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.businessbridge.live.LiveVhallMessagerInter
                public final void showSharePop(Activity activity) {
                }
            });
        }
    }

    static /* synthetic */ void lambda$startPcWatch$0(Activity activity) {
        new SharePopupWindow(activity, activity.getWindow().getDecorView(), false);
    }

    public void startWatchPlayBack(Context context, String detailInfo) {
        LiveVhallBusinessInter liveVhallBusinessInter = this.launcher;
        if (liveVhallBusinessInter == null) {
            ToastUtils.showInMainThread(context.getString(2131559172), context);
        } else {
            liveVhallBusinessInter.startWatchPlayBack(context, detailInfo, new LiveVhallMessagerInter() { // from class: com.zxy.studentapp.business.live.-$$Lambda$VhallMiddleLauncher$f6A7vhcbtMxMPp8NcO0J9BRrWtg
                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.businessbridge.live.LiveVhallMessagerInter
                public final void showSharePop(Activity activity) {
                }
            });
        }
    }

    static /* synthetic */ void lambda$startWatchPlayBack$1(Activity activity) {
        new SharePopupWindow(activity, activity.getWindow().getDecorView(), false);
    }

    public void startAppWatch(Context context, String detailInfo) {
        LiveVhallBusinessInter liveVhallBusinessInter = this.launcher;
        if (liveVhallBusinessInter == null) {
            ToastUtils.showInMainThread(context.getString(2131559172), context);
        } else {
            liveVhallBusinessInter.startAppWatch(context, detailInfo);
        }
    }

    public void startAppPush(Context context, String detailInfo) {
        LiveVhallBusinessInter liveVhallBusinessInter = this.launcher;
        if (liveVhallBusinessInter == null) {
            ToastUtils.showInMainThread(context.getString(2131559172), context);
        } else {
            liveVhallBusinessInter.startAppPush(context, detailInfo, new LiveVhallMessagerInter() { // from class: com.zxy.studentapp.business.live.-$$Lambda$VhallMiddleLauncher$BARnJx_ArS8OVhOfZgNfrtqt3DY
                /* JADX WARN: Invalid debug info offset */
                @Override // com.zhixueyun.commonlib.businessbridge.live.LiveVhallMessagerInter
                public final void showSharePop(Activity activity) {
                }
            });
        }
    }

    static /* synthetic */ void lambda$startAppPush$2(Activity activity) {
        new SharePopupWindow(activity, activity.getWindow().getDecorView(), false);
    }
}
