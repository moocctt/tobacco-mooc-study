package cn.com.infosec.crypto.params;

import cn.com.infosec.crypto.CipherParameters;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ParametersWithRandom implements CipherParameters {
    private CipherParameters parameters;
    private SecureRandom random;

    /* JADX WARN: Invalid debug info offset */
    public ParametersWithRandom(CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    public ParametersWithRandom(CipherParameters cipherParameters, SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CipherParameters getParameters() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public SecureRandom getRandom() {
        return null;
    }
}
