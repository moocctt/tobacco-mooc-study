package cn.com.infosec.jce.exception;

import java.security.cert.CertPath;
import java.security.cert.CertPathValidatorException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ExtCertPathValidatorException extends CertPathValidatorException implements ExtException {
    private Throwable cause;

    /* JADX WARN: Invalid debug info offset */
    public ExtCertPathValidatorException(String str, Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    public ExtCertPathValidatorException(String str, Throwable th, CertPath certPath, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.lang.Throwable, cn.com.infosec.jce.exception.ExtException
    public Throwable getCause() {
        return null;
    }
}
