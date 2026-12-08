package com.zxy.studentapp.business.db;

import com.cordova.utils.BasePlugin;
import com.zxy.studentapp.business.db.dao.GlobalDao;
import com.zxy.studentapp.business.db.dao.StorageDao;
import org.apache.cordova.CordovaArgs;
import org.apache.cordova.CordovaInterface;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class NativeCacheController {
    private BasePlugin plugin;

    public NativeCacheController(BasePlugin plugin, CordovaInterface cordova) {
        this.plugin = plugin;
    }

    public void getGlobal(CordovaArgs cordovaArgs) {
        this.plugin.sendMessageToJS(new GlobalDao().get());
    }

    public void saveGlobal(CordovaArgs cordovaArgs) {
        new GlobalDao().set(cordovaArgs.optString(0));
    }

    public void saveStorage(CordovaArgs cordovaArgs) {
        new StorageDao().set(cordovaArgs.optString(0));
    }

    public void getStorage(CordovaArgs cordovaArgs) {
        this.plugin.sendMessageToJS(new StorageDao().get());
    }
}
