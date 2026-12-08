package cn.com.infosec.x509;

import cn.com.infosec.asn1.x509.CertificatePair;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509CertificatePair {
    private X509Certificate forward;
    private X509Certificate reverse;

    /* JADX WARN: Invalid debug info offset */
    public X509CertificatePair(CertificatePair certificatePair) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509CertificatePair(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:5:0x0046
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public byte[] getEncoded() {
        /*
            r3 = this;
            r0 = 0
            return r0
        L3b:
        L46:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509CertificatePair.getEncoded():byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Certificate getForward() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Certificate getReverse() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }
}
