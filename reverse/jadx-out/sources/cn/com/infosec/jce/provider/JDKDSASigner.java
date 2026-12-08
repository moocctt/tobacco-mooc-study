package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.x509.X509ObjectIdentifiers;
import cn.com.infosec.crypto.DSA;
import cn.com.infosec.crypto.Digest;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JDKDSASigner extends SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private Digest digest;
    private SecureRandom random;
    private DSA signer;

    private static class NullDigest implements Digest {
        private ByteArrayOutputStream bOut;

        /* JADX WARN: Invalid debug info offset */
        private NullDigest() {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ NullDigest(NullDigest nullDigest) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public int doFinal(byte[] bArr, int i) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public String getAlgorithmName() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public int getDigestSize() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public void reset() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public void update(byte b) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.crypto.Digest
        public void update(byte[] bArr, int i, int i2) {
        }
    }

    public static class dsa224 extends JDKDSASigner {
    }

    public static class dsa256 extends JDKDSASigner {
    }

    public static class dsa384 extends JDKDSASigner {
    }

    public static class dsa512 extends JDKDSASigner {
    }

    public static class ecDSA extends JDKDSASigner {
    }

    public static class ecDSA224 extends JDKDSASigner {
    }

    public static class ecDSA256 extends JDKDSASigner {
    }

    public static class ecDSA384 extends JDKDSASigner {
    }

    public static class ecDSA512 extends JDKDSASigner {
    }

    public static class ecDSARipeMD160 extends JDKDSASigner {
    }

    public static class ecNR extends JDKDSASigner {
    }

    public static class ecNR224 extends JDKDSASigner {
    }

    public static class ecNR256 extends JDKDSASigner {
    }

    public static class ecNR384 extends JDKDSASigner {
    }

    public static class ecNR512 extends JDKDSASigner {
    }

    public static class noneDSA extends JDKDSASigner {
    }

    public static class stdDSA extends JDKDSASigner {
    }

    /* JADX WARN: Invalid debug info offset */
    protected JDKDSASigner(Digest digest, DSA dsa) {
    }

    /* JADX WARN: Invalid debug info offset */
    private BigInteger[] derDecode(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] derEncode(BigInteger bigInteger, BigInteger bigInteger2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey privateKey, SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.SignatureSpi
    protected void engineInitVerify(java.security.PublicKey r3) {
        /*
            r2 = this;
            return
        L48:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKDSASigner.engineInitVerify(java.security.PublicKey):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String str, Object obj) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.SignatureSpi
    protected byte[] engineSign() {
        /*
            r3 = this;
            r0 = 0
            return r0
        L1e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKDSASigner.engineSign():byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] r5) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L1e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKDSASigner.engineVerify(byte[]):boolean");
    }
}
