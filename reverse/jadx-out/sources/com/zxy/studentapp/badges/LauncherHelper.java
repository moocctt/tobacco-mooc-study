package com.zxy.studentapp.badges;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.baidu.idl.face.platform.FaceEnvironment;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class LauncherHelper {
    public static final String GOOGLE = "google";
    public static final String HUAWEI = "huawei";
    public static final String MEIZU = "meizu";
    public static final String OPPO = "oppo";
    public static final String SAMSUNG = "samsung";
    public static final String VIVO = "vivo";
    public static final String XIAOMI = "xiaomi";
    private static Map<String, String> launcherMap;

    static {
        HashMap map = new HashMap();
        launcherMap = map;
        map.put("com.huawei.android.launcher", "huawei");
        launcherMap.put("com.miui.home", "xiaomi");
        launcherMap.put("com.sec.android.app.launcher", "samsung");
        launcherMap.put("com.google.android.apps.nexuslauncher", "google");
    }

    public String getLauncherTypeByName(String launcherName) {
        return launcherMap.get(launcherName);
    }

    public String getLauncherPackageName(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.HOME");
        ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(intent, 0);
        if (resolveInfoResolveActivity.activityInfo == null || resolveInfoResolveActivity.activityInfo.packageName.equals(FaceEnvironment.OS)) {
            return null;
        }
        return resolveInfoResolveActivity.activityInfo.packageName;
    }
}
