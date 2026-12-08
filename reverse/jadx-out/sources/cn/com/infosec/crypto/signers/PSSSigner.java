package cn.com.infosec.crypto.signers;

import cn.com.infosec.crypto.AsymmetricBlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.Digest;
import cn.com.infosec.crypto.Signer;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PSSSigner implements Signer {
    public static final byte TRAILER_IMPLICIT = -68;
    private byte[] block;
    private AsymmetricBlockCipher cipher;
    private Digest digest;
    private int emBits;
    private int hLen;
    private byte[] mDash;
    private SecureRandom random;
    private int sLen;
    private byte[] salt;
    private byte trailer;

    /* JADX WARN: Invalid debug info offset */
    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PSSSigner(AsymmetricBlockCipher asymmetricBlockCipher, Digest digest, int i, byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void ItoOSP(int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void clearBlock(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] maskGeneratorFunction1(byte[] bArr, int i, int i2, int i3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Signer
    public byte[] generateSignature() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Signer
    public void init(boolean z, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Signer
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Signer
    public void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Signer
    public void update(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.crypto.Signer
    public boolean verifySignature(byte[] r7) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.crypto.signers.PSSSigner.verifySignature(byte[]):boolean");
    }
}
