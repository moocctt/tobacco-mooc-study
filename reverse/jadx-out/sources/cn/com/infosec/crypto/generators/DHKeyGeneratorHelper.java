package cn.com.infosec.crypto.generators;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class DHKeyGeneratorHelper {
    private static final int MAX_ITERATIONS = 1000;
    static final DHKeyGeneratorHelper INSTANCE = new DHKeyGeneratorHelper();
    private static final BigInteger ZERO = BigInteger.valueOf(0);
    private static final BigInteger TWO = BigInteger.valueOf(2);

    /* JADX WARN: Invalid debug info offset */
    private DHKeyGeneratorHelper() {
    }

    /* JADX WARN: Invalid debug info offset */
    private BigInteger createInRange(BigInteger bigInteger, SecureRandom secureRandom) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    BigInteger calculatePrivate(BigInteger bigInteger, SecureRandom secureRandom, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    BigInteger calculatePublic(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        return null;
    }
}
