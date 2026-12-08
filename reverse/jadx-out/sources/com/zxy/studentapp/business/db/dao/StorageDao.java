package com.zxy.studentapp.business.db.dao;

import com.zxy.studentapp.business.db.bean.StorageInfo;
import org.litepal.crud.DataSupport;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class StorageDao {
    public void set(String storageInfo) {
        StorageInfo storageInfo2 = (StorageInfo) DataSupport.findFirst(StorageInfo.class);
        if (storageInfo2 != null) {
            storageInfo2.setInfo(storageInfo);
            storageInfo2.save();
        } else {
            StorageInfo storageInfo3 = new StorageInfo();
            storageInfo3.setInfo(storageInfo);
            storageInfo3.save();
        }
    }

    public String get() {
        StorageInfo storageInfo = (StorageInfo) DataSupport.findFirst(StorageInfo.class);
        return storageInfo != null ? storageInfo.getInfo() : "";
    }
}
