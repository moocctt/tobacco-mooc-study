package cn.com.infosec.crypto.paddings;

import java.security.SecureRandom;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ISO10126d2Padding implements BlockCipherPadding {
    SecureRandom random;

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.paddings.BlockCipherPadding
    public int addPadding(byte[] bArr, int i) {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.paddings.BlockCipherPadding
    public String getPaddingName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.paddings.BlockCipherPadding
    public void init(SecureRandom secureRandom) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.crypto.paddings.BlockCipherPadding
    public int padCount(byte[] bArr) {
        return 0;
    }
}
