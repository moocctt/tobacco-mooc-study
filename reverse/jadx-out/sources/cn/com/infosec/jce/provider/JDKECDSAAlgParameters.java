package cn.com.infosec.jce.provider;

import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class JDKECDSAAlgParameters extends AlgorithmParametersSpi {

    public static class SigAlgParameters extends JDKAlgorithmParameters {
        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded(String str) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(AlgorithmParameterSpec algorithmParameterSpec) {
        }

        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] bArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] bArr, String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected String engineToString() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected AlgorithmParameterSpec localEngineGetParameterSpec(Class cls) {
            return null;
        }
    }
}
