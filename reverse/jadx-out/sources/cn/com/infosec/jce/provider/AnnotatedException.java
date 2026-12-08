package cn.com.infosec.jce.provider;

import cn.com.infosec.jce.exception.ExtException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AnnotatedException extends Exception implements ExtException {
    private Throwable _underlyingException;

    /* JADX WARN: Invalid debug info offset */
    AnnotatedException(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    AnnotatedException(String str, Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.lang.Throwable, cn.com.infosec.jce.exception.ExtException
    public Throwable getCause() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    Throwable getUnderlyingException() {
        return null;
    }
}
