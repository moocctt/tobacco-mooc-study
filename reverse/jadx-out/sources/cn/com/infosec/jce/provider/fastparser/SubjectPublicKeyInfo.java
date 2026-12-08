package cn.com.infosec.jce.provider.fastparser;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SubjectPublicKeyInfo {
    private static byte[] rsaAlgByte = {42, -122, 72, -122, -9, 13, 1, 1, 1};
    private Item alg;
    private Item param;
    private Item pke;
    private Item pkn;

    /* JADX WARN: Invalid debug info offset */
    public SubjectPublicKeyInfo() {
    }

    /* JADX WARN: Invalid debug info offset */
    public SubjectPublicKeyInfo(byte[] bArr, Item item) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void parse(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getAlg() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getParam() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getPke() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getPkn() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0031
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.security.PublicKey getPublicKey(byte[] r8) {
        /*
            r7 = this;
            r0 = 0
            return r0
        L7e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.fastparser.SubjectPublicKeyInfo.getPublicKey(byte[]):java.security.PublicKey");
    }
}
