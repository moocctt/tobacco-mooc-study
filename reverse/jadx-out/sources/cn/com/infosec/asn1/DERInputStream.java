package cn.com.infosec.asn1;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DERInputStream extends FilterInputStream implements DERTags {
    /* JADX WARN: Invalid debug info offset */
    public DERInputStream(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x00cf
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected cn.com.infosec.asn1.DERObject buildObject(int r5, byte[] r6) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.asn1.DERInputStream.buildObject(int, byte[]):cn.com.infosec.asn1.DERObject");
    }

    /* JADX WARN: Invalid debug info offset */
    protected void readFully(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected int readLength() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObject readObject() {
        return null;
    }
}
