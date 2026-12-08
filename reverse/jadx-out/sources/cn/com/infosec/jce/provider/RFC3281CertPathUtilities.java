package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.x509.X509Extensions;
import cn.com.infosec.x509.ExtendedPKIXParameters;
import cn.com.infosec.x509.X509AttributeCertificate;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class RFC3281CertPathUtilities {
    private static final String TARGET_INFORMATION = X509Extensions.TargetInformation.getId();
    private static final String NO_REV_AVAIL = X509Extensions.NoRevAvail.getId();
    private static final String CRL_DISTRIBUTION_POINTS = X509Extensions.CRLDistributionPoints.getId();
    private static final String AUTHORITY_INFO_ACCESS = X509Extensions.AuthorityInfoAccess.getId();

    /* JADX WARN: Invalid debug info offset */
    RFC3281CertPathUtilities() {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void additionalChecks(X509AttributeCertificate x509AttributeCertificate, ExtendedPKIXParameters extendedPKIXParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0053
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private static void checkCRL(cn.com.infosec.asn1.x509.DistributionPoint r22, cn.com.infosec.x509.X509AttributeCertificate r23, cn.com.infosec.x509.ExtendedPKIXParameters r24, java.util.Date r25, java.security.cert.X509Certificate r26, cn.com.infosec.jce.provider.CertStatus r27, cn.com.infosec.jce.provider.ReasonsMask r28, java.util.List r29) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.checkCRL(cn.com.infosec.asn1.x509.DistributionPoint, cn.com.infosec.x509.X509AttributeCertificate, cn.com.infosec.x509.ExtendedPKIXParameters, java.util.Date, java.security.cert.X509Certificate, cn.com.infosec.jce.provider.CertStatus, cn.com.infosec.jce.provider.ReasonsMask, java.util.List):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0010
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void checkCRLs(cn.com.infosec.x509.X509AttributeCertificate r18, cn.com.infosec.x509.ExtendedPKIXParameters r19, java.security.cert.X509Certificate r20, java.util.Date r21, java.util.List r22) {
        /*
            Method dump skipped, instruction units count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.checkCRLs(cn.com.infosec.x509.X509AttributeCertificate, cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509Certificate, java.util.Date, java.util.List):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0041
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.security.cert.CertPath processAttrCert1(cn.com.infosec.x509.X509AttributeCertificate r9, cn.com.infosec.x509.ExtendedPKIXParameters r10) {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.processAttrCert1(cn.com.infosec.x509.X509AttributeCertificate, cn.com.infosec.x509.ExtendedPKIXParameters):java.security.cert.CertPath");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.security.cert.CertPathValidatorResult processAttrCert2(java.security.cert.CertPath r3, cn.com.infosec.x509.ExtendedPKIXParameters r4) {
        /*
            r0 = 0
            return r0
        Lf:
        L1a:
        L23:
        L2a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.processAttrCert2(java.security.cert.CertPath, cn.com.infosec.x509.ExtendedPKIXParameters):java.security.cert.CertPathValidatorResult");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processAttrCert3(X509Certificate x509Certificate, ExtendedPKIXParameters extendedPKIXParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processAttrCert4(X509Certificate x509Certificate, ExtendedPKIXParameters extendedPKIXParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processAttrCert5(cn.com.infosec.x509.X509AttributeCertificate r1, cn.com.infosec.x509.ExtendedPKIXParameters r2) {
        /*
            return
        La:
        L11:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.processAttrCert5(cn.com.infosec.x509.X509AttributeCertificate, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processAttrCert7(cn.com.infosec.x509.X509AttributeCertificate r4, java.security.cert.CertPath r5, java.security.cert.CertPath r6, cn.com.infosec.x509.ExtendedPKIXParameters r7) {
        /*
            return
        L16:
        L1d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3281CertPathUtilities.processAttrCert7(cn.com.infosec.x509.X509AttributeCertificate, java.security.cert.CertPath, java.security.cert.CertPath, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }
}
