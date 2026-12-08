package cn.com.infosec.util.encoders;

import java.io.OutputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class HexEncoder implements Encoder {
    protected final byte[] decodingTable;
    protected final byte[] encodingTable;

    /* JADX WARN: Invalid debug info offset */
    private boolean ignore(char c) {
        return false;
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
