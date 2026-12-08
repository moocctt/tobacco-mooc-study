package cn.com.infosec.jce.provider;

import com.facebook.stetho.dumpapp.Framer;
import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.KeySpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class JDKKeyFactory extends KeyFactorySpi {
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    static /* synthetic */ Class class$2;
    static /* synthetic */ Class class$3;
    static /* synthetic */ Class class$4;
    static /* synthetic */ Class class$5;
    static /* synthetic */ Class class$6;
    static /* synthetic */ Class class$7;
    static /* synthetic */ Class class$8;
    protected boolean elGamalFactory;
    public static final byte[] ALG_PARAMETER_SM2_INFOSEC = {6, 10, 42, -127, 28, -127, 69, -50, 61, 3, 1, 7};
    public static final byte[] ALG_PARAMETER_SM2_INFOSEC_NEW = {6, 8, 42, -127, 28, -49, 85, 1, -126, Framer.STDIN_FRAME_PREFIX};
    public static final byte[] ALG_PARAMETER_SM2_DETACH = {2, 1, 7};

    public static class DH extends JDKKeyFactory {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PublicKey engineGeneratePublic(KeySpec keySpec) {
            return null;
        }
    }

    public static class DSA extends JDKKeyFactory {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PublicKey engineGeneratePublic(KeySpec keySpec) {
            return null;
        }
    }

    public static class EC extends JDKKeyFactory {
        String algorithm;

        /* JADX WARN: Invalid debug info offset */
        public EC() {
        }

        /* JADX WARN: Invalid debug info offset */
        public EC(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected java.security.PrivateKey engineGeneratePrivate(java.security.spec.KeySpec r4) {
            /*
                r3 = this;
                r0 = 0
                return r0
            L18:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.EC.engineGeneratePrivate(java.security.spec.KeySpec):java.security.PrivateKey");
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected java.security.PublicKey engineGeneratePublic(java.security.spec.KeySpec r4) {
            /*
                r3 = this;
                r0 = 0
                return r0
            L1d:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.EC.engineGeneratePublic(java.security.spec.KeySpec):java.security.PublicKey");
        }
    }

    public static class ECDH extends EC {
    }

    public static class ECDHC extends EC {
    }

    public static class ECDSA extends EC {
    }

    public static class ECGOST3410 extends EC {
    }

    public static class ElGamal extends JDKKeyFactory {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PublicKey engineGeneratePublic(KeySpec keySpec) {
            return null;
        }
    }

    public static class GOST3410 extends JDKKeyFactory {
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PrivateKey engineGeneratePrivate(KeySpec keySpec) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PublicKey engineGeneratePublic(KeySpec keySpec) {
            return null;
        }
    }

    public static class RSA extends JDKKeyFactory {
        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected java.security.PrivateKey engineGeneratePrivate(java.security.spec.KeySpec r4) {
            /*
                r3 = this;
                r0 = 0
                return r0
            L10:
            L27:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.RSA.engineGeneratePrivate(java.security.spec.KeySpec):java.security.PrivateKey");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.jce.provider.JDKKeyFactory, java.security.KeyFactorySpi
        protected PublicKey engineGeneratePublic(KeySpec keySpec) {
            return null;
        }
    }

    public static class X509 extends JDKKeyFactory {
    }

    /* JADX WARN: Invalid debug info offset */
    static PrivateKey createPrivateKeyFromDERStream(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0046
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    static java.security.PrivateKey createPrivateKeyFromPrivateKeyInfo(cn.com.infosec.asn1.pkcs.PrivateKeyInfo r3) {
        /*
            r0 = 0
            return r0
        L7f:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.createPrivateKeyFromPrivateKeyInfo(cn.com.infosec.asn1.pkcs.PrivateKeyInfo):java.security.PrivateKey");
    }

    /* JADX WARN: Invalid debug info offset */
    static PublicKey createPublicKeyFromDERStream(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0062
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    static java.security.PublicKey createPublicKeyFromPublicKeyInfo(cn.com.infosec.asn1.x509.SubjectPublicKeyInfo r3) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.createPublicKeyFromPublicKeyInfo(cn.com.infosec.asn1.x509.SubjectPublicKeyInfo):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyFactorySpi
    protected java.security.PrivateKey engineGeneratePrivate(java.security.spec.KeySpec r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        Lf:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.engineGeneratePrivate(java.security.spec.KeySpec):java.security.PrivateKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyFactorySpi
    protected java.security.PublicKey engineGeneratePublic(java.security.spec.KeySpec r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        Lf:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.engineGeneratePublic(java.security.spec.KeySpec):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // java.security.KeyFactorySpi
    protected java.security.spec.KeySpec engineGetKeySpec(java.security.Key r10, java.lang.Class r11) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKKeyFactory.engineGetKeySpec(java.security.Key, java.lang.Class):java.security.spec.KeySpec");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.KeyFactorySpi
    protected Key engineTranslateKey(Key key) {
        return null;
    }
}
