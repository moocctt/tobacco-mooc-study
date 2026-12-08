package cn.com.infosec.jce;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x509.DigestInfo;
import cn.com.infosec.asn1.x509.X509ObjectIdentifiers;
import cn.com.infosec.crypto.AsymmetricBlockCipher;
import cn.com.infosec.crypto.Digest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.cert.CRL;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS7SignedDataICBC implements PKCSObjectIdentifiers {
    private final String ID_DSA;
    private final String ID_MD2;
    private final String ID_MD5;
    private final String ID_PKCS7_DATA;
    private final String ID_PKCS7_SIGNED_DATA;
    private final String ID_RSA;
    private final String ID_SHA1;
    private Collection certs;
    private byte[] contentData;
    private Collection crls;
    private byte[] digest;
    private String digestAlgorithm;
    private String digestEncryptionAlgorithm;
    private Set digestalgos;
    private transient PrivateKey privKey;
    private SignatureICBC sig;
    private X509Certificate signCert;
    private int signerversion;
    private int version;

    class SignatureICBC extends Signature implements PKCSObjectIdentifiers, X509ObjectIdentifiers {
        private AlgorithmIdentifier algId;
        private AsymmetricBlockCipher cipher;
        private Digest digest;
        private byte[] hash;
        final /* synthetic */ PKCS7SignedDataICBC this$0;

        /* JADX WARN: Invalid debug info offset */
        public SignatureICBC(PKCS7SignedDataICBC pKCS7SignedDataICBC) {
        }

        /* JADX WARN: Invalid debug info offset */
        private DigestInfo derDecode(byte[] bArr) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        private byte[] derEncode(byte[] bArr) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected Object engineGetParameter(String str) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineInitSign(PrivateKey privateKey) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineInitVerify(PublicKey publicKey) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineSetParameter(String str, Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineSetParameter(AlgorithmParameterSpec algorithmParameterSpec) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000e
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.SignatureSpi
        protected byte[] engineSign() {
            /*
                r4 = this;
                r0 = 0
                return r0
            L1a:
            L25:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataICBC.SignatureICBC.engineSign():byte[]");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineUpdate(byte b) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.security.SignatureSpi
        protected void engineUpdate(byte[] bArr, int i, int i2) {
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000e
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // java.security.SignatureSpi
        protected boolean engineVerify(byte[] r7) {
            /*
                r6 = this;
                r0 = 0
                return r0
            L3d:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataICBC.SignatureICBC.engineVerify(byte[]):boolean");
        }

        /* JADX WARN: Invalid debug info offset */
        protected boolean engineVerify(byte[] bArr, byte[] bArr2) {
            return false;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataICBC(PrivateKey privateKey, Certificate[] certificateArr, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataICBC(PrivateKey privateKey, Certificate[] certificateArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataICBC(PrivateKey privateKey, Certificate[] certificateArr, CRL[] crlArr, String str, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS7SignedDataICBC(byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0029
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public PKCS7SignedDataICBC(byte[] r4, byte[] r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS7SignedDataICBC.<init>(byte[], byte[], java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject getIssuer(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getCRLs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Certificate[] getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getContentData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getDigestAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getEncoded(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Certificate getSigningCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getSigningInfoVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    public void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void update(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify(byte[] bArr) {
        return false;
    }
}
