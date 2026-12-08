package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.pkcs.PrivateKeyInfo;
import cn.com.infosec.crypto.params.ECPrivateKeyParameters;
import cn.com.infosec.jce.interfaces.ECPointEncoder;
import cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier;
import cn.com.infosec.jce.spec.ECPrivateKeySpec;
import java.math.BigInteger;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCEECPrivateKey implements ECPrivateKey, cn.com.infosec.jce.interfaces.ECPrivateKey, PKCS12BagAttributeCarrier, ECPointEncoder {
    private String algorithm;
    private PKCS12BagAttributeCarrier attrCarrier;
    private BigInteger d;
    private ECParameterSpec ecSpec;
    private boolean withCompression;

    /* JADX WARN: Invalid debug info offset */
    protected JCEECPrivateKey() {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(PrivateKeyInfo privateKeyInfo) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, cn.com.infosec.jce.spec.ECParameterSpec eCParameterSpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, ECPrivateKeyParameters eCPrivateKeyParameters, ECParameterSpec eCParameterSpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, JCEECPrivateKey jCEECPrivateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, ECPrivateKeySpec eCPrivateKeySpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(String str, java.security.spec.ECPrivateKeySpec eCPrivateKeySpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPrivateKey(ECPrivateKey eCPrivateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    cn.com.infosec.jce.spec.ECParameterSpec engineGetSpec() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public String getAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public DEREncodable getBagAttribute(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.ECPrivateKey
    public BigInteger getD() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public String getFormat() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.ECKey
    public cn.com.infosec.jce.spec.ECParameterSpec getParameters() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(DERObjectIdentifier dERObjectIdentifier, DEREncodable dEREncodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.ECPointEncoder
    public void setPointFormat(String str) {
    }
}
