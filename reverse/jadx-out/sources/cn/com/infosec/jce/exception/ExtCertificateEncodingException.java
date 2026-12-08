package cn.com.infosec.jce.exception;

import java.security.cert.CertificateEncodingException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ExtCertificateEncodingException extends CertificateEncodingException implements ExtException {
    private Throwable cause;

    /* JADX WARN: Invalid debug info offset */
    public ExtCertificateEncodingException(String str, Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.lang.Throwable, cn.com.infosec.jce.exception.ExtException
    public Throwable getCause() {
        return null;
    }
}
