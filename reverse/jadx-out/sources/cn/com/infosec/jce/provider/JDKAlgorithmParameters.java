package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.pkcs.PKCS12PBEParams;
import cn.com.infosec.jce.spec.ElGamalParameterSpec;
import cn.com.infosec.jce.spec.GOST3410ParameterSpec;
import cn.com.infosec.jce.spec.IESParameterSpec;
import java.security.AlgorithmParametersSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.DSAParameterSpec;
import java.security.spec.PSSParameterSpec;
import javax.crypto.spec.DHParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class JDKAlgorithmParameters extends AlgorithmParametersSpi {
    static /* synthetic */ Class class$0;
    static /* synthetic */ Class class$1;
    static /* synthetic */ Class class$2;
    static /* synthetic */ Class class$3;
    static /* synthetic */ Class class$4;
    static /* synthetic */ Class class$5;
    static /* synthetic */ Class class$6;
    static /* synthetic */ Class class$7;
    static /* synthetic */ Class class$8;
    static /* synthetic */ Class class$9;

    public static class DH extends JDKAlgorithmParameters {
        DHParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0021
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r6 = this;
                r0 = 0
                return r0
            L2c:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DH.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r5) {
            /*
                r4 = this;
                return
            L40:
            L46:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DH.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DH.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class DSA extends JDKAlgorithmParameters {
        DSAParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0021
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r6 = this;
                r0 = 0
                return r0
            L2c:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DSA.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r5) {
            /*
                r4 = this;
                return
            L26:
            L2c:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DSA.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.DSA.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class ElGamal extends JDKAlgorithmParameters {
        ElGamalParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001b
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r5 = this;
                r0 = 0
                return r0
            L26:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.ElGamal.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r4) {
            /*
                r3 = this;
                return
            L22:
            L28:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.ElGamal.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r3) {
            /*
                r2 = this;
                r0 = 0
                return r0
            Ld:
            L2a:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.ElGamal.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class GOST3410 extends JDKAlgorithmParameters {
        GOST3410ParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0030
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r7 = this;
                r0 = 0
                return r0
            L3b:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.GOST3410.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r3) {
            /*
                r2 = this;
                return
            L14:
            L1a:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.GOST3410.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.GOST3410.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class IDEAAlgorithmParameters extends JDKAlgorithmParameters {
        private byte[] iv;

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

        /* JADX WARN: Invalid debug info offset */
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IDEAAlgorithmParameters.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class IES extends JDKAlgorithmParameters {
        IESParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r5 = this;
                r0 = 0
                return r0
            L49:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IES.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r6) {
            /*
                r5 = this;
                return
            L38:
            L3e:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IES.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IES.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class IVAlgorithmParameters extends JDKAlgorithmParameters {
        private byte[] iv;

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

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] bArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000b
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r3, java.lang.String r4) {
            /*
                r2 = this;
                return
            L19:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IVAlgorithmParameters.engineInit(byte[], java.lang.String):void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.AlgorithmParametersSpi
        protected String engineToString() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.IVAlgorithmParameters.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class OAEP extends JDKAlgorithmParameters {
        OAEPParameterSpec currentSpec;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x005c
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r8 = this;
                r0 = 0
                return r0
            L67:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.OAEP.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r7) {
            /*
                r6 = this;
                return
            L60:
            L66:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.OAEP.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.OAEP.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class PKCS12PBE extends JDKAlgorithmParameters {
        PKCS12PBEParams params;

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected byte[] engineGetEncoded() {
            /*
                r4 = this;
                r0 = 0
                return r0
            L14:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.PKCS12PBE.engineGetEncoded():byte[]");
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

        /* JADX WARN: Invalid debug info offset */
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r3) {
            /*
                r2 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.PKCS12PBE.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class PSS extends JDKAlgorithmParameters {
        PSSParameterSpec currentSpec;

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

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0007
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.AlgorithmParametersSpi
        protected void engineInit(byte[] r9) {
            /*
                r8 = this;
                return
            L64:
            L6a:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.PSS.engineInit(byte[]):void");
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r2) {
            /*
                r1 = this;
                r0 = 0
                return r0
            Ld:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.PSS.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    public static class RC2AlgorithmParameters extends JDKAlgorithmParameters {
        private short[] ekb;
        private byte[] iv;
        private int parameterVersion;
        private short[] table;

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

        /* JADX WARN: Invalid debug info offset */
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
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.jce.provider.JDKAlgorithmParameters
        protected java.security.spec.AlgorithmParameterSpec localEngineGetParameterSpec(java.lang.Class r3) {
            /*
                r2 = this;
                r0 = 0
                return r0
            Ld:
            L48:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JDKAlgorithmParameters.RC2AlgorithmParameters.localEngineGetParameterSpec(java.lang.Class):java.security.spec.AlgorithmParameterSpec");
        }
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.AlgorithmParametersSpi
    protected AlgorithmParameterSpec engineGetParameterSpec(Class cls) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected boolean isASN1FormatString(String str) {
        return false;
    }

    protected abstract AlgorithmParameterSpec localEngineGetParameterSpec(Class cls);
}
