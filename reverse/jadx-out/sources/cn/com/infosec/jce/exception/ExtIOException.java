package cn.com.infosec.jce.exception;

import java.io.IOException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ExtIOException extends IOException implements ExtException {
    private Throwable cause;

    /* JADX WARN: Invalid debug info offset */
    public ExtIOException(String str, Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.lang.Throwable, cn.com.infosec.jce.exception.ExtException
    public Throwable getCause() {
        return null;
    }
}
