package cn.com.infosec.mozilla;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERBitString;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.mozilla.PublicKeyAndChallenge;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SignedPublicKeyAndChallenge extends ASN1Encodable {
    private PublicKeyAndChallenge pkac;
    private DERBitString signature;
    private AlgorithmIdentifier signatureAlgorithm;
    private ASN1Sequence spkacSeq;

    /* JADX WARN: Invalid debug info offset */
    public SignedPublicKeyAndChallenge(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence toDERSequence(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.security.PublicKey getPublicKey(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            return r0
        L29:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mozilla.SignedPublicKeyAndChallenge.getPublicKey(java.lang.String):java.security.PublicKey");
    }

    /* JADX WARN: Invalid debug info offset */
    public PublicKeyAndChallenge getPublicKeyAndChallenge() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean verify(String str) {
        return false;
    }
}
