package cn.com.infosec.ocsp;

import cn.com.infosec.asn1.DERGeneralizedTime;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.ocsp.CertStatus;
import cn.com.infosec.asn1.ocsp.SingleResponse;
import cn.com.infosec.asn1.x509.X509Extensions;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BasicOCSPRespGenerator {
    private List list;
    private RespID responderID;
    private X509Extensions responseExtensions;

    private class ResponseObject {
        CertificateID certId;
        CertStatus certStatus;
        X509Extensions extensions;
        DERGeneralizedTime nextUpdate;
        final /* synthetic */ BasicOCSPRespGenerator this$0;
        DERGeneralizedTime thisUpdate;

        /* JADX WARN: Invalid debug info offset */
        public ResponseObject(BasicOCSPRespGenerator basicOCSPRespGenerator, CertificateID certificateID, CertificateStatus certificateStatus, Date date, Date date2, X509Extensions x509Extensions) {
        }

        /* JADX WARN: Invalid debug info offset */
        public SingleResponse toResponse() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public BasicOCSPRespGenerator(RespID respID) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BasicOCSPRespGenerator(PublicKey publicKey) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private cn.com.infosec.ocsp.BasicOCSPResp generateResponse(java.lang.String r7, java.security.PrivateKey r8, java.security.cert.X509Certificate[] r9, java.util.Date r10, java.lang.String r11, java.security.SecureRandom r12) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.ocsp.BasicOCSPRespGenerator.generateResponse(java.lang.String, java.security.PrivateKey, java.security.cert.X509Certificate[], java.util.Date, java.lang.String, java.security.SecureRandom):cn.com.infosec.ocsp.BasicOCSPResp");
    }

    /* JADX WARN: Invalid debug info offset */
    private DERObject makeObj(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void addResponse(CertificateID certificateID, CertificateStatus certificateStatus) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addResponse(CertificateID certificateID, CertificateStatus certificateStatus, X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addResponse(CertificateID certificateID, CertificateStatus certificateStatus, Date date, X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void addResponse(CertificateID certificateID, CertificateStatus certificateStatus, Date date, Date date2, X509Extensions x509Extensions) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BasicOCSPResp generate(String str, PrivateKey privateKey, X509Certificate[] x509CertificateArr, Date date, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public BasicOCSPResp generate(String str, PrivateKey privateKey, X509Certificate[] x509CertificateArr, Date date, String str2, SecureRandom secureRandom) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Iterator getSignatureAlgNames() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setResponseExtensions(X509Extensions x509Extensions) {
    }
}
