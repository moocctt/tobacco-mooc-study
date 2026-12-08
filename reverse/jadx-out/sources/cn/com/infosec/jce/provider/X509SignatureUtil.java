package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.ASN1Null;
import cn.com.infosec.asn1.DERNull;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.x509.AlgorithmIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
class X509SignatureUtil {
    static /* synthetic */ Class class$0;
    private static final ASN1Null derNull = new DERNull();

    /* JADX WARN: Invalid debug info offset */
    X509SignatureUtil() {
    }

    /* JADX WARN: Invalid debug info offset */
    private static String getDigestAlgName(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    static String getSignatureName(AlgorithmIdentifier algorithmIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0016
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    static void setSignatureParameters(java.security.Signature r2, cn.com.infosec.asn1.DEREncodable r3) {
        /*
            return
        L3a:
        L4d:
        L66:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.provider.X509SignatureUtil.setSignatureParameters(java.security.Signature, cn.com.infosec.asn1.DEREncodable):void");
    }
}
