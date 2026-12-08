package com.zxy.studentapp;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.support.multidex.MultiDex;
import android.text.TextUtils;
import android.util.Log;
import com.ijiami.residconfusion.ConfusionUtils;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.sdk.QbSdk;
import com.umeng.plugin.PGCommonSDK;
import com.zhixueyun.commonlib.utils.PhoneUtils;
import com.zhixueyun.commonlib.utils.log.CrashHandler;
import com.zxy.studentapp.business.ActivitLifecycleImpl;
import com.zxy.studentapp.business.live.VhallMiddleLauncher;
import com.zxy.studentapp.business.utils.IMSSDKManager;
import com.zxy.studentapp.business.utils.LightCache;
import java.util.HashMap;
import org.litepal.LitePal;
import s.h.e.l.l.C;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class ZXYApplication extends Application {
    private ActivitLifecycleImpl activitLifecycle;

    static {
        C.i(33554546);
    }

    private void initQnrtc() {
    }

    private void proxyLoadDEso(Context context) {
        try {
            Class<?> cls = Class.forName("com.ijm.dataencryption.DETool");
            cls.getDeclaredMethod("loadDEso", Context.class).invoke(cls, context);
        } catch (Exception unused) {
        }
    }

    public native Activity getCurrentActivity();

    @Override // android.app.Application
    public void onCreate() {
        chs_init_d0(this);
        chs_init_d1(this);
        ConfusionUtils.check(this);
        super.onCreate();
        initUmeng();
        initLogTools();
        LitePal.initialize(this);
        initQnrtc();
        initLifeCycle();
        PhoneUtils.closeAndroidPDialog();
        initX5startup();
        if (PhoneUtils.isAppProcess(this)) {
            Log.d("PhoneUtils", "VhallSDK");
            VhallMiddleLauncher.getInstance().register(getApplicationContext());
        }
        String str = LightCache.getInstance(this).get("ims-username");
        String str2 = LightCache.getInstance(this).get("ims-pin");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        IMSSDKManager.getInstance().IMSSDKstart(this, str, str2);
    }

    private void initUmeng() {
        if (TextUtils.isEmpty("")) {
            return;
        }
        PGCommonSDK.setLogEnabled(true);
        PGCommonSDK.init(this, "", "Umeng", 1, "");
    }

    private void initLogTools() {
        CrashHandler.getInstance().init(this);
    }

    private void initX5startup() {
        HashMap map = new HashMap();
        map.put(TbsCoreSettings.TBS_SETTINGS_USE_SPEEDY_CLASSLOADER, true);
        QbSdk.initTbsSettings(map);
    }

    private void chs_init_d0(Context context) {
        try {
            Class<?> cls = Class.forName("cn.ijiami.callm.m.Ce");
            cls.getDeclaredMethod("checkEmulator", Context.class).invoke(cls, context);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initLifeCycle() {
        ActivitLifecycleImpl activitLifecycleImpl = new ActivitLifecycleImpl();
        this.activitLifecycle = activitLifecycleImpl;
        registerActivityLifecycleCallbacks(activitLifecycleImpl);
    }

    private void chs_init_d1(Context context) {
        try {
            Class<?> cls = Class.forName("cn.ijiami.callm.j.H");
            cls.getDeclaredMethod("registerHijack", Context.class).invoke(cls, context);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        proxyLoadDEso(base);
        super.attachBaseContext(base);
        MultiDex.install(base);
    }
}
