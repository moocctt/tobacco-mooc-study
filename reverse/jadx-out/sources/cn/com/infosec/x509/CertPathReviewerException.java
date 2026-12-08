package cn.com.infosec.x509;

import cn.com.infosec.i18n.ErrorBundle;
import cn.com.infosec.i18n.LocalizedException;
import java.security.cert.CertPath;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertPathReviewerException extends LocalizedException {
    private CertPath certPath;
    private int index;

    /* JADX WARN: Invalid debug info offset */
    public CertPathReviewerException(ErrorBundle errorBundle) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertPathReviewerException(ErrorBundle errorBundle, Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertPathReviewerException(ErrorBundle errorBundle, Throwable th, CertPath certPath, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertPathReviewerException(ErrorBundle errorBundle, CertPath certPath, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertPath getCertPath() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getIndex() {
        return 0;
    }
}
