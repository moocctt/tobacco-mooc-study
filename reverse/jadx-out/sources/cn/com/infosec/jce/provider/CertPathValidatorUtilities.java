package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x509.X509Extensions;
import cn.com.infosec.x509.ExtendedPKIXParameters;
import java.math.BigInteger;
import java.security.PublicKey;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.security.cert.X509Extension;
import java.util.Date;
import java.util.List;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertPathValidatorUtilities {
    protected static final String ANY_POLICY = "2.5.29.32.0";
    protected static final int CRL_SIGN = 6;
    protected static final int KEY_CERT_SIGN = 5;
    protected static final String CERTIFICATE_POLICIES = X509Extensions.CertificatePolicies.getId();
    protected static final String BASIC_CONSTRAINTS = X509Extensions.BasicConstraints.getId();
    protected static final String POLICY_MAPPINGS = X509Extensions.PolicyMappings.getId();
    protected static final String SUBJECT_ALTERNATIVE_NAME = X509Extensions.SubjectAlternativeName.getId();
    protected static final String NAME_CONSTRAINTS = X509Extensions.NameConstraints.getId();
    protected static final String KEY_USAGE = X509Extensions.KeyUsage.getId();
    protected static final String INHIBIT_ANY_POLICY = X509Extensions.InhibitAnyPolicy.getId();
    protected static final String ISSUING_DISTRIBUTION_POINT = X509Extensions.IssuingDistributionPoint.getId();
    protected static final String DELTA_CRL_INDICATOR = X509Extensions.DeltaCRLIndicator.getId();
    protected static final String POLICY_CONSTRAINTS = X509Extensions.PolicyConstraints.getId();
    protected static final String FRESHEST_CRL = X509Extensions.FreshestCRL.getId();
    protected static final String CRL_DISTRIBUTION_POINTS = X509Extensions.CRLDistributionPoints.getId();
    protected static final String AUTHORITY_KEY_IDENTIFIER = X509Extensions.AuthorityKeyIdentifier.getId();
    protected static final String CRL_NUMBER = X509Extensions.CRLNumber.getId();
    protected static final String[] crlReasons = {"unspecified", "keyCompromise", "cACompromise", "affiliationChanged", "superseded", "cessationOfOperation", "certificateHold", "unknown", "removeFromCRL", "privilegeWithdrawn", "aACompromise"};

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000c
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void addAdditionalStoreFromLocation(java.lang.String r6, cn.com.infosec.x509.ExtendedPKIXParameters r7) {
        /*
            return
        L77:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.addAdditionalStoreFromLocation(java.lang.String, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void addAdditionalStoresFromAltNames(X509Certificate x509Certificate, ExtendedPKIXParameters extendedPKIXParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void addAdditionalStoresFromCRLDistributionPoint(cn.com.infosec.asn1.x509.CRLDistPoint r6, cn.com.infosec.x509.ExtendedPKIXParameters r7) {
        /*
            return
        L4b:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.addAdditionalStoresFromCRLDistributionPoint(cn.com.infosec.asn1.x509.CRLDistPoint, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0024
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static final java.util.Collection findCRLs(cn.com.infosec.x509.X509CRLStoreSelector r6, java.util.List r7) {
        /*
            r0 = 0
            return r0
        L2c:
        L3e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.findCRLs(cn.com.infosec.x509.X509CRLStoreSelector, java.util.List):java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Collection findCertificates(cn.com.infosec.x509.X509AttributeCertStoreSelector r3, java.util.List r4) {
        /*
            r0 = 0
            return r0
        L22:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.findCertificates(cn.com.infosec.x509.X509AttributeCertStoreSelector, java.util.List):java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Collection findCertificates(cn.com.infosec.x509.X509CertStoreSelector r3, java.util.List r4) {
        /*
            r0 = 0
            return r0
        L22:
        L35:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.findCertificates(cn.com.infosec.x509.X509CertStoreSelector, java.util.List):java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Collection findIssuerCerts(java.security.cert.X509Certificate r3, cn.com.infosec.x509.ExtendedPKIXBuilderParameters r4) {
        /*
            r0 = 0
            return r0
        L50:
        L59:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.findIssuerCerts(java.security.cert.X509Certificate, cn.com.infosec.x509.ExtendedPKIXBuilderParameters):java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0009
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.security.cert.TrustAnchor findTrustAnchor(java.security.cert.X509Certificate r8, java.util.Set r9) {
        /*
            r0 = 0
            return r0
        L64:
        L6b:
        L7c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.findTrustAnchor(java.security.cert.X509Certificate, java.util.Set):java.security.cert.TrustAnchor");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static AlgorithmIdentifier getAlgorithmIdentifier(PublicKey publicKey) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0021
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void getCRLIssuersFromDistributionPoint(cn.com.infosec.asn1.x509.DistributionPoint r2, java.util.Collection r3, java.security.cert.X509CRLSelector r4, cn.com.infosec.x509.ExtendedPKIXParameters r5) {
        /*
            return
        L38:
        L6d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getCRLIssuersFromDistributionPoint(cn.com.infosec.asn1.x509.DistributionPoint, java.util.Collection, java.security.cert.X509CRLSelector, cn.com.infosec.x509.ExtendedPKIXParameters):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0043
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void getCertStatus(java.util.Date r5, java.security.cert.X509CRL r6, java.lang.Object r7, cn.com.infosec.jce.provider.CertStatus r8) {
        /*
            return
        L52:
        Lb2:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getCertStatus(java.util.Date, java.security.cert.X509CRL, java.lang.Object, cn.com.infosec.jce.provider.CertStatus):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Set getCompleteCRLs(cn.com.infosec.asn1.x509.DistributionPoint r4, java.lang.Object r5, java.util.Date r6, cn.com.infosec.x509.ExtendedPKIXParameters r7) {
        /*
            r0 = 0
            return r0
        L2b:
        L90:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getCompleteCRLs(cn.com.infosec.asn1.x509.DistributionPoint, java.lang.Object, java.util.Date, cn.com.infosec.x509.ExtendedPKIXParameters):java.util.Set");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0016
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Set getDeltaCRLs(java.util.Date r3, cn.com.infosec.x509.ExtendedPKIXParameters r4, java.security.cert.X509CRL r5) {
        /*
            r0 = 0
            return r0
        L22:
        L84:
        L8d:
        L96:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getDeltaCRLs(java.util.Date, cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.X509CRL):java.util.Set");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static X500Principal getEncodedIssuerPrincipal(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static DERObject getExtensionValue(X509Extension x509Extension, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static X500Principal getIssuerPrincipal(X509CRL x509crl) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0052
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.security.PublicKey getNextWorkingKey(java.util.List r4, int r5) {
        /*
            r0 = 0
            return r0
        L5f:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getNextWorkingKey(java.util.List, int):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    private static DERObject getObject(String str, byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x001d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static final java.util.Set getQualifierSet(cn.com.infosec.asn1.ASN1Sequence r5) {
        /*
            r0 = 0
            return r0
        L34:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getQualifierSet(cn.com.infosec.asn1.ASN1Sequence):java.util.Set");
    }

    /* JADX WARN: Invalid debug info offset */
    private static BigInteger getSerialNumber(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static X500Principal getSubjectPrincipal(X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0011
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static java.util.Date getValidCertDateFromValidityModel(cn.com.infosec.x509.ExtendedPKIXParameters r2, java.security.cert.CertPath r3, int r4) {
        /*
            r0 = 0
            return r0
        L30:
        L48:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.getValidCertDateFromValidityModel(cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.CertPath, int):java.util.Date");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static Date getValidDate(PKIXParameters pKIXParameters) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static boolean isAnyPolicy(Set set) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static boolean isSelfIssued(X509Certificate x509Certificate) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x004d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    protected static void prepareNextCertB1(int r12, java.util.List[] r13, java.lang.String r14, java.util.Map r15, java.security.cert.X509Certificate r16) {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.CertPathValidatorUtilities.prepareNextCertB1(int, java.util.List[], java.lang.String, java.util.Map, java.security.cert.X509Certificate):void");
    }

    /* JADX WARN: Invalid debug info offset */
    protected static PKIXPolicyNode prepareNextCertB2(int i, List[] listArr, String str, PKIXPolicyNode pKIXPolicyNode) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static boolean processCertD1i(int i, List[] listArr, DERObjectIdentifier dERObjectIdentifier, Set set) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    protected static void processCertD1ii(int i, List[] listArr, DERObjectIdentifier dERObjectIdentifier, Set set) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static PKIXPolicyNode removePolicyNode(PKIXPolicyNode pKIXPolicyNode, List[] listArr, PKIXPolicyNode pKIXPolicyNode2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static void removePolicyNodeRecurse(List[] listArr, PKIXPolicyNode pKIXPolicyNode) {
    }
}
