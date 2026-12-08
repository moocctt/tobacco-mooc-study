package cn.com.infosec.jce;

import cn.com.infosec.asn1.ASN1InputStream;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.x509.X509Name;
import java.security.Principal;
import java.util.Hashtable;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509Principal extends X509Name implements Principal {
    /* JADX WARN: Invalid debug info offset */
    public X509Principal(X509Name x509Name) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(Hashtable hashtable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(Vector vector, Hashtable hashtable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(Vector vector, Vector vector2) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(boolean z, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(boolean z, Hashtable hashtable, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Principal(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static ASN1Sequence readSequence(ASN1InputStream aSN1InputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x000a
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public byte[] getEncoded() {
        /*
            r2 = this;
            r0 = 0
            return r0
        L12:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.X509Principal.getEncoded():byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Principal
    public String getName() {
        return null;
    }
}
