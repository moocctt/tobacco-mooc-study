package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.ocsp.OCSPResponse;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OCSPResp {
    private OCSPResponse resp;

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0005
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private OCSPResp(cn.com.infosec.asn1.ASN1InputStream r4) {
        /*
            r3 = this;
            return
        L10:
        L27:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPResp.<init>(cn.com.infosec.asn1.ASN1InputStream):void");
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPResp(OCSPResponse oCSPResponse) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPResp(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPResp(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0016
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public java.lang.Object getResponseObject() {
        /*
            r4 = this;
            r0 = 0
            return r0
        L31:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPResp.getResponseObject():java.lang.Object");
    }

    /* JADX WARN: Invalid debug info offset */
    public int getStatus() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }
}
