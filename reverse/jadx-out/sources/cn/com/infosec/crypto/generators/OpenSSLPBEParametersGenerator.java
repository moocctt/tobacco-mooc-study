package cn.com.infosec.crypto.generators;

import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.Digest;
import cn.com.infosec.crypto.PBEParametersGenerator;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OpenSSLPBEParametersGenerator extends PBEParametersGenerator {
    private Digest digest;

    /* JADX WARN: Invalid debug info offset */
    private byte[] generateDerivedKey(int i) {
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

    /* JADX WARN: Invalid debug info offset */
    public void init(byte[] bArr, byte[] bArr2) {
    }
}
