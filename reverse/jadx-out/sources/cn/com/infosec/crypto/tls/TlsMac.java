package cn.com.infosec.crypto.tls;

import cn.com.infosec.crypto.Digest;
import cn.com.infosec.crypto.macs.HMac;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TlsMac {
    private HMac mac;
    private long seqNo;

    /* JADX WARN: Invalid debug info offset */
    protected TlsMac(Digest digest, byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected byte[] calculateMac(short s, byte[] bArr, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    protected int getSize() {
        return 0;
    }
}
