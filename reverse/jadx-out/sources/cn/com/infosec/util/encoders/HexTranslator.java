package cn.com.infosec.util.encoders;

import com.facebook.stetho.dumpapp.Framer;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class HexTranslator implements Translator {
    private static final byte[] hexTable = {48, Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.encoders.Translator
    public int decode(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.encoders.Translator
    public int encode(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return 0;
    }

    @Override // cn.com.infosec.util.encoders.Translator
    public int getDecodedBlockSize() {
        return 1;
    }

    @Override // cn.com.infosec.util.encoders.Translator
    public int getEncodedBlockSize() {
        return 2;
    }
}
