package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.StreamCipher;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class VMPCEngine implements StreamCipher {
    protected byte[] P;
    protected byte n;
    protected byte s;
    protected byte[] workingIV;
    protected byte[] workingKey;

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.StreamCipher
    public String getAlgorithmName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.StreamCipher
    public void init(boolean z, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected void initKey(byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.StreamCipher
    public void processBytes(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.StreamCipher
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.StreamCipher
    public byte returnByte(byte b) {
        return (byte) 0;
    }
}
