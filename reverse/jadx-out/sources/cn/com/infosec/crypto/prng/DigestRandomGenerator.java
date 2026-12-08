package cn.com.infosec.crypto.prng;

import cn.com.infosec.crypto.Digest;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DigestRandomGenerator implements RandomGenerator {
    private long counter;
    private Digest digest;
    private byte[] state;

    /* JADX WARN: Invalid debug info offset */
    public DigestRandomGenerator(Digest digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void digestDoFinal(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void digestUpdate(long j) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void digestUpdate(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void addSeedMaterial(long r5) {
        /*
            r4 = this;
            return
        L8:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.crypto.prng.DigestRandomGenerator.addSeedMaterial(long):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void addSeedMaterial(byte[] r1) {
        /*
            r0 = this;
            return
        L6:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.crypto.prng.DigestRandomGenerator.addSeedMaterial(byte[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void nextBytes(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.crypto.prng.RandomGenerator
    public void nextBytes(byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            return
        L40:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.crypto.prng.DigestRandomGenerator.nextBytes(byte[], int, int):void");
    }
}
