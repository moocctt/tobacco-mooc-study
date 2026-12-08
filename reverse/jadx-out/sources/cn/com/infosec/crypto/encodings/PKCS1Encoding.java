package cn.com.infosec.crypto.encodings;

import cn.com.infosec.crypto.AsymmetricBlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import java.security.PrivilegedAction;
import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS1Encoding implements AsymmetricBlockCipher {
    private static final int HEADER_LENGTH = 10;
    public static final String STRICT_LENGTH_ENABLED_PROPERTY = "cn.com.infosec.pkcs1.strict";
    private AsymmetricBlockCipher engine;
    private boolean forEncryption;
    private boolean forPrivateKey;
    private SecureRandom random;
    private boolean useStrictLength;

    /* JADX INFO: renamed from: cn.com.infosec.crypto.encodings.PKCS1Encoding$1, reason: invalid class name */
    class AnonymousClass1 implements PrivilegedAction {
        final /* synthetic */ PKCS1Encoding this$0;

        /* JADX WARN: Invalid debug info offset */
        AnonymousClass1(PKCS1Encoding pKCS1Encoding) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.PrivilegedAction
        public Object run() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS1Encoding(AsymmetricBlockCipher asymmetricBlockCipher) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] decodeBlock(byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] encodeBlock(byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private boolean useStrict() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.AsymmetricBlockCipher
    public int getInputBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.AsymmetricBlockCipher
    public int getOutputBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public AsymmetricBlockCipher getUnderlyingCipher() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.AsymmetricBlockCipher
    public void init(boolean z, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.AsymmetricBlockCipher
    public byte[] processBlock(byte[] bArr, int i, int i2) {
        return null;
    }
}
