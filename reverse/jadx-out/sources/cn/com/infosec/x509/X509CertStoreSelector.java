package cn.com.infosec.x509;

import cn.com.infosec.util.Selector;
import java.security.cert.Certificate;
import java.security.cert.X509CertSelector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509CertStoreSelector extends X509CertSelector implements Selector {
    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x002a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static cn.com.infosec.x509.X509CertStoreSelector getInstance(java.security.cert.X509CertSelector r3) {
        /*
            r0 = 0
            return r0
        L7f:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509CertStoreSelector.getInstance(java.security.cert.X509CertSelector):cn.com.infosec.x509.X509CertStoreSelector");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector, cn.com.infosec.util.Selector
    public Object clone() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.Selector
    public boolean match(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.X509CertSelector, java.security.cert.CertSelector
    public boolean match(Certificate certificate) {
        return false;
    }
}
