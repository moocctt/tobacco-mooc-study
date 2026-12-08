package cn.com.infosec.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.x509.AttCertIssuer;
import cn.com.infosec.jce.X509Principal;
import cn.com.infosec.util.Selector;
import java.security.Principal;
import java.security.cert.CertSelector;
import java.security.cert.Certificate;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AttributeCertificateIssuer implements CertSelector, Selector {
    final ASN1Encodable form;

    /* JADX WARN: Invalid debug info offset */
    AttributeCertificateIssuer(AttCertIssuer attCertIssuer) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AttributeCertificateIssuer(X509Principal x509Principal) {
    }

    /* JADX WARN: Invalid debug info offset */
    public AttributeCertificateIssuer(X500Principal x500Principal) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0031
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private java.lang.Object[] getNames() {
        /*
            r5 = this;
            r0 = 0
            return r0
        L46:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.AttributeCertificateIssuer.getNames():java.lang.Object[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0013
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private boolean matchesDN(javax.security.auth.x500.X500Principal r6, cn.com.infosec.asn1.x509.GeneralNames r7) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L2a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.AttributeCertificateIssuer.matchesDN(javax.security.auth.x500.X500Principal, cn.com.infosec.asn1.x509.GeneralNames):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertSelector, cn.com.infosec.util.Selector
    public Object clone() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public Principal[] getPrincipals() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.Selector
    public boolean match(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.cert.CertSelector
    public boolean match(Certificate certificate) {
        return false;
    }
}
