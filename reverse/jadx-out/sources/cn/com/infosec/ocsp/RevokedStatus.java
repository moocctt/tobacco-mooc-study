package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.ocsp.RevokedInfo;
import java.util.Date;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RevokedStatus implements CertificateStatus {
    RevokedInfo info;

    /* JADX WARN: Invalid debug info offset */
    public RevokedStatus(RevokedInfo revokedInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RevokedStatus(Date date, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public int getRevocationReason() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public Date getRevocationTime() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean hasRevocationReason() {
        return false;
    }
}
