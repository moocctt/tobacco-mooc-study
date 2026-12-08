package cn.com.infosec.mobile.android.framework.crypto.impl;

import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import cn.com.infosec.mobile.android.framework.crypto.WrapedEncKeyByUser;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SoftImpl implements IHSM {
    private Map<String, byte[]> SM2priMap;
    private Map<String, PublicKey> SM2pubMap;
    private String alias;
    private Map<String, PrivateKey> priMap;
    private Map<String, PublicKey> pubMap;
    private String[] supportedSymAlg_GM;

    /* JADX WARN: Invalid debug info offset */
    private PrivateKey getRsaPrivateKey(String str, String str2, char[] cArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] asymDec(byte[] r3, java.lang.String r4, java.lang.String r5, char[] r6) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L20:
        L42:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.asymDec(byte[], java.lang.String, java.lang.String, char[]):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] asymEnc(byte[] r3, java.security.PublicKey r4) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L15:
        L3a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.asymEnc(byte[], java.security.PublicKey):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public void clearCache() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public java.security.PublicKey exportPublicKey(java.lang.String r6, java.lang.String r7, java.lang.String r8, int r9, char[] r10) {
        /*
            Method dump skipped, instruction units count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.exportPublicKey(java.lang.String, java.lang.String, java.lang.String, int, char[]):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public byte[][] genEncKeyPair(byte[] bArr, String str, int i, char[] cArr, String str2, String str3, String str4, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public byte[] genKEK(int i, String str, int i2, char[] cArr, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getSM2PrivateKey(String str, String str2, char[] cArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public String[] getSupportedSymAlg_GM() {
        return null;
    }

    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public void init() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public byte[] reWrapPrivKeyByKek(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, String str2, int i, String str3, char[] cArr) {
        return null;
    }

    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public void release() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public void setSupportedSymAlg_GM(String[] strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public byte[] sign(java.lang.String r8, int r9, char[] r10, byte[] r11, java.lang.String r12, java.lang.String r13) {
        /*
            r7 = this;
            r0 = 0
            return r0
        Laa:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.sign(java.lang.String, int, char[], byte[], java.lang.String, java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] signSM2(byte[] r2, java.security.PublicKey r3, byte[] r4, java.lang.String r5, java.lang.String r6) {
        /*
            r1 = this;
            r0 = 0
            return r0
        L45:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.signSM2(byte[], java.security.PublicKey, byte[], java.lang.String, java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] sm2Decrypt(byte[] r2, byte[] r3, java.lang.String r4) {
        /*
            r1 = this;
            r0 = 0
            return r0
        L17:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.sm2Decrypt(byte[], byte[], java.lang.String):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public boolean verify(byte[] r6, byte[] r7, java.security.PublicKey r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl.verify(byte[], byte[], java.security.PublicKey, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.mobile.android.framework.crypto.IHSM
    public WrapedEncKeyByUser wrapPrivKeyByUserPubKey(byte[] bArr, byte[] bArr2, String str, String str2, String str3, char[] cArr, PublicKey publicKey, String str4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] wrapSymKey(String str, int i, String str2, String str3) {
        return null;
    }
}
