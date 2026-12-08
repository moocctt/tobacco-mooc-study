package cn.com.infosec.crypto.params;

import cn.com.infosec.crypto.KeyGenerationParameters;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RSAKeyGenerationParameters extends KeyGenerationParameters {
    private int certainty;
    private BigInteger publicExponent;

    /* JADX WARN: Invalid debug info offset */
    public RSAKeyGenerationParameters(BigInteger bigInteger, SecureRandom secureRandom, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public int getCertainty() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getPublicExponent() {
        return null;
    }
}
