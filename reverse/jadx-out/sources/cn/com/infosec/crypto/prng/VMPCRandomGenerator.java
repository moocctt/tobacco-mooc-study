package cn.com.infosec.crypto.prng;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class VMPCRandomGenerator implements RandomGenerator {
    private byte[] P;
    private byte n;
    private byte s;

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void addSeedMaterial(long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void nextBytes(byte[] r8, int r9, int r10) {
        /*
            r7 = this;
            return
        L3b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.crypto.prng.VMPCRandomGenerator.nextBytes(byte[], int, int):void");
    }
}
