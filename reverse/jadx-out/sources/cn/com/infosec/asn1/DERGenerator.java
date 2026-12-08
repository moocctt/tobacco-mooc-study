package cn.com.infosec.asn1;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class DERGenerator extends ASN1Generator {
    private boolean _isExplicit;
    private int _tagNo;
    private boolean _tagged;

    /* JADX WARN: Invalid debug info offset */
    protected DERGenerator(OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERGenerator(OutputStream outputStream, int i, boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void writeLength(OutputStream outputStream, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    void writeDEREncoded(int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    void writeDEREncoded(OutputStream outputStream, int i, InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    void writeDEREncoded(OutputStream outputStream, int i, byte[] bArr) {
    }
}
