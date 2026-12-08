package cn.com.infosec.openssl;

import cn.com.infosec.jce.PKCS10CertificationRequest;
import cn.com.infosec.jce.spec.ECNamedCurveParameterSpec;
import cn.com.infosec.x509.X509AttributeCertificate;
import java.io.BufferedReader;
import java.io.Reader;
import java.security.KeyPair;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PEMReader extends BufferedReader {
    private final PasswordFinder pFinder;
    private final String provider;

    /* JADX WARN: Invalid debug info offset */
    public PEMReader(Reader reader) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PEMReader(Reader reader, PasswordFinder passwordFinder) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PEMReader(Reader reader, PasswordFinder passwordFinder, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    private X509AttributeCertificate readAttributeCertificate(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] readBytes(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.cert.X509CRL readCRL(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L18:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readCRL(java.lang.String):java.security.cert.X509CRL");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.cert.X509Certificate readCertificate(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L18:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readCertificate(java.lang.String):java.security.cert.X509Certificate");
    }

    /* JADX WARN: Invalid debug info offset */
    private PKCS10CertificationRequest readCertificateRequest(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private ECNamedCurveParameterSpec readECParameters(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:6:0x006d
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    private java.security.KeyPair readECPrivateKey(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L58:
        L6d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readECPrivateKey(java.lang.String):java.security.KeyPair");
    }

    /* JADX WARN: Invalid debug info offset */
    private KeyPair readKeyPair(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0029
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.asn1.cms.ContentInfo readPKCS7(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L37:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readPKCS7(java.lang.String):cn.com.infosec.asn1.cms.ContentInfo");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0017
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.PublicKey readPublicKey(java.lang.String r5) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L24:
        L3a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readPublicKey(java.lang.String):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0028
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.security.PublicKey readRSAPublicKey(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L33:
        L4c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readRSAPublicKey(java.lang.String):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0098
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.lang.Object readObject() {
        /*
            Method dump skipped, instruction units count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.openssl.PEMReader.readObject():java.lang.Object");
    }
}
