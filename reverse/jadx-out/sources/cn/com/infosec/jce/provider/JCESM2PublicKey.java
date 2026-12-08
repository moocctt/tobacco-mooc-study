package cn.com.infosec.jce.provider;

import java.security.PublicKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCESM2PublicKey implements PublicKey {
    private int bits;
    private byte[] encoded;
    private byte[] head;
    private byte[] x;
    private byte[] y;

    /* JADX WARN: Invalid debug info offset */
    public JCESM2PublicKey() {
    }

    /* JADX WARN: Invalid debug info offset */
    public JCESM2PublicKey(byte[] bArr) {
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
    public int getBits() {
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
    public byte[] getX() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getY() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBits(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setX(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setY(byte[] bArr) {
    }
}
