package cn.com.infosec.jce.provider.fastparser;

import java.util.ArrayList;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class FastPkcs7 {
    private ArrayList certs;
    private int contentType;
    private Item contents;
    private ArrayList crls;
    private ArrayList daset;
    private Item data;
    private Item digest;
    private String digestAlgorithm;
    private String digestEncryptionAlgorithm;
    private EnvelopedData ed;
    private byte[] encryptedContentInfo;
    private byte[] encryptedContentInfoAlgId;
    private String encryptedContentInfoAlgIdStr;
    private byte[] encryptedContentInfoIvParam;
    private byte[] p7b;
    private Item rawData;
    private ArrayList recipientInfos;
    private Item signCert;
    private int signVersion;
    private ArrayList signerInfos;
    private int version;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private boolean compareDN(byte[] r3, int r4, int r5, byte[] r6, int r7, int r8) {
        /*
            r2 = this;
            r0 = 0
            return r0
        L38:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.fastparser.FastPkcs7.compareDN(byte[], int, int, byte[], int, int):boolean");
    }

    /* JADX WARN: Invalid debug info offset */
    public static void main(String[] strArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public final ArrayList getCerts() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final int getContentType() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public final ArrayList getCrls() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getDigest() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final String getDigestAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final ArrayList getDigestAlgorithms() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final String getDigestEncryptionAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final byte[] getEncryptedContentInfo() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final String getEncryptedContentInfoAlgIdStr() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final byte[] getEncryptedContentInfoIvParam() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final EnvelopedData getEnvelopedData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public byte[] getPkcs7(byte[] r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        Ld:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.fastparser.FastPkcs7.getPkcs7(byte[]):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getRawData() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final ArrayList getRecipientInfos() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final Item getSignCert() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public final int getSignInfoVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public final int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean pkcs7SignedData(byte[] bArr) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void printSignerInfo(byte[] bArr, SignerInfo signerInfo) {
    }
}
