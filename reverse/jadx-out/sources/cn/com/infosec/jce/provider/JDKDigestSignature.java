package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x509.X509ObjectIdentifiers;
import cn.com.infosec.crypto.AsymmetricBlockCipher;
import cn.com.infosec.crypto.Digest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JDKDigestSignature extends SignatureSpi implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
    private AlgorithmIdentifier algId;
    private AsymmetricBlockCipher cipher;
    private Digest digest;

    public static class MD2WithRSAEncryption extends JDKDigestSignature {
    }

    public static class MD4WithRSAEncryption extends JDKDigestSignature {
    }

    public static class MD5WithRSAEncryption extends JDKDigestSignature {
    }

    public static class RIPEMD128WithRSAEncryption extends JDKDigestSignature {
    }

    public static class RIPEMD160WithRSAEncryption extends JDKDigestSignature {
    }

    public static class RIPEMD256WithRSAEncryption extends JDKDigestSignature {
    }

    public static class SHA1WithRSAEncryption extends JDKDigestSignature {
    }

    public static class SHA224WithRSAEncryption extends JDKDigestSignature {
    }

    public static class SHA256WithRSAEncryption extends JDKDigestSignature {
    }

    public static class SHA384WithRSAEncryption extends JDKDigestSignature {
    }

    public static class SHA512WithRSAEncryption extends JDKDigestSignature {
    }

    /* JADX WARN: Invalid debug info offset */
    protected JDKDigestSignature(DERObjectIdentifier dERObjectIdentifier, Digest digest, AsymmetricBlockCipher asymmetricBlockCipher) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] derEncode(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private String getType(Object obj) {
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
    protected void engineInitVerify(PublicKey publicKey) {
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
            r4 = this;
            r0 = 0
            return r0
        L1a:
        L25:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKDigestSignature.engineSign():byte[]");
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
    protected boolean engineVerify(byte[] r10) {
        /*
            r9 = this;
            r0 = 0
            return r0
        L89:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKDigestSignature.engineVerify(byte[]):boolean");
    }
}
