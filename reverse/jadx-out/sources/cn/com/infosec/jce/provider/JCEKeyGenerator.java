package cn.com.infosec.jce.provider;

import cn.com.infosec.crypto.CipherKeyGenerator;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyGeneratorSpi;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCEKeyGenerator extends KeyGeneratorSpi {
    protected String algName;
    protected int defaultKeySize;
    protected CipherKeyGenerator engine;
    protected int keySize;
    protected boolean uninitialised;

    public static class Blowfish extends JCEKeyGenerator {
    }

    public static class CAST6 extends JCEKeyGenerator {
    }

    public static class DES extends JCEKeyGenerator {
    }

    public static class DESede extends JCEKeyGenerator {
        private boolean keySizeSet;

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JCEKeyGenerator, javax.crypto.KeyGeneratorSpi
        protected SecretKey engineGenerateKey() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JCEKeyGenerator, javax.crypto.KeyGeneratorSpi
        protected void engineInit(int i, SecureRandom secureRandom) {
        }
    }

    public static class DESede3 extends JCEKeyGenerator {
    }

    public static class GOST28147 extends JCEKeyGenerator {
    }

    public static class HC128 extends JCEKeyGenerator {
    }

    public static class HC256 extends JCEKeyGenerator {
    }

    public static class HMACSHA1 extends JCEKeyGenerator {
    }

    public static class HMACSHA224 extends JCEKeyGenerator {
    }

    public static class HMACSHA256 extends JCEKeyGenerator {
    }

    public static class HMACSHA384 extends JCEKeyGenerator {
    }

    public static class HMACSHA512 extends JCEKeyGenerator {
    }

    public static class HMACTIGER extends JCEKeyGenerator {
    }

    public static class IDEA extends JCEKeyGenerator {
    }

    public static class MD2HMAC extends JCEKeyGenerator {
    }

    public static class MD4HMAC extends JCEKeyGenerator {
    }

    public static class MD5HMAC extends JCEKeyGenerator {
    }

    public static class RC2 extends JCEKeyGenerator {
    }

    public static class RC4 extends JCEKeyGenerator {
    }

    public static class RC5 extends JCEKeyGenerator {
    }

    public static class RC564 extends JCEKeyGenerator {
    }

    public static class RC6 extends JCEKeyGenerator {
    }

    public static class RIPEMD128HMAC extends JCEKeyGenerator {
    }

    public static class RIPEMD160HMAC extends JCEKeyGenerator {
    }

    public static class Rijndael extends JCEKeyGenerator {
    }

    public static class Salsa20 extends JCEKeyGenerator {
    }

    public static class Serpent extends JCEKeyGenerator {
    }

    public static class Skipjack extends JCEKeyGenerator {
    }

    public static class TEA extends JCEKeyGenerator {
    }

    public static class Twofish extends JCEKeyGenerator {
    }

    public static class VMPC extends JCEKeyGenerator {
    }

    public static class VMPCKSA3 extends JCEKeyGenerator {
    }

    public static class XTEA extends JCEKeyGenerator {
    }

    /* JADX WARN: Invalid debug info offset */
    protected JCEKeyGenerator(String str, int i, CipherKeyGenerator cipherKeyGenerator) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.KeyGeneratorSpi
    protected SecretKey engineGenerateKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(int i, SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.KeyGeneratorSpi
    protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
    }
}
