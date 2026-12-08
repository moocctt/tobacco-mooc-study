package cn.com.infosec.jce.provider.symmetric;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.kisa.KISAObjectIdentifiers;
import java.util.HashMap;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SEEDMappings extends HashMap {
    public SEEDMappings() {
        put("AlgorithmParameters.SEED", "cn.com.infosec.jce.provider.symmetric.SEED$AlgParams");
        StringBuilder sb = new StringBuilder("Alg.Alias.AlgorithmParameters.");
        DERObjectIdentifier dERObjectIdentifier = KISAObjectIdentifiers.id_seedCBC;
        sb.append(dERObjectIdentifier);
        put(sb.toString(), "SEED");
        put("AlgorithmParameterGenerator.SEED", "cn.com.infosec.jce.provider.symmetric.SEED$AlgParamGen");
        put("Alg.Alias.AlgorithmParameterGenerator." + dERObjectIdentifier, "SEED");
        put("Cipher.SEED", "cn.com.infosec.jce.provider.symmetric.SEED$ECB");
        put("Cipher." + dERObjectIdentifier, "cn.com.infosec.jce.provider.symmetric.SEED$CBC");
        put("Cipher.SEEDWRAP", "cn.com.infosec.jce.provider.symmetric.SEED$Wrap");
        StringBuilder sb2 = new StringBuilder("Alg.Alias.Cipher.");
        DERObjectIdentifier dERObjectIdentifier2 = KISAObjectIdentifiers.id_npki_app_cmsSeed_wrap;
        sb2.append(dERObjectIdentifier2);
        put(sb2.toString(), "SEEDWRAP");
        put("KeyGenerator.SEED", "cn.com.infosec.jce.provider.symmetric.SEED$KeyGen");
        put("KeyGenerator." + dERObjectIdentifier, "cn.com.infosec.jce.provider.symmetric.SEED$KeyGen");
        put("KeyGenerator." + dERObjectIdentifier2, "cn.com.infosec.jce.provider.symmetric.SEED$KeyGen");
    }
}
