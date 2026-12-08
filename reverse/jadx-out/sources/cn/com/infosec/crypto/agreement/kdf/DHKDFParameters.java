package cn.com.infosec.crypto.agreement.kdf;

import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.crypto.DerivationParameters;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DHKDFParameters implements DerivationParameters {
    private final DERObjectIdentifier algorithm;
    private final byte[] extraInfo;
    private final int keySize;
    private final byte[] z;

    /* JADX WARN: Invalid debug info offset */
    public DHKDFParameters(DERObjectIdentifier dERObjectIdentifier, int i, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DHKDFParameters(DERObjectIdentifier dERObjectIdentifier, int i, byte[] bArr, byte[] bArr2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObjectIdentifier getAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getExtraInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getKeySize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getZ() {
        return null;
    }
}
