package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.DERObjectIdentifier;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509ExtensionsGenerator {
    private Vector extOrdering;
    private Hashtable extensions;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public void addExtension(cn.com.infosec.asn1.DERObjectIdentifier r3, boolean r4, cn.com.infosec.asn1.DEREncodable r5) {
        /*
            r2 = this;
            return
        L15:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.asn1.x509.X509ExtensionsGenerator.addExtension(cn.com.infosec.asn1.DERObjectIdentifier, boolean, cn.com.infosec.asn1.DEREncodable):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public void addExtension(DERObjectIdentifier dERObjectIdentifier, boolean z, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Extensions generate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public void reset() {
    }
}
