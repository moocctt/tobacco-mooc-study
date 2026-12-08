package cn.com.infosec.jce.provider;

import cn.com.infosec.crypto.StreamCipher;
import cn.com.infosec.crypto.params.ParametersWithIV;
import java.security.Key;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.spec.PBEParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCEStreamCipher extends WrapCipherSpi implements PBE {
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    static /* synthetic */ Class class$2;
    static /* synthetic */ Class class$3;
    private Class[] availableSpecs;
    private StreamCipher cipher;
    private int ivLength;
    private ParametersWithIV ivParam;
    private String pbeAlgorithm;
    private PBEParameterSpec pbeSpec;

    public static class Blowfish_CFB8 extends JCEStreamCipher {
    }

    public static class Blowfish_OFB8 extends JCEStreamCipher {
    }

    public static class DES_CFB8 extends JCEStreamCipher {
    }

    public static class DES_OFB8 extends JCEStreamCipher {
    }

    public static class DESede_CFB8 extends JCEStreamCipher {
    }

    public static class DESede_OFB8 extends JCEStreamCipher {
    }

    public static class HC128 extends JCEStreamCipher {
    }

    public static class HC256 extends JCEStreamCipher {
    }

    public static class IDEA_CFB8 extends JCEStreamCipher {
    }

    public static class IDEA_OFB8 extends JCEStreamCipher {
    }

    public static class PBEWithSHAAnd128BitRC4 extends JCEStreamCipher {
    }

    public static class PBEWithSHAAnd40BitRC4 extends JCEStreamCipher {
    }

    public static class RC4 extends JCEStreamCipher {
    }

    public static class Salsa20 extends JCEStreamCipher {
    }

    public static class Skipjack_CFB8 extends JCEStreamCipher {
    }

    public static class Skipjack_OFB8 extends JCEStreamCipher {
    }

    public static class Twofish_CFB8 extends JCEStreamCipher {
    }

    public static class Twofish_OFB8 extends JCEStreamCipher {
    }

    public static class VMPC extends JCEStreamCipher {
    }

    public static class VMPCKSA3 extends JCEStreamCipher {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected JCEStreamCipher(cn.com.infosec.crypto.BlockCipher r5, int r6) {
        /*
            r4 = this;
            return
        L13:
        L2f:
        L4a:
        L65:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEStreamCipher.<init>(cn.com.infosec.crypto.BlockCipher, int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected JCEStreamCipher(cn.com.infosec.crypto.StreamCipher r5, int r6) {
        /*
            r4 = this;
            return
        L13:
        L2f:
        L4a:
        L65:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEStreamCipher.<init>(cn.com.infosec.crypto.StreamCipher, int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] bArr, int i, int i2) {
        return null;
    }

    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected int engineGetKeySize(Key key) {
        return 0;
    }

    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected int engineGetOutputSize(int i) {
        return i;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected java.security.AlgorithmParameters engineGetParameters() {
        /*
            r2 = this;
            r0 = 0
            return r0
        L16:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEStreamCipher.engineGetParameters():java.security.AlgorithmParameters");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected void engineInit(int r5, java.security.Key r6, java.security.AlgorithmParameters r7, java.security.SecureRandom r8) {
        /*
            r4 = this;
            return
        L2b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEStreamCipher.engineInit(int, java.security.Key, java.security.AlgorithmParameters, java.security.SecureRandom):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected void engineInit(int r2, java.security.Key r3, java.security.SecureRandom r4) {
        /*
            r1 = this;
            return
        L5:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEStreamCipher.engineInit(int, java.security.Key, java.security.SecureRandom):void");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected void engineInit(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected void engineSetMode(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected void engineSetPadding(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected int engineUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.provider.WrapCipherSpi, javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] bArr, int i, int i2) {
        return null;
    }
}
