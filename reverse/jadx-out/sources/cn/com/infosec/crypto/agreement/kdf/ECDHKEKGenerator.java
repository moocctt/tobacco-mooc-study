package cn.com.infosec.crypto.agreement.kdf;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.crypto.DerivationFunction;
import cn.com.infosec.crypto.DerivationParameters;
import cn.com.infosec.crypto.Digest;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ECDHKEKGenerator implements DerivationFunction {
    private DERObjectIdentifier algorithm;
    private DerivationFunction kdf;
    private int keySize;
    private byte[] z;

    /* JADX WARN: Invalid debug info offset */
    public ECDHKEKGenerator(Digest digest) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] integerToBytes(int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.DerivationFunction
    public int generateBytes(byte[] bArr, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.DerivationFunction
    public Digest getDigest() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.DerivationFunction
    public void init(DerivationParameters derivationParameters) {
    }
}
