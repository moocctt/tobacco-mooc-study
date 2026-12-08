package cn.com.infosec.jce;

import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1Set;
import cn.com.infosec.asn1.DERNull;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.cryptopro.CryptoProObjectIdentifiers;
import cn.com.infosec.asn1.nist.NISTObjectIdentifiers;
import cn.com.infosec.asn1.oiw.OIWObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.CertificationRequest;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.RSASSAPSSparams;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x509.X509Name;
import cn.com.infosec.asn1.x9.X9ObjectIdentifiers;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PKCS10CertificationRequest extends CertificationRequest {
    static /* synthetic */ Class class$0;
    private static Hashtable algorithms = new Hashtable();
    private static Hashtable keyAlgorithms = new Hashtable();
    private static Set noParams = new HashSet();
    private static Hashtable oids = new Hashtable();
    private static Hashtable params = new Hashtable();

    static {
        algorithms.put("MD2WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD2WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.2"));
        algorithms.put("MD5WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("MD5WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("RSAWITHMD5", new DERObjectIdentifier("1.2.840.113549.1.1.4"));
        algorithms.put("SHA1WITHRSAENCRYPTION", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("SHA1WITHRSA", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        Hashtable hashtable = algorithms;
        DERObjectIdentifier dERObjectIdentifier = PKCSObjectIdentifiers.sha224WithRSAEncryption;
        hashtable.put("SHA224WITHRSAENCRYPTION", dERObjectIdentifier);
        algorithms.put("SHA224WITHRSA", dERObjectIdentifier);
        Hashtable hashtable2 = algorithms;
        DERObjectIdentifier dERObjectIdentifier2 = PKCSObjectIdentifiers.sha256WithRSAEncryption;
        hashtable2.put("SHA256WITHRSAENCRYPTION", dERObjectIdentifier2);
        algorithms.put("SHA256WITHRSA", dERObjectIdentifier2);
        Hashtable hashtable3 = algorithms;
        DERObjectIdentifier dERObjectIdentifier3 = PKCSObjectIdentifiers.sha384WithRSAEncryption;
        hashtable3.put("SHA384WITHRSAENCRYPTION", dERObjectIdentifier3);
        algorithms.put("SHA384WITHRSA", dERObjectIdentifier3);
        Hashtable hashtable4 = algorithms;
        DERObjectIdentifier dERObjectIdentifier4 = PKCSObjectIdentifiers.sha512WithRSAEncryption;
        hashtable4.put("SHA512WITHRSAENCRYPTION", dERObjectIdentifier4);
        algorithms.put("SHA512WITHRSA", dERObjectIdentifier4);
        Hashtable hashtable5 = algorithms;
        DERObjectIdentifier dERObjectIdentifier5 = PKCSObjectIdentifiers.id_RSASSA_PSS;
        hashtable5.put("SHA1WITHRSAANDMGF1", dERObjectIdentifier5);
        algorithms.put("SHA224WITHRSAANDMGF1", dERObjectIdentifier5);
        algorithms.put("SHA256WITHRSAANDMGF1", dERObjectIdentifier5);
        algorithms.put("SHA384WITHRSAANDMGF1", dERObjectIdentifier5);
        algorithms.put("SHA512WITHRSAANDMGF1", dERObjectIdentifier5);
        algorithms.put("RSAWITHSHA1", new DERObjectIdentifier("1.2.840.113549.1.1.5"));
        algorithms.put("RIPEMD160WITHRSAENCRYPTION", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("RIPEMD160WITHRSA", new DERObjectIdentifier("1.3.36.3.3.1.2"));
        algorithms.put("SHA1WITHDSA", new DERObjectIdentifier("1.2.840.10040.4.3"));
        algorithms.put("DSAWITHSHA1", new DERObjectIdentifier("1.2.840.10040.4.3"));
        Hashtable hashtable6 = algorithms;
        DERObjectIdentifier dERObjectIdentifier6 = NISTObjectIdentifiers.dsa_with_sha224;
        hashtable6.put("SHA224WITHDSA", dERObjectIdentifier6);
        Hashtable hashtable7 = algorithms;
        DERObjectIdentifier dERObjectIdentifier7 = NISTObjectIdentifiers.dsa_with_sha256;
        hashtable7.put("SHA256WITHDSA", dERObjectIdentifier7);
        Hashtable hashtable8 = algorithms;
        DERObjectIdentifier dERObjectIdentifier8 = X9ObjectIdentifiers.ecdsa_with_SHA1;
        hashtable8.put("SHA1WITHECDSA", dERObjectIdentifier8);
        Hashtable hashtable9 = algorithms;
        DERObjectIdentifier dERObjectIdentifier9 = X9ObjectIdentifiers.ecdsa_with_SHA224;
        hashtable9.put("SHA224WITHECDSA", dERObjectIdentifier9);
        Hashtable hashtable10 = algorithms;
        DERObjectIdentifier dERObjectIdentifier10 = X9ObjectIdentifiers.ecdsa_with_SHA256;
        hashtable10.put("SHA256WITHECDSA", dERObjectIdentifier10);
        Hashtable hashtable11 = algorithms;
        DERObjectIdentifier dERObjectIdentifier11 = X9ObjectIdentifiers.ecdsa_with_SHA384;
        hashtable11.put("SHA384WITHECDSA", dERObjectIdentifier11);
        Hashtable hashtable12 = algorithms;
        DERObjectIdentifier dERObjectIdentifier12 = X9ObjectIdentifiers.ecdsa_with_SHA512;
        hashtable12.put("SHA512WITHECDSA", dERObjectIdentifier12);
        algorithms.put("ECDSAWITHSHA1", dERObjectIdentifier8);
        Hashtable hashtable13 = algorithms;
        DERObjectIdentifier dERObjectIdentifier13 = CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94;
        hashtable13.put("GOST3411WITHGOST3410", dERObjectIdentifier13);
        algorithms.put("GOST3410WITHGOST3411", dERObjectIdentifier13);
        Hashtable hashtable14 = algorithms;
        DERObjectIdentifier dERObjectIdentifier14 = CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001;
        hashtable14.put("GOST3411WITHECGOST3410", dERObjectIdentifier14);
        algorithms.put("GOST3411WITHECGOST3410-2001", dERObjectIdentifier14);
        algorithms.put("GOST3411WITHGOST3410-2001", dERObjectIdentifier14);
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.5"), "SHA1WITHRSA");
        oids.put(dERObjectIdentifier, "SHA224WITHRSA");
        oids.put(dERObjectIdentifier2, "SHA256WITHRSA");
        oids.put(dERObjectIdentifier3, "SHA384WITHRSA");
        oids.put(dERObjectIdentifier4, "SHA512WITHRSA");
        oids.put(dERObjectIdentifier13, "GOST3411WITHGOST3410");
        oids.put(dERObjectIdentifier14, "GOST3411WITHECGOST3410");
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.4"), "MD5WITHRSA");
        oids.put(new DERObjectIdentifier("1.2.840.113549.1.1.2"), "MD2WITHRSA");
        oids.put(new DERObjectIdentifier("1.2.840.10040.4.3"), "SHA1WITHDSA");
        oids.put(dERObjectIdentifier8, "SHA1WITHECDSA");
        oids.put(dERObjectIdentifier9, "SHA224WITHECDSA");
        oids.put(dERObjectIdentifier10, "SHA256WITHECDSA");
        oids.put(dERObjectIdentifier11, "SHA384WITHECDSA");
        oids.put(dERObjectIdentifier12, "SHA512WITHECDSA");
        oids.put(OIWObjectIdentifiers.sha1WithRSA, "SHA1WITHRSA");
        oids.put(OIWObjectIdentifiers.dsaWithSHA1, "SHA1WITHDSA");
        oids.put(dERObjectIdentifier6, "SHA224WITHDSA");
        oids.put(dERObjectIdentifier7, "SHA256WITHDSA");
        keyAlgorithms.put(PKCSObjectIdentifiers.rsaEncryption, IHSM.RSA);
        keyAlgorithms.put(X9ObjectIdentifiers.id_dsa, "DSA");
        noParams.add(dERObjectIdentifier8);
        noParams.add(dERObjectIdentifier9);
        noParams.add(dERObjectIdentifier10);
        noParams.add(dERObjectIdentifier11);
        noParams.add(dERObjectIdentifier12);
        noParams.add(X9ObjectIdentifiers.id_dsa_with_sha1);
        noParams.add(dERObjectIdentifier6);
        noParams.add(dERObjectIdentifier7);
        noParams.add(dERObjectIdentifier13);
        noParams.add(dERObjectIdentifier14);
        params.put("SHA1WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, new DERNull()), 20));
        params.put("SHA224WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, new DERNull()), 28));
        params.put("SHA256WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, new DERNull()), 32));
        params.put("SHA384WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, new DERNull()), 48));
        params.put("SHA512WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, new DERNull()), 64));
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(X509Name x509Name, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(String str, X509Name x509Name, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0053
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public PKCS10CertificationRequest(java.lang.String r5, cn.com.infosec.asn1.x509.X509Name r6, java.security.PublicKey r7, cn.com.infosec.asn1.ASN1Set r8, java.security.PrivateKey r9, java.lang.String r10) {
        /*
            r4 = this;
            return
        L8e:
        La3:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS10CertificationRequest.<init>(java.lang.String, cn.com.infosec.asn1.x509.X509Name, java.security.PublicKey, cn.com.infosec.asn1.ASN1Set, java.security.PrivateKey, java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(String str, X500Principal x500Principal, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(String str, X500Principal x500Principal, PublicKey publicKey, ASN1Set aSN1Set, PrivateKey privateKey, String str2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public PKCS10CertificationRequest(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static X509Name convertName(X500Principal x500Principal) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmIdentifier, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getDigestAlgName(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0016
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private void setSignatureParameters(java.security.Signature r3, cn.com.infosec.asn1.DEREncodable r4) {
        /*
            r2 = this;
            return
        L3a:
        L4d:
        L66:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS10CertificationRequest.setSignatureParameters(java.security.Signature, cn.com.infosec.asn1.DEREncodable):void");
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence toDERSequence(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public byte[] getEncoded() {
        /*
            r2 = this;
            r0 = 0
            return r0
        L12:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS10CertificationRequest.getEncoded():byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public PublicKey getPublicKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0018
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.security.PublicKey getPublicKey(java.lang.String r6) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L29:
        L4c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.PKCS10CertificationRequest.getPublicKey(java.lang.String):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify(PublicKey publicKey, String str) {
        return false;
    }
}
