package cn.com.infosec.crypto.engines;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public final class CAST6Engine extends CAST5Engine {
    protected static final int BLOCK_SIZE = 16;
    protected static final int ROUNDS = 12;
    protected int[] _Km;
    protected int[] _Kr;
    protected int[] _Tm;
    protected int[] _Tr;
    private int[] _workingKey;

    /* JADX WARN: Invalid debug info offset */
    protected final void CAST_Decipher(int i, int i2, int i3, int i4, int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected final void CAST_Encipher(int i, int i2, int i3, int i4, int[] iArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.engines.CAST5Engine
    protected int decryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.engines.CAST5Engine
    protected int encryptBlock(byte[] bArr, int i, byte[] bArr2, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.engines.CAST5Engine, cn.com.infosec.crypto.BlockCipher
    public String getAlgorithmName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.engines.CAST5Engine, cn.com.infosec.crypto.BlockCipher
    public int getBlockSize() {
        return 0;
    }

    @Override // cn.com.infosec.crypto.engines.CAST5Engine, cn.com.infosec.crypto.BlockCipher
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.engines.CAST5Engine
    protected void setKey(byte[] bArr) {
    }
}
