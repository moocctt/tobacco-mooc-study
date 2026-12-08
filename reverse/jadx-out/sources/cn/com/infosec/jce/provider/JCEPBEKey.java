package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.crypto.CipherParameters;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCEPBEKey implements PBEKey {
    String algorithm;
    int digest;
    int ivSize;
    int keySize;
    DERObjectIdentifier oid;
    CipherParameters param;
    PBEKeySpec pbeKeySpec;
    boolean tryWrong;
    int type;

    /* JADX WARN: Invalid debug info offset */
    public JCEPBEKey(String str, DERObjectIdentifier dERObjectIdentifier, int i, int i2, int i3, int i4, PBEKeySpec pBEKeySpec, CipherParameters cipherParameters) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public String getAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    int getDigest() {
        return 0;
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
    @Override // javax.crypto.interfaces.PBEKey
    public int getIterationCount() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    int getIvSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    int getKeySize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObjectIdentifier getOID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    CipherParameters getParam() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.interfaces.PBEKey
    public char[] getPassword() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // javax.crypto.interfaces.PBEKey
    public byte[] getSalt() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    int getType() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    void setTryWrongPKCS12Zero(boolean z) {
    }

    /* JADX WARN: Invalid debug info offset */
    boolean shouldTryWrongPKCS12() {
        return false;
    }
}
