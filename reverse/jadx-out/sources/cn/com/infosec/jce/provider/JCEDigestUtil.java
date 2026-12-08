package cn.com.infosec.jce.provider;

import cn.com.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.nist.NISTObjectIdentifiers;
import cn.com.infosec.asn1.oiw.OIWObjectIdentifiers;
import cn.com.infosec.asn1.pkcs.PKCSObjectIdentifiers;
import cn.com.infosec.crypto.Digest;
import cn.com.infosec.mobile.android.framework.crypto.IHSM;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class JCEDigestUtil {
    private static Set md5 = new HashSet();
    private static Set sha1 = new HashSet();
    private static Set sha224 = new HashSet();
    private static Set sha256 = new HashSet();
    private static Set sha384 = new HashSet();
    private static Set sha512 = new HashSet();
    private static Map oids = new HashMap();

    static {
        md5.add("MD5");
        Set set = md5;
        DERObjectIdentifier dERObjectIdentifier = PKCSObjectIdentifiers.md5;
        set.add(dERObjectIdentifier.getId());
        sha1.add(IHSM.SHA1);
        sha1.add(McElieceCCA2KeyGenParameterSpec.SHA1);
        Set set2 = sha1;
        DERObjectIdentifier dERObjectIdentifier2 = OIWObjectIdentifiers.idSHA1;
        set2.add(dERObjectIdentifier2.getId());
        sha224.add("SHA224");
        sha224.add(McElieceCCA2KeyGenParameterSpec.SHA224);
        Set set3 = sha224;
        DERObjectIdentifier dERObjectIdentifier3 = NISTObjectIdentifiers.id_sha224;
        set3.add(dERObjectIdentifier3.getId());
        sha256.add("SHA256");
        sha256.add("SHA-256");
        Set set4 = sha256;
        DERObjectIdentifier dERObjectIdentifier4 = NISTObjectIdentifiers.id_sha256;
        set4.add(dERObjectIdentifier4.getId());
        sha384.add("SHA384");
        sha384.add(McElieceCCA2KeyGenParameterSpec.SHA384);
        Set set5 = sha384;
        DERObjectIdentifier dERObjectIdentifier5 = NISTObjectIdentifiers.id_sha384;
        set5.add(dERObjectIdentifier5.getId());
        sha512.add("SHA512");
        sha512.add("SHA-512");
        Set set6 = sha512;
        DERObjectIdentifier dERObjectIdentifier6 = NISTObjectIdentifiers.id_sha512;
        set6.add(dERObjectIdentifier6.getId());
        oids.put("MD5", dERObjectIdentifier);
        oids.put(dERObjectIdentifier.getId(), dERObjectIdentifier);
        oids.put(IHSM.SHA1, dERObjectIdentifier2);
        oids.put(McElieceCCA2KeyGenParameterSpec.SHA1, dERObjectIdentifier2);
        oids.put(dERObjectIdentifier2.getId(), dERObjectIdentifier2);
        oids.put("SHA224", dERObjectIdentifier3);
        oids.put(McElieceCCA2KeyGenParameterSpec.SHA224, dERObjectIdentifier3);
        oids.put(dERObjectIdentifier3.getId(), dERObjectIdentifier3);
        oids.put("SHA256", dERObjectIdentifier4);
        oids.put("SHA-256", dERObjectIdentifier4);
        oids.put(dERObjectIdentifier4.getId(), dERObjectIdentifier4);
        oids.put("SHA384", dERObjectIdentifier5);
        oids.put(McElieceCCA2KeyGenParameterSpec.SHA384, dERObjectIdentifier5);
        oids.put(dERObjectIdentifier5.getId(), dERObjectIdentifier5);
        oids.put("SHA512", dERObjectIdentifier6);
        oids.put("SHA-512", dERObjectIdentifier6);
        oids.put(dERObjectIdentifier6.getId(), dERObjectIdentifier6);
    }

    /* JADX WARN: Invalid debug info offset */
    JCEDigestUtil() {
    }

    /* JADX WARN: Invalid debug info offset */
    static Digest getDigest(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static DERObjectIdentifier getOID(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static boolean isSameDigest(String str, String str2) {
        return false;
    }
}
