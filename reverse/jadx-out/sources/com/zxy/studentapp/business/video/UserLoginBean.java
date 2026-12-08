package com.zxy.studentapp.business.video;

import org.litepal.annotation.Column;
import org.litepal.crud.DataSupport;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class UserLoginBean extends DataSupport {
    private boolean isFirst;

    @Column(unique = true)
    private String userid;

    /* JADX WARN: Invalid debug info offset */
    public UserLoginBean(String userid) {
    }

    /* JADX WARN: Invalid debug info offset */
    public String getUserid() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isFirst() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setFirst(boolean first) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setUserid(String userid) {
    }
}
