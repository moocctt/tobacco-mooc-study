package cn.com.infosec.crypto.params;

import cn.com.infosec.crypto.CipherParameters;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RSABlindingParameters implements CipherParameters {
    private BigInteger blindingFactor;
    private RSAKeyParameters publicKey;

    /* JADX WARN: Invalid debug info offset */
    public RSABlindingParameters(RSAKeyParameters rSAKeyParameters, BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getBlindingFactor() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public RSAKeyParameters getPublicKey() {
        return null;
    }
}
