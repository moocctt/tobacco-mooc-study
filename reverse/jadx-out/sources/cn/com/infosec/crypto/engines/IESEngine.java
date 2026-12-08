package cn.com.infosec.crypto.engines;

import cn.com.infosec.crypto.BasicAgreement;
import cn.com.infosec.crypto.BufferedBlockCipher;
import cn.com.infosec.crypto.CipherParameters;
import cn.com.infosec.crypto.DerivationFunction;
import cn.com.infosec.crypto.Mac;
import cn.com.infosec.crypto.params.IESParameters;
import cn.com.infosec.crypto.params.KDFParameters;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IESEngine {
    BasicAgreement agree;
    BufferedBlockCipher cipher;
    boolean forEncryption;
    DerivationFunction kdf;
    Mac mac;
    byte[] macBuf;
    IESParameters param;
    CipherParameters privParam;
    CipherParameters pubParam;

    /* JADX WARN: Invalid debug info offset */
    public IESEngine(BasicAgreement basicAgreement, DerivationFunction derivationFunction, Mac mac) {
    }

    /* JADX WARN: Invalid debug info offset */
    public IESEngine(BasicAgreement basicAgreement, DerivationFunction derivationFunction, Mac mac, BufferedBlockCipher bufferedBlockCipher) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] decryptBlock(byte[] bArr, int i, int i2, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] encryptBlock(byte[] bArr, int i, int i2, byte[] bArr2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] generateKdfBytes(KDFParameters kDFParameters, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(boolean z, CipherParameters cipherParameters, CipherParameters cipherParameters2, CipherParameters cipherParameters3) {
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] processBlock(byte[] bArr, int i, int i2) {
        return null;
    }
}
