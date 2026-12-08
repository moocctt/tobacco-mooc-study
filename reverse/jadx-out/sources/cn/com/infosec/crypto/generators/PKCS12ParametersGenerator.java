package cn.com.infosec.crypto.generators;

import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.Digest;
import cn.com.infosec.crypto.PBEParametersGenerator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS12ParametersGenerator extends PBEParametersGenerator {
    public static final int IV_MATERIAL = 2;
    public static final int KEY_MATERIAL = 1;
    public static final int MAC_MATERIAL = 3;
    private Digest digest;
    private int u;
    private int v;

    /* JADX WARN: Invalid debug info offset */
    public PKCS12ParametersGenerator(Digest digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void adjust(byte[] bArr, int i, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] generateDerivedKey(int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedMacParameters(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.PBEParametersGenerator
    public CipherParameters generateDerivedParameters(int i, int i2) {
        return null;
    }
}
