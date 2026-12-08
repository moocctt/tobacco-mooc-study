package cn.com.infosec.util.base64;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class MyCharacterDecoder {
    protected abstract int bytesPerAtom();

    protected abstract int bytesPerLine();

    /* JADX WARN: Invalid debug info offset */
    protected void decodeAtom(InputStream inputStream, OutputStream outputStream, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void decodeBuffer(java.io.InputStream r4, java.io.OutputStream r5) {
        /*
            r3 = this;
            return
        L39:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.util.base64.MyCharacterDecoder.decodeBuffer(java.io.InputStream, java.io.OutputStream):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] decodeBuffer(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] decodeBuffer(String str) {
        return null;
    }

    protected void decodeBufferPrefix(InputStream inputStream, OutputStream outputStream) {
    }

    protected void decodeBufferSuffix(InputStream inputStream, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected int decodeLinePrefix(InputStream inputStream, OutputStream outputStream) {
        return 0;
    }

    protected void decodeLineSuffix(InputStream inputStream, OutputStream outputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected int readFully(InputStream inputStream, byte[] bArr, int i, int i2) {
        return 0;
    }
}
