package cn.com.infosec.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.DERNull;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.cryptopro.CryptoProObjectIdentifiers;
import cn.com.infosec.asn1.nist.NISTObjectIdentifiers;
import cn.com.infosec.asn1.oiw.OIWObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.RSASSAPSSparams;
import cn.com.infosec.asn1.teletrust.TeleTrusTObjectIdentifiers;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x9.X9ObjectIdentifiers;
import cn.com.infosec.jce.X509Principal;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class X509Util {
    private static Hashtable algorithms = new Hashtable();
    private static Hashtable params = new Hashtable();
    private static Set noParams = new HashSet();

    static class Implementation {
        Object engine;
        Provider provider;

        /* JADX WARN: Invalid debug info offset */
        Implementation(Object obj, Provider provider) {
        }

        /* JADX WARN: Invalid debug info offset */
        Object getEngine() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        Provider getProvider() {
            return null;
        }
    }

    static {
        Hashtable hashtable = algorithms;
        DERObjectIdentifier dERObjectIdentifier = PKCSObjectIdentifiers.md2WithRSAEncryption;
        hashtable.put("MD2WITHRSAENCRYPTION", dERObjectIdentifier);
        algorithms.put("MD2WITHRSA", dERObjectIdentifier);
        Hashtable hashtable2 = algorithms;
        DERObjectIdentifier dERObjectIdentifier2 = PKCSObjectIdentifiers.md5WithRSAEncryption;
        hashtable2.put("MD5WITHRSAENCRYPTION", dERObjectIdentifier2);
        algorithms.put("MD5WITHRSA", dERObjectIdentifier2);
        Hashtable hashtable3 = algorithms;
        DERObjectIdentifier dERObjectIdentifier3 = PKCSObjectIdentifiers.sha1WithRSAEncryption;
        hashtable3.put("SHA1WITHRSAENCRYPTION", dERObjectIdentifier3);
        algorithms.put("SHA1WITHRSA", dERObjectIdentifier3);
        Hashtable hashtable4 = algorithms;
        DERObjectIdentifier dERObjectIdentifier4 = PKCSObjectIdentifiers.sha224WithRSAEncryption;
        hashtable4.put("SHA224WITHRSAENCRYPTION", dERObjectIdentifier4);
        algorithms.put("SHA224WITHRSA", dERObjectIdentifier4);
        Hashtable hashtable5 = algorithms;
        DERObjectIdentifier dERObjectIdentifier5 = PKCSObjectIdentifiers.sha256WithRSAEncryption;
        hashtable5.put("SHA256WITHRSAENCRYPTION", dERObjectIdentifier5);
        algorithms.put("SHA256WITHRSA", dERObjectIdentifier5);
        Hashtable hashtable6 = algorithms;
        DERObjectIdentifier dERObjectIdentifier6 = PKCSObjectIdentifiers.sha384WithRSAEncryption;
        hashtable6.put("SHA384WITHRSAENCRYPTION", dERObjectIdentifier6);
        algorithms.put("SHA384WITHRSA", dERObjectIdentifier6);
        Hashtable hashtable7 = algorithms;
        DERObjectIdentifier dERObjectIdentifier7 = PKCSObjectIdentifiers.sha512WithRSAEncryption;
        hashtable7.put("SHA512WITHRSAENCRYPTION", dERObjectIdentifier7);
        algorithms.put("SHA512WITHRSA", dERObjectIdentifier7);
        Hashtable hashtable8 = algorithms;
        DERObjectIdentifier dERObjectIdentifier8 = PKCSObjectIdentifiers.id_RSASSA_PSS;
        hashtable8.put("SHA1WITHRSAANDMGF1", dERObjectIdentifier8);
        algorithms.put("SHA224WITHRSAANDMGF1", dERObjectIdentifier8);
        algorithms.put("SHA256WITHRSAANDMGF1", dERObjectIdentifier8);
        algorithms.put("SHA384WITHRSAANDMGF1", dERObjectIdentifier8);
        algorithms.put("SHA512WITHRSAANDMGF1", dERObjectIdentifier8);
        Hashtable hashtable9 = algorithms;
        DERObjectIdentifier dERObjectIdentifier9 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160;
        hashtable9.put("RIPEMD160WITHRSAENCRYPTION", dERObjectIdentifier9);
        algorithms.put("RIPEMD160WITHRSA", dERObjectIdentifier9);
        Hashtable hashtable10 = algorithms;
        DERObjectIdentifier dERObjectIdentifier10 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128;
        hashtable10.put("RIPEMD128WITHRSAENCRYPTION", dERObjectIdentifier10);
        algorithms.put("RIPEMD128WITHRSA", dERObjectIdentifier10);
        Hashtable hashtable11 = algorithms;
        DERObjectIdentifier dERObjectIdentifier11 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256;
        hashtable11.put("RIPEMD256WITHRSAENCRYPTION", dERObjectIdentifier11);
        algorithms.put("RIPEMD256WITHRSA", dERObjectIdentifier11);
        Hashtable hashtable12 = algorithms;
        DERObjectIdentifier dERObjectIdentifier12 = X9ObjectIdentifiers.id_dsa_with_sha1;
        hashtable12.put("SHA1WITHDSA", dERObjectIdentifier12);
        algorithms.put("DSAWITHSHA1", dERObjectIdentifier12);
        Hashtable hashtable13 = algorithms;
        DERObjectIdentifier dERObjectIdentifier13 = NISTObjectIdentifiers.dsa_with_sha224;
        hashtable13.put("SHA224WITHDSA", dERObjectIdentifier13);
        Hashtable hashtable14 = algorithms;
        DERObjectIdentifier dERObjectIdentifier14 = NISTObjectIdentifiers.dsa_with_sha256;
        hashtable14.put("SHA256WITHDSA", dERObjectIdentifier14);
        Hashtable hashtable15 = algorithms;
        DERObjectIdentifier dERObjectIdentifier15 = X9ObjectIdentifiers.ecdsa_with_SHA1;
        hashtable15.put("SHA1WITHECDSA", dERObjectIdentifier15);
        algorithms.put("ECDSAWITHSHA1", dERObjectIdentifier15);
        Hashtable hashtable16 = algorithms;
        DERObjectIdentifier dERObjectIdentifier16 = X9ObjectIdentifiers.ecdsa_with_SHA224;
        hashtable16.put("SHA224WITHECDSA", dERObjectIdentifier16);
        Hashtable hashtable17 = algorithms;
        DERObjectIdentifier dERObjectIdentifier17 = X9ObjectIdentifiers.ecdsa_with_SHA256;
        hashtable17.put("SHA256WITHECDSA", dERObjectIdentifier17);
        Hashtable hashtable18 = algorithms;
        DERObjectIdentifier dERObjectIdentifier18 = X9ObjectIdentifiers.ecdsa_with_SHA384;
        hashtable18.put("SHA384WITHECDSA", dERObjectIdentifier18);
        Hashtable hashtable19 = algorithms;
        DERObjectIdentifier dERObjectIdentifier19 = X9ObjectIdentifiers.ecdsa_with_SHA512;
        hashtable19.put("SHA512WITHECDSA", dERObjectIdentifier19);
        Hashtable hashtable20 = algorithms;
        DERObjectIdentifier dERObjectIdentifier20 = CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94;
        hashtable20.put("GOST3411WITHGOST3410", dERObjectIdentifier20);
        algorithms.put("GOST3411WITHGOST3410-94", dERObjectIdentifier20);
        Hashtable hashtable21 = algorithms;
        DERObjectIdentifier dERObjectIdentifier21 = CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_2001;
        hashtable21.put("GOST3411WITHECGOST3410", dERObjectIdentifier21);
        algorithms.put("GOST3411WITHECGOST3410-2001", dERObjectIdentifier21);
        algorithms.put("GOST3411WITHGOST3410-2001", dERObjectIdentifier21);
        noParams.add(dERObjectIdentifier15);
        noParams.add(dERObjectIdentifier16);
        noParams.add(dERObjectIdentifier17);
        noParams.add(dERObjectIdentifier18);
        noParams.add(dERObjectIdentifier19);
        noParams.add(dERObjectIdentifier12);
        noParams.add(dERObjectIdentifier13);
        noParams.add(dERObjectIdentifier14);
        noParams.add(dERObjectIdentifier20);
        noParams.add(dERObjectIdentifier21);
        params.put("SHA1WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(OIWObjectIdentifiers.idSHA1, new DERNull()), 20));
        params.put("SHA224WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha224, new DERNull()), 28));
        params.put("SHA256WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha256, new DERNull()), 32));
        params.put("SHA384WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha384, new DERNull()), 48));
        params.put("SHA512WITHRSAANDMGF1", creatPSSParams(new AlgorithmIdentifier(NISTObjectIdentifiers.id_sha512, new DERNull()), 64));
    }

    /* JADX WARN: Invalid debug info offset */
    X509Util() {
    }

    /* JADX WARN: Invalid debug info offset */
    static byte[] calculateSignature(DERObjectIdentifier dERObjectIdentifier, String str, String str2, PrivateKey privateKey, SecureRandom secureRandom, ASN1Encodable aSN1Encodable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static byte[] calculateSignature(DERObjectIdentifier dERObjectIdentifier, String str, PrivateKey privateKey, SecureRandom secureRandom, ASN1Encodable aSN1Encodable) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static X509Principal convertPrincipal(X500Principal x500Principal) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private static RSASSAPSSparams creatPSSParams(AlgorithmIdentifier algorithmIdentifier, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static Iterator getAlgNames() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static DERObjectIdentifier getAlgorithmOID(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0015
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    static cn.com.infosec.x509.X509Util.Implementation getImplementation(java.lang.String r4, java.lang.String r5) {
        /*
            r0 = 0
            return r0
        L1a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509Util.getImplementation(java.lang.String, java.lang.String):cn.com.infosec.x509.X509Util$Implementation");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x003d
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    static cn.com.infosec.x509.X509Util.Implementation getImplementation(java.lang.String r4, java.lang.String r5, java.security.Provider r6) {
        /*
            Method dump skipped, instruction units count: 207
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.X509Util.getImplementation(java.lang.String, java.lang.String, java.security.Provider):cn.com.infosec.x509.X509Util$Implementation");
    }

    /* JADX WARN: Invalid debug info offset */
    static Provider getProvider(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static AlgorithmIdentifier getSigAlgID(DERObjectIdentifier dERObjectIdentifier, String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static Signature getSignatureInstance(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static Signature getSignatureInstance(String str, String str2) {
        return null;
    }
}
