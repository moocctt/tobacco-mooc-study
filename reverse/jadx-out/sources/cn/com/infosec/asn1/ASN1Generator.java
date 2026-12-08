package cn.com.infosec.asn1;

import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ASN1Generator {
    protected OutputStream _out;

    /* JADX WARN: Invalid debug info offset */
    public ASN1Generator(OutputStream outputStream) {
    }

    public abstract OutputStream getRawOutputStream();
}
