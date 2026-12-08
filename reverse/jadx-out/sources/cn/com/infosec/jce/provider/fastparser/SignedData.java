package cn.com.infosec.jce.provider.fastparser;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SignedData {
    private static final int OPTIONS_NUM = 2;
    private int _ver;
    private Item contentInfo;
    private ArrayList daset;
    private Item digestAlgorithms;
    private ContentInfo oci;
    private ArrayList vSignerInfos;
    private ArrayList vcerts;
    private ArrayList vcrls;
    private Item version;

    /* JADX WARN: Invalid debug info offset */
    public SignedData(byte[] bArr, int i, int i2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public SignedData(byte[] bArr, Item item) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final ContentInfo getContentInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getCrls() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Collection getDigestAlgorithms() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Item getSignedContent() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getSignedContentTypeOID(byte[] bArr, Item item) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Collection getSignerInfos() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void parse(byte[] bArr, int i, int i2) {
    }
}
