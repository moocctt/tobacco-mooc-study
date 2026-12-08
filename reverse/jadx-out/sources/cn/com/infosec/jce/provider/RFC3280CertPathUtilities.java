package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.x509.DistributionPoint;
import cn.com.infosec.asn1.x509.X509Extensions;
import cn.com.infosec.x509.ExtendedPKIXParameters;
import java.security.PublicKey;
import java.security.cert.CertPath;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RFC3280CertPathUtilities {
    protected static final String ANY_POLICY = "2.5.29.32.0";
    protected static final int CRL_SIGN = 6;
    protected static final int KEY_CERT_SIGN = 5;
    protected static final String CERTIFICATE_POLICIES = X509Extensions.CertificatePolicies.getId();
    protected static final String POLICY_MAPPINGS = X509Extensions.PolicyMappings.getId();
    protected static final String INHIBIT_ANY_POLICY = X509Extensions.InhibitAnyPolicy.getId();
    protected static final String ISSUING_DISTRIBUTION_POINT = X509Extensions.IssuingDistributionPoint.getId();
    protected static final String FRESHEST_CRL = X509Extensions.FreshestCRL.getId();
    protected static final String DELTA_CRL_INDICATOR = X509Extensions.DeltaCRLIndicator.getId();
    protected static final String POLICY_CONSTRAINTS = X509Extensions.PolicyConstraints.getId();
    protected static final String BASIC_CONSTRAINTS = X509Extensions.BasicConstraints.getId();
    protected static final String CRL_DISTRIBUTION_POINTS = X509Extensions.CRLDistributionPoints.getId();
    protected static final String SUBJECT_ALTERNATIVE_NAME = X509Extensions.SubjectAlternativeName.getId();
    protected static final String NAME_CONSTRAINTS = X509Extensions.NameConstraints.getId();
    protected static final String AUTHORITY_KEY_IDENTIFIER = X509Extensions.AuthorityKeyIdentifier.getId();
    protected static final String KEY_USAGE = X509Extensions.KeyUsage.getId();
    protected static final String CRL_NUMBER = X509Extensions.CRLNumber.getId();
    protected static final String[] crlReasons = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0046
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private static void checkCRL(cn.com.infosec.asn1.x509.DistributionPoint r22, cn.com.infosec.x509.ExtendedPKIXParameters r23, java.security.cert.X509Certificate r24, java.util.Date r25, java.security.cert.X509Certificate r26, java.security.PublicKey r27, cn.com.infosec.jce.provider.CertStatus r28, cn.com.infosec.jce.provider.ReasonsMask r29, java.util.List r30) {
        /*
            Method dump skipped, instruction units count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.checkCRL(cn.com.infosec.asn1.x509.DistributionPoint, cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509Certificate, java.util.Date, java.security.cert.X509Certificate, java.security.PublicKey, cn.com.infosec.jce.provider.CertStatus, cn.com.infosec.jce.provider.ReasonsMask, java.util.List):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000e
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void checkCRLs(cn.com.infosec.x509.ExtendedPKIXParameters r19, java.security.cert.X509Certificate r20, java.util.Date r21, java.security.cert.X509Certificate r22, java.security.PublicKey r23, java.util.List r24) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.checkCRLs(cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509Certificate, java.util.Date, java.security.cert.X509Certificate, java.security.PublicKey, java.util.List):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0015
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static cn.com.infosec.jce.provider.PKIXPolicyNode prepareCertB(java.security.cert.CertPath r19, int r20, java.util.List[] r21, cn.com.infosec.jce.provider.PKIXPolicyNode r22, int r23) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareCertB(java.security.cert.CertPath, int, java.util.List[], cn.com.infosec.jce.provider.PKIXPolicyNode, int):cn.com.infosec.jce.provider.PKIXPolicyNode");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void prepareNextCertA(java.security.cert.CertPath r7, int r8) {
        /*
            return
        L62:
        L6c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertA(java.security.cert.CertPath, int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void prepareNextCertG(java.security.cert.CertPath r2, int r3, cn.com.infosec.jce.provider.PKIXNameConstraintValidator r4) {
        /*
            return
        L29:
        L4f:
        L59:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertG(java.security.cert.CertPath, int, cn.com.infosec.jce.provider.PKIXNameConstraintValidator):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static int prepareNextCertH1(CertPath certPath, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static int prepareNextCertH2(CertPath certPath, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static int prepareNextCertH3(CertPath certPath, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static int prepareNextCertI1(java.security.cert.CertPath r3, int r4, int r5) {
        /*
            r0 = 0
            return r0
        L3e:
        L48:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertI1(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static int prepareNextCertI2(java.security.cert.CertPath r4, int r5, int r6) {
        /*
            r0 = 0
            return r0
        L3f:
        L49:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertI2(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static int prepareNextCertJ(java.security.cert.CertPath r2, int r3, int r4) {
        /*
            r0 = 0
            return r0
        L22:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertJ(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void prepareNextCertK(java.security.cert.CertPath r3, int r4) {
        /*
            return
        L2d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertK(java.security.cert.CertPath, int):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static int prepareNextCertL(CertPath certPath, int i, int i2) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static int prepareNextCertM(java.security.cert.CertPath r2, int r3, int r4) {
        /*
            r0 = 0
            return r0
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertM(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void prepareNextCertN(CertPath certPath, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0024
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void prepareNextCertO(java.security.cert.CertPath r2, int r3, java.util.Set r4, java.util.List r5) {
        /*
            return
        L2e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.prepareNextCertO(java.security.cert.CertPath, int, java.util.Set, java.util.List):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Set processCRLA1i(java.util.Date r2, cn.com.infosec.x509.ExtendedPKIXParameters r3, java.security.cert.X509Certificate r4, java.security.cert.X509CRL r5) {
        /*
            r0 = 0
            return r0
        L20:
        L36:
        L3f:
        L48:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLA1i(java.util.Date, cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509Certificate, java.security.cert.X509CRL):java.util.Set");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0023
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Set[] processCRLA1ii(java.util.Date r4, cn.com.infosec.x509.ExtendedPKIXParameters r5, java.security.cert.X509Certificate r6, java.security.cert.X509CRL r7) {
        /*
            r0 = 0
            return r0
        L61:
        L73:
        L7c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLA1ii(java.util.Date, cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509Certificate, java.security.cert.X509CRL):java.util.Set[]");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0053
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processCRLB1(cn.com.infosec.asn1.x509.DistributionPoint r5, java.lang.Object r6, java.security.cert.X509CRL r7) {
        /*
            return
        L69:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLB1(cn.com.infosec.asn1.x509.DistributionPoint, java.lang.Object, java.security.cert.X509CRL):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x004b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processCRLB2(cn.com.infosec.asn1.x509.DistributionPoint r10, java.lang.Object r11, java.security.cert.X509CRL r12) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLB2(cn.com.infosec.asn1.x509.DistributionPoint, java.lang.Object, java.security.cert.X509CRL):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processCRLC(java.security.cert.X509CRL r2, java.security.cert.X509CRL r3, cn.com.infosec.x509.ExtendedPKIXParameters r4) {
        /*
            return
        L3a:
        L60:
        L69:
        L7b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLC(java.security.cert.X509CRL, java.security.cert.X509CRL, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static ReasonsMask processCRLD(X509CRL x509crl, DistributionPoint distributionPoint) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Set processCRLF(java.security.cert.X509CRL r6, java.lang.Object r7, java.security.cert.X509Certificate r8, java.security.PublicKey r9, cn.com.infosec.x509.ExtendedPKIXParameters r10, java.util.List r11) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLF(java.security.cert.X509CRL, java.lang.Object, java.security.cert.X509Certificate, java.security.PublicKey, cn.com.infosec.x509.ExtendedPKIXParameters, java.util.List):java.util.Set");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0011
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.security.PublicKey processCRLG(java.security.cert.X509CRL r2, java.util.Set r3) {
        /*
            r0 = 0
            return r0
        L15:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCRLG(java.security.cert.X509CRL, java.util.Set):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static X509CRL processCRLH(Set set, PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processCRLI(Date date, X509CRL x509crl, Object obj, CertStatus certStatus, ExtendedPKIXParameters extendedPKIXParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processCRLJ(Date date, X509CRL x509crl, Object obj, CertStatus certStatus) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processCertA(java.security.cert.CertPath r8, cn.com.infosec.x509.ExtendedPKIXParameters r9, int r10, java.security.PublicKey r11, javax.security.auth.x500.X500Principal r12, java.security.cert.X509Certificate r13) {
        /*
            return
        L2b:
        L6b:
        L74:
        L8b:
        La2:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCertA(java.security.cert.CertPath, cn.com.infosec.x509.ExtendedPKIXParameters, int, java.security.PublicKey, javax.security.auth.x500.X500Principal, java.security.cert.X509Certificate):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0025
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void processCertBC(java.security.cert.CertPath r5, int r6, cn.com.infosec.jce.provider.PKIXNameConstraintValidator r7) {
        /*
            return
        L6a:
        L73:
        L90:
        L99:
        La2:
        Lab:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCertBC(java.security.cert.CertPath, int, cn.com.infosec.jce.provider.PKIXNameConstraintValidator):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0018
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static cn.com.infosec.jce.provider.PKIXPolicyNode processCertD(java.security.cert.CertPath r18, int r19, java.util.Set r20, cn.com.infosec.jce.provider.PKIXPolicyNode r21, java.util.List[] r22, int r23) {
        /*
            Method dump skipped, instruction units count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCertD(java.security.cert.CertPath, int, java.util.Set, cn.com.infosec.jce.provider.PKIXPolicyNode, java.util.List[], int):cn.com.infosec.jce.provider.PKIXPolicyNode");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static cn.com.infosec.jce.provider.PKIXPolicyNode processCertE(java.security.cert.CertPath r2, int r3, cn.com.infosec.jce.provider.PKIXPolicyNode r4) {
        /*
            r0 = 0
            return r0
        L18:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.processCertE(java.security.cert.CertPath, int, cn.com.infosec.jce.provider.PKIXPolicyNode):cn.com.infosec.jce.provider.PKIXPolicyNode");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processCertF(CertPath certPath, int i, PKIXPolicyNode pKIXPolicyNode, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static int wrapupCertA(int i, X509Certificate x509Certificate) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static int wrapupCertB(java.security.cert.CertPath r3, int r4, int r5) {
        /*
            r0 = 0
            return r0
        L3e:
        L48:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.wrapupCertB(java.security.cert.CertPath, int, int):int");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0024
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void wrapupCertF(java.security.cert.CertPath r2, int r3, java.util.List r4, java.util.Set r5) {
        /*
            return
        L2e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.RFC3280CertPathUtilities.wrapupCertF(java.security.cert.CertPath, int, java.util.List, java.util.Set):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static PKIXPolicyNode wrapupCertG(CertPath certPath, ExtendedPKIXParameters extendedPKIXParameters, Set set, int i, List[] listArr, PKIXPolicyNode pKIXPolicyNode, Set set2) {
        return null;
    }
}
