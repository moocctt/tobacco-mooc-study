package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.cryptopro.CryptoProObjectIdentifiers;
import cn.com.infosec.asn1.nist.NISTObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.asn1.teletrust.TeleTrusTObjectIdentifiers;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import cn.com.infosec.asn1.x9.X9ObjectIdentifiers;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class OCSPUtil {
    private static Hashtable algorithms = new Hashtable();
    private static Hashtable oids = new Hashtable();
    private static Set noParams = new HashSet();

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
        DERObjectIdentifier dERObjectIdentifier8 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd160;
        hashtable8.put("RIPEMD160WITHRSAENCRYPTION", dERObjectIdentifier8);
        algorithms.put("RIPEMD160WITHRSA", dERObjectIdentifier8);
        Hashtable hashtable9 = algorithms;
        DERObjectIdentifier dERObjectIdentifier9 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd128;
        hashtable9.put("RIPEMD128WITHRSAENCRYPTION", dERObjectIdentifier9);
        algorithms.put("RIPEMD128WITHRSA", dERObjectIdentifier9);
        Hashtable hashtable10 = algorithms;
        DERObjectIdentifier dERObjectIdentifier10 = TeleTrusTObjectIdentifiers.rsaSignatureWithripemd256;
        hashtable10.put("RIPEMD256WITHRSAENCRYPTION", dERObjectIdentifier10);
        algorithms.put("RIPEMD256WITHRSA", dERObjectIdentifier10);
        Hashtable hashtable11 = algorithms;
        DERObjectIdentifier dERObjectIdentifier11 = X9ObjectIdentifiers.id_dsa_with_sha1;
        hashtable11.put("SHA1WITHDSA", dERObjectIdentifier11);
        algorithms.put("DSAWITHSHA1", dERObjectIdentifier11);
        Hashtable hashtable12 = algorithms;
        DERObjectIdentifier dERObjectIdentifier12 = NISTObjectIdentifiers.dsa_with_sha224;
        hashtable12.put("SHA224WITHDSA", dERObjectIdentifier12);
        Hashtable hashtable13 = algorithms;
        DERObjectIdentifier dERObjectIdentifier13 = NISTObjectIdentifiers.dsa_with_sha256;
        hashtable13.put("SHA256WITHDSA", dERObjectIdentifier13);
        Hashtable hashtable14 = algorithms;
        DERObjectIdentifier dERObjectIdentifier14 = X9ObjectIdentifiers.ecdsa_with_SHA1;
        hashtable14.put("SHA1WITHECDSA", dERObjectIdentifier14);
        algorithms.put("ECDSAWITHSHA1", dERObjectIdentifier14);
        Hashtable hashtable15 = algorithms;
        DERObjectIdentifier dERObjectIdentifier15 = X9ObjectIdentifiers.ecdsa_with_SHA224;
        hashtable15.put("SHA224WITHECDSA", dERObjectIdentifier15);
        Hashtable hashtable16 = algorithms;
        DERObjectIdentifier dERObjectIdentifier16 = X9ObjectIdentifiers.ecdsa_with_SHA256;
        hashtable16.put("SHA256WITHECDSA", dERObjectIdentifier16);
        Hashtable hashtable17 = algorithms;
        DERObjectIdentifier dERObjectIdentifier17 = X9ObjectIdentifiers.ecdsa_with_SHA384;
        hashtable17.put("SHA384WITHECDSA", dERObjectIdentifier17);
        Hashtable hashtable18 = algorithms;
        DERObjectIdentifier dERObjectIdentifier18 = X9ObjectIdentifiers.ecdsa_with_SHA512;
        hashtable18.put("SHA512WITHECDSA", dERObjectIdentifier18);
        Hashtable hashtable19 = algorithms;
        DERObjectIdentifier dERObjectIdentifier19 = CryptoProObjectIdentifiers.gostR3411_94_with_gostR3410_94;
        hashtable19.put("GOST3411WITHGOST3410", dERObjectIdentifier19);
        algorithms.put("GOST3411WITHGOST3410-94", dERObjectIdentifier19);
        oids.put(dERObjectIdentifier, "MD2WITHRSA");
        oids.put(dERObjectIdentifier2, "MD5WITHRSA");
        oids.put(dERObjectIdentifier3, "SHA1WITHRSA");
        oids.put(dERObjectIdentifier4, "SHA224WITHRSA");
        oids.put(dERObjectIdentifier5, "SHA256WITHRSA");
        oids.put(dERObjectIdentifier6, "SHA384WITHRSA");
        oids.put(dERObjectIdentifier7, "SHA512WITHRSA");
        oids.put(dERObjectIdentifier8, "RIPEMD160WITHRSA");
        oids.put(dERObjectIdentifier9, "RIPEMD128WITHRSA");
        oids.put(dERObjectIdentifier10, "RIPEMD256WITHRSA");
        oids.put(dERObjectIdentifier11, "SHA1WITHDSA");
        oids.put(dERObjectIdentifier12, "SHA224WITHDSA");
        oids.put(dERObjectIdentifier13, "SHA256WITHDSA");
        oids.put(dERObjectIdentifier14, "SHA1WITHECDSA");
        oids.put(dERObjectIdentifier15, "SHA224WITHECDSA");
        oids.put(dERObjectIdentifier16, "SHA256WITHECDSA");
        oids.put(dERObjectIdentifier17, "SHA384WITHECDSA");
        oids.put(dERObjectIdentifier18, "SHA512WITHECDSA");
        oids.put(dERObjectIdentifier19, "GOST3411WITHGOST3410");
        noParams.add(dERObjectIdentifier14);
        noParams.add(dERObjectIdentifier15);
        noParams.add(dERObjectIdentifier16);
        noParams.add(dERObjectIdentifier17);
        noParams.add(dERObjectIdentifier18);
        noParams.add(dERObjectIdentifier11);
        noParams.add(dERObjectIdentifier12);
        noParams.add(dERObjectIdentifier13);
    }

    /* JADX WARN: Invalid debug info offset */
    OCSPUtil() {
    }

    /* JADX WARN: Invalid debug info offset */
    static Iterator getAlgNames() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static String getAlgorithmName(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static DERObjectIdentifier getAlgorithmOID(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static AlgorithmIdentifier getSigAlgID(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }
}
