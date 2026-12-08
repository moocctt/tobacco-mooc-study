package com.zxy.studentapp.business.db.bean;

import org.litepal.crud.DataSupport;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class StorageInfo extends DataSupport {
    private String info;

    public String getInfo() {
        return this.info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String toString() {
        return "StorageInfo{info='" + this.info + "'}";
    }
}
