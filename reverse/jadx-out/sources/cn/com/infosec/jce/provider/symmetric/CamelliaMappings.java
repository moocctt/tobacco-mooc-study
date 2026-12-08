package cn.com.infosec.jce.provider.symmetric;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.ntt.NTTObjectIdentifiers;
import java.util.HashMap;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CamelliaMappings extends HashMap {
    public CamelliaMappings() {
        put("AlgorithmParameters.CAMELLIA", "cn.com.infosec.jce.provider.symmetric.Camellia$AlgParams");
        StringBuilder sb = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        DERObjectIdentifier dERObjectIdentifier = NTTObjectIdentifiers.id_camellia128_cbc;
        sb.append(dERObjectIdentifier);
        put(sb.toString(), "CAMELLIA");
        StringBuilder sb2 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        DERObjectIdentifier dERObjectIdentifier2 = NTTObjectIdentifiers.id_camellia192_cbc;
        sb2.append(dERObjectIdentifier2);
        put(sb2.toString(), "CAMELLIA");
        StringBuilder sb3 = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        DERObjectIdentifier dERObjectIdentifier3 = NTTObjectIdentifiers.id_camellia256_cbc;
        sb3.append(dERObjectIdentifier3);
        put(sb3.toString(), "CAMELLIA");
        put("AlgorithmParameterGenerator.CAMELLIA", "cn.com.infosec.jce.provider.symmetric.Camellia$AlgParamGen");
        put("Alg.Alias.AlgorithmParameterGenerator." + dERObjectIdentifier, "CAMELLIA");
        put("Alg.Alias.AlgorithmParameterGenerator." + dERObjectIdentifier2, "CAMELLIA");
        put("Alg.Alias.AlgorithmParameterGenerator." + dERObjectIdentifier3, "CAMELLIA");
        put("Cipher.CAMELLIA", "cn.com.infosec.jce.provider.symmetric.Camellia$ECB");
        put("Cipher." + dERObjectIdentifier, "cn.com.infosec.jce.provider.symmetric.Camellia$CBC");
        put("Cipher." + dERObjectIdentifier2, "cn.com.infosec.jce.provider.symmetric.Camellia$CBC");
        put("Cipher." + dERObjectIdentifier3, "cn.com.infosec.jce.provider.symmetric.Camellia$CBC");
        put("Cipher.CAMELLIARFC3211WRAP", "cn.com.infosec.jce.provider.symmetric.Camellia$RFC3211Wrap");
        put("Cipher.CAMELLIAWRAP", "cn.com.infosec.jce.provider.symmetric.Camellia$Wrap");
        StringBuilder sb4 = new StringBuilder("Alg.Alias.Cipher.");
        DERObjectIdentifier dERObjectIdentifier4 = NTTObjectIdentifiers.id_camellia128_wrap;
        sb4.append(dERObjectIdentifier4);
        put(sb4.toString(), "CAMELLIAWRAP");
        StringBuilder sb5 = new StringBuilder("Alg.Alias.Cipher.");
        DERObjectIdentifier dERObjectIdentifier5 = NTTObjectIdentifiers.id_camellia192_wrap;
        sb5.append(dERObjectIdentifier5);
        put(sb5.toString(), "CAMELLIAWRAP");
        StringBuilder sb6 = new StringBuilder("Alg.Alias.Cipher.");
        DERObjectIdentifier dERObjectIdentifier6 = NTTObjectIdentifiers.id_camellia256_wrap;
        sb6.append(dERObjectIdentifier6);
        put(sb6.toString(), "CAMELLIAWRAP");
        put("KeyGenerator.CAMELLIA", "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen");
        put("KeyGenerator." + dERObjectIdentifier4, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen128");
        put("KeyGenerator." + dERObjectIdentifier5, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen192");
        put("KeyGenerator." + dERObjectIdentifier6, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen256");
        put("KeyGenerator." + dERObjectIdentifier, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen128");
        put("KeyGenerator." + dERObjectIdentifier2, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen192");
        put("KeyGenerator." + dERObjectIdentifier3, "cn.com.infosec.jce.provider.symmetric.Camellia$KeyGen256");
    }
}
