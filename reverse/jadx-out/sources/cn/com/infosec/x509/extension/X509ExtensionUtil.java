package cn.com.infosec.x509.extension;

import cn.com.infosec.asn1.ASN1Object;
import java.security.cert.X509Certificate;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509ExtensionUtil {
    /* JADX WARN: Invalid debug info offset */
    public static ASN1Object fromExtensionValue(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private static java.util.Collection getAlternativeName(byte[] r5) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.x509.extension.X509ExtensionUtil.getAlternativeName(byte[]):java.util.Collection");
    }

    /* JADX WARN: Invalid debug info offset */
    public static Collection getIssuerAlternativeNames(X509Certificate x509Certificate) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static Collection getSubjectAlternativeNames(X509Certificate x509Certificate) {
        return null;
    }
}
