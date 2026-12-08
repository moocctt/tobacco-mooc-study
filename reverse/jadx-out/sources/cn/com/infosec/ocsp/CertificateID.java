package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.ocsp.CertID;
import java.math.BigInteger;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class CertificateID {
    public static final String HASH_SHA1 = "1.3.14.3.2.26";
    private CertID id;

    /* JADX WARN: Invalid debug info offset */
    public CertificateID(CertID certID) {
    }

    /* JADX WARN: Invalid debug info offset */
    public CertificateID(String str, X509Certificate x509Certificate, BigInteger bigInteger) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0003
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public CertificateID(java.lang.String r3, java.security.cert.X509Certificate r4, java.math.BigInteger r5, java.lang.String r6) {
        /*
            r2 = this;
            return
        L60:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.CertificateID.<init>(java.lang.String, java.security.cert.X509Certificate, java.math.BigInteger, java.lang.String):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getHashAlgOID() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getIssuerKeyHash() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getIssuerNameHash() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BigInteger getSerialNumber() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public CertID toASN1Object() {
        return null;
    }
}
