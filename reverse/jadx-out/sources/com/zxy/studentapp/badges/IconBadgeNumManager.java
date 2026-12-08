package com.zxy.studentapp.badges;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class IconBadgeNumManager implements IconBadgeNumModel {
    private static final String NOT_SUPPORT_LAUNCHER = "not support your launcher [ default launcher is null ]";
    private static final String NOT_SUPPORT_LAUNCHER_ = "not support ";
    private static final String NOT_SUPPORT_MANUFACTURER_ = "not support ";
    private static final String NOT_SUPPORT_PHONE = "not support your phone [ Build.MANUFACTURER is null ]";
    private LauncherHelper launcherHelper = new LauncherHelper();
    private Map<String, IconBadgeNumModel> iconBadgeNumModelMap = new HashMap();

    @Override // com.zxy.studentapp.badges.IconBadgeNumModel
    public Notification setIconBadgeNum(Context context, Notification notification, int count) throws Exception {
        return getSetIconBadgeNumModel(context).setIconBadgeNum(context, notification, count);
    }

    @Deprecated
    private IconBadgeNumModel getIconBadgeNumModelByManufacturer() throws Exception {
        if (TextUtils.isEmpty(Build.MANUFACTURER)) {
            throw new Exception(NOT_SUPPORT_PHONE);
        }
        String lowerCase = Build.MANUFACTURER.toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase) {
            case "google":
                return new GoogleModelImpl();
            case "huawei":
                return new GoogleModelImpl();
            case "xiaomi":
                return new XiaoMiModelImpl();
            case "oppo":
                return new OPPOModelImpl();
            case "vivo":
                return new VIVOModelImpl();
            case "meizu":
                return new MeizuModelImpl();
            case "samsung":
                return new SamsungModelImpl();
            default:
                throw new Exception("not support " + Build.MANUFACTURER);
        }
    }

    private IconBadgeNumModel getIconBadgeNumModelByLauncher(String launcherType) throws Exception {
        launcherType.hashCode();
        switch (launcherType) {
            case "google":
                return new GoogleModelImpl();
            case "huawei":
                return new HuaWeiModelImpl();
            case "xiaomi":
                return new XiaoMiModelImpl();
            case "oppo":
                return new OPPOModelImpl();
            case "vivo":
                return new VIVOModelImpl();
            case "meizu":
                return new MeizuModelImpl();
            case "samsung":
                return new SamsungModelImpl();
            default:
                throw new Exception("not support " + launcherType);
        }
    }

    private IconBadgeNumModel getSetIconBadgeNumModel(Context context) throws Exception {
        String launcherPackageName = this.launcherHelper.getLauncherPackageName(context);
        if (TextUtils.isEmpty(launcherPackageName)) {
            throw new Exception(NOT_SUPPORT_LAUNCHER);
        }
        String launcherTypeByName = this.launcherHelper.getLauncherTypeByName(launcherPackageName);
        if (TextUtils.isEmpty(launcherTypeByName)) {
            throw new Exception("not support " + launcherPackageName);
        }
        if (this.iconBadgeNumModelMap.containsKey(launcherTypeByName)) {
            return this.iconBadgeNumModelMap.get(launcherTypeByName);
        }
        IconBadgeNumModel iconBadgeNumModelByLauncher = getIconBadgeNumModelByLauncher(launcherTypeByName);
        this.iconBadgeNumModelMap.put(launcherTypeByName, iconBadgeNumModelByLauncher);
        return iconBadgeNumModelByLauncher;
    }
}
