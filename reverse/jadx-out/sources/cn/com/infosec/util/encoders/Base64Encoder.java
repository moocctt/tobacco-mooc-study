package cn.com.infosec.util.encoders;

import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Base64Encoder implements Encoder {
    protected final byte[] decodingTable;
    protected final byte[] encodingTable;
    protected byte padding;

    /* JADX WARN: Invalid debug info offset */
    private int decodeLastBlock(OutputStream outputStream, char c, char c2, char c3, char c4) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean ignore(char c) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    private int nextI(String str, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    private int nextI(byte[] bArr, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.encoders.Encoder
    public int decode(String str, OutputStream outputStream) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.encoders.Encoder
    public int decode(byte[] bArr, int i, int i2, OutputStream outputStream) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.encoders.Encoder
    public int encode(byte[] bArr, int i, int i2, OutputStream outputStream) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    protected void initialiseDecodingTable() {
    }
}
