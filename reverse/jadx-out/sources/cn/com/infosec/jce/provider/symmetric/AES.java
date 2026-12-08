package cn.com.infosec.jce.provider.symmetric;

import cn.com.infosec.jce.provider.JCEBlockCipher;
import cn.com.infosec.jce.provider.JCEKeyGenerator;
import cn.com.infosec.jce.provider.JDKAlgorithmParameterGenerator;
import cn.com.infosec.jce.provider.JDKAlgorithmParameters;
import cn.com.infosec.jce.provider.WrapCipherSpi;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public final class AES {

    public static class AlgParamGen extends JDKAlgorithmParameterGenerator {
        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0014
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParameterGeneratorSpi
        protected java.security.AlgorithmParameters engineGenerateParameters() {
            /*
                r3 = this;
                r0 = 0
                return r0
            L25:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.symmetric.AES.AlgParamGen.engineGenerateParameters():java.security.AlgorithmParameters");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParameterGeneratorSpi
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        }
    }

    public static class AlgParams extends JDKAlgorithmParameters.IVAlgorithmParameters {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters.IVAlgorithmParameters, java.security.AlgorithmParametersSpi
        protected String engineToString() {
            return null;
        }
    }

    public static class CBC extends JCEBlockCipher {
    }

    public static class CFB extends JCEBlockCipher {
    }

    public static class ECB extends JCEBlockCipher {
    }

    public static class KeyGen extends JCEKeyGenerator {
        /* JADX WARN: Invalid debug info offset */
        public KeyGen() {
        }

        /* JADX WARN: Invalid debug info offset */
        public KeyGen(int i) {
        }
    }

    public static class KeyGen128 extends KeyGen {
    }

    public static class KeyGen192 extends KeyGen {
    }

    public static class KeyGen256 extends KeyGen {
    }

    public static class OFB extends JCEBlockCipher {
    }

    public static class RFC3211Wrap extends WrapCipherSpi {
    }

    public static class Wrap extends WrapCipherSpi {
    }

    /* JADX WARN: Invalid debug info offset */
    private AES() {
    }
}
