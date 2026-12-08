package cn.com.infosec.crypto.tls;

import cn.com.infosec.crypto.Digest;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CombinedHash implements Digest {
    private Digest md5;
    private Digest sha1;

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public String getAlgorithmName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public int getDigestSize() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void reset() {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void update(byte b) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.Digest
    public void update(byte[] bArr, int i, int i2) {
    }
}
