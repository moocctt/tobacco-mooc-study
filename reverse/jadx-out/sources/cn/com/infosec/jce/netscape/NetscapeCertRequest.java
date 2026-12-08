package cn.com.infosec.jce.netscape;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERBitString;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;
import java.security.PrivateKey;
import java.security.PublicKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NetscapeCertRequest extends ASN1Encodable {
    String challenge;
    DERBitString content;
    AlgorithmIdentifier keyAlg;
    PublicKey pubkey;
    AlgorithmIdentifier sigAlg;
    byte[] sigBits;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public NetscapeCertRequest(cn.com.infosec.asn1.ASN1Sequence r5) {
        /*
            r4 = this;
            return
        La9:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.netscape.NetscapeCertRequest.<init>(cn.com.infosec.asn1.ASN1Sequence):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public NetscapeCertRequest(String str, AlgorithmIdentifier algorithmIdentifier, PublicKey publicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NetscapeCertRequest(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.asn1.DERObject getKeySpec() {
        /*
            r3 = this;
            r0 = 0
            return r0
        L24:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.netscape.NetscapeCertRequest.getKeySpec():cn.com.infosec.asn1.DERObject");
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence getReq(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getChallenge() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AlgorithmIdentifier getKeyAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public PublicKey getPublicKey() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AlgorithmIdentifier getSigningAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setChallenge(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setKeyAlgorithm(AlgorithmIdentifier algorithmIdentifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setPublicKey(PublicKey publicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setSigningAlgorithm(AlgorithmIdentifier algorithmIdentifier) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void sign(PrivateKey privateKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0039
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void sign(java.security.PrivateKey r5, java.security.SecureRandom r6) {
        /*
            r4 = this;
            return
        L52:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.netscape.NetscapeCertRequest.sign(java.security.PrivateKey, java.security.SecureRandom):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public cn.com.infosec.asn1.DERObject toASN1Object() {
        /*
            r4 = this;
            r0 = 0
            return r0
        L11:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.netscape.NetscapeCertRequest.toASN1Object():cn.com.infosec.asn1.DERObject");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify(String str) {
        return false;
    }
}
