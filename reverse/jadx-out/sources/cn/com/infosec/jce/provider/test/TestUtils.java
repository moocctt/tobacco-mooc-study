package cn.com.infosec.jce.provider.test;

import java.math.BigInteger;
import java.security.KeyPair;
import java.security.Principal;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class TestUtils {

    private static class ExceptionCertificate extends X509Certificate {
        private boolean _exceptionOnEncode;

        /* JADX WARN: Invalid debug info offset */
        public ExceptionCertificate(boolean z) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public void checkValidity() {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public void checkValidity(Date date) {
        }

        @Override // java.security.cert.X509Certificate
        public int getBasicConstraints() {
            return 0;
        }

        @Override // java.security.cert.X509Extension
        public Set getCriticalExtensionOIDs() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.Certificate
        public byte[] getEncoded() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Extension
        public byte[] getExtensionValue(String str) {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public Principal getIssuerDN() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public boolean[] getIssuerUniqueID() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public boolean[] getKeyUsage() {
            return null;
        }

        @Override // java.security.cert.X509Extension
        public Set getNonCriticalExtensionOIDs() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotAfter() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public Date getNotBefore() {
            return null;
        }

        @Override // java.security.cert.Certificate
        public PublicKey getPublicKey() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public BigInteger getSerialNumber() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgName() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public String getSigAlgOID() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public byte[] getSigAlgParams() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public byte[] getSignature() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public Principal getSubjectDN() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public boolean[] getSubjectUniqueID() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.X509Certificate
        public byte[] getTBSCertificate() {
            return null;
        }

        @Override // java.security.cert.X509Certificate
        public int getVersion() {
            return 0;
        }

        @Override // java.security.cert.X509Extension
        public boolean hasUnsupportedCriticalExtension() {
            return false;
        }

        @Override // java.security.cert.Certificate
        public String toString() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.cert.Certificate
        public void verify(PublicKey publicKey, String str) {
        }
    }

    /* JADX WARN: Invalid debug info offset */
    TestUtils() {
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509CRL createCRL(X509Certificate x509Certificate, PrivateKey privateKey, BigInteger bigInteger) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate createExceptionCertificate(boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate generateEndEntityCert(PublicKey publicKey, PrivateKey privateKey, X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate generateIntermediateCert(PublicKey publicKey, PrivateKey privateKey, X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static KeyPair generateRSAKeyPair() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Certificate generateRootCert(KeyPair keyPair) {
        return null;
    }
}
