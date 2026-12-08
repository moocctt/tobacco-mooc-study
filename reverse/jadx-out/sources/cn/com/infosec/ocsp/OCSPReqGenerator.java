package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.ocsp.Request;
import cn.com.infosec.asn1.x509.GeneralName;
import cn.com.infosec.asn1.x509.X509Extensions;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.List;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OCSPReqGenerator {
    private List list;
    private X509Extensions requestExtensions;
    private GeneralName requestorName;

    private class RequestObject {
        CertificateID certId;
        X509Extensions extensions;
        final /* synthetic */ OCSPReqGenerator this$0;

        /* JADX WARN: Invalid debug info offset */
        public RequestObject(OCSPReqGenerator oCSPReqGenerator, CertificateID certificateID, X509Extensions x509Extensions) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Request toRequest() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0028
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.ocsp.OCSPReq generateRequest(cn.com.infosec.asn1.DERObjectIdentifier r6, java.security.PrivateKey r7, java.security.cert.X509Certificate[] r8, java.lang.String r9, java.security.SecureRandom r10) {
        /*
            Method dump skipped, instruction units count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReqGenerator.generateRequest(cn.com.infosec.asn1.DERObjectIdentifier, java.security.PrivateKey, java.security.cert.X509Certificate[], java.lang.String, java.security.SecureRandom):cn.com.infosec.ocsp.OCSPReq");
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject makeObj(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void addRequest(CertificateID certificateID) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addRequest(CertificateID certificateID, X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0006
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.ocsp.OCSPReq generate() {
        /*
            r6 = this;
            r0 = 0
            return r0
        Lb:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReqGenerator.generate():cn.com.infosec.ocsp.OCSPReq");
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPReq generate(String str, PrivateKey privateKey, X509Certificate[] x509CertificateArr, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.ocsp.OCSPReq generate(java.lang.String r7, java.security.PrivateKey r8, java.security.cert.X509Certificate[] r9, java.lang.String r10, java.security.SecureRandom r11) {
        /*
            r6 = this;
            r0 = 0
            return r0
        L10:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.OCSPReqGenerator.generate(java.lang.String, java.security.PrivateKey, java.security.cert.X509Certificate[], java.lang.String, java.security.SecureRandom):cn.com.infosec.ocsp.OCSPReq");
    }

    /* JADX WARN: Invalid debug info offset */
    public Iterator getSignatureAlgNames() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setRequestExtensions(X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setRequestorName(GeneralName generalName) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setRequestorName(X500Principal x500Principal) {
    }
}
