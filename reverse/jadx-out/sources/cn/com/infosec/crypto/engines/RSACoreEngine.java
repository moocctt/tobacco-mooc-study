package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.params.RSAKeyParameters;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class RSACoreEngine {
    private boolean forEncryption;
    private RSAKeyParameters key;

    /* JADX WARN: Invalid debug info offset */
    RSACoreEngine() {
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger convertInput(byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] convertOutput(BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getInputBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getOutputBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(boolean z, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger processBlock(BigInteger bigInteger) {
        return null;
    }
}
