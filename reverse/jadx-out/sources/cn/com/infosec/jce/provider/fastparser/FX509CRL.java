package cn.com.infosec.jce.provider.fastparser;

import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class FX509CRL {
    private Item TBSCertList;
    private Item crlExtensions;
    private byte[] input;
    private Item issuer;
    private Item nextUpdate;
    private Item revokedCertificates;
    private Item signature;
    private Item signatureAlgorithm;
    private Item signatureValue;
    private Item thisUpdate;
    private Item version;
    private Vector vsn;

    /* JADX WARN: Invalid debug info offset */
    public FX509CRL() {
    }

    /* JADX WARN: Invalid debug info offset */
    public FX509CRL(byte[] bArr, Item item) {
    }

    /* JADX WARN: Invalid debug info offset */
    private void fetchSN(byte[] bArr, int i, int i2, Vector vector) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    static byte[] readCRL(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getIssuer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getItemData(Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getItemDataAndTag(Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getNextUpdate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Vector getRevokedCertificateSNs() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getSignature() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getSignatureAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getSignatureValue() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getTBSCertList() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getThisUpdate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void parse(byte[] bArr, int i, int i2) {
    }
}
