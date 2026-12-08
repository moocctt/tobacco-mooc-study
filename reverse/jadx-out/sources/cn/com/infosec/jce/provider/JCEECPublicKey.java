package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.cryptopro.GOST3410PublicKeyAlgParameters;
import cn.com.infosec.crypto.params.ECDomainParameters;
import cn.com.infosec.crypto.params.ECPublicKeyParameters;
import cn.com.infosec.jce.interfaces.ECPointEncoder;
import cn.com.infosec.jce.spec.ECPublicKeySpec;
import cn.com.infosec.math.ec.ECPoint;
import java.math.BigInteger;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCEECPublicKey implements ECPublicKey, cn.com.infosec.jce.interfaces.ECPublicKey, ECPointEncoder {
    private String algorithm;
    private ECParameterSpec ecSpec;
    private GOST3410PublicKeyAlgParameters gostParams;
    private ECPoint q;
    private boolean withCompression;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0023
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    JCEECPublicKey(cn.com.infosec.asn1.x509.SubjectPublicKeyInfo r14) {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.JCEECPublicKey.<init>(cn.com.infosec.asn1.x509.SubjectPublicKeyInfo):void");
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, cn.com.infosec.jce.spec.ECParameterSpec eCParameterSpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, ECPublicKeyParameters eCPublicKeyParameters, ECParameterSpec eCParameterSpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, JCEECPublicKey jCEECPublicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, ECPublicKeySpec eCPublicKeySpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(String str, java.security.spec.ECPublicKeySpec eCPublicKeySpec) {
    }

    /* JADX WARN: Invalid debug info offset */
    JCEECPublicKey(ECPublicKey eCPublicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    private ECParameterSpec createSpec(EllipticCurve ellipticCurve, ECDomainParameters eCDomainParameters) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private void extractBytes(byte[] bArr, int i, BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    ECPoint engineGetQ() {
        return null;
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
    @Override // cn.com.infosec.jce.interfaces.ECPublicKey
    public ECPoint getQ() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.interfaces.ECPublicKey
    public java.security.spec.ECPoint getW() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.ECPointEncoder
    public void setPointFormat(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public String toString() {
        return null;
    }
}
