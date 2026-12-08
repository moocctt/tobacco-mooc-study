package cn.com.infosec.util.base64;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class MyCharacterEncoder {
    protected PrintStream pStream;

    protected abstract int bytesPerAtom();

    protected abstract int bytesPerLine();

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.lang.String encode(byte[] r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L14:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.util.base64.MyCharacterEncoder.encode(byte[]):java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    public void encode(InputStream inputStream, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void encode(byte[] bArr, OutputStream outputStream) {
    }

    protected abstract void encodeAtom(OutputStream outputStream, byte[] bArr, int i, int i2);

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.lang.String encodeBuffer(byte[] r3) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L12:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.util.base64.MyCharacterEncoder.encodeBuffer(byte[]):java.lang.String");
    }

    /* JADX WARN: Invalid debug info offset */
    public void encodeBuffer(InputStream inputStream, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void encodeBuffer(byte[] bArr, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void encodeBufferPrefix(OutputStream outputStream) {
    }

    protected void encodeBufferSuffix(OutputStream outputStream) {
    }

    protected void encodeLinePrefix(OutputStream outputStream, int i) {
    }

    protected void encodeLineSuffix(OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected int readFully(InputStream inputStream, byte[] bArr) {
        return 0;
    }
}
