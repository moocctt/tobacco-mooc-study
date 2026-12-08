package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.ASN1Set;
import cn.com.infosec.x509.X509AttributeCertificate;
import cn.com.infosec.x509.X509StreamParserSpi;
import java.io.InputStream;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509AttrCertParser extends X509StreamParserSpi {
    private static final PEMUtil PEM_PARSER = new PEMUtil("ATTRIBUTE CERTIFICATE");
    private InputStream currentStream;
    private ASN1Set sData;
    private int sDataObjectCount;

    /* JADX WARN: Invalid debug info offset */
    private X509AttributeCertificate getCertificate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private X509AttributeCertificate readDERCertificate(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private X509AttributeCertificate readPEMCertificate(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509StreamParserSpi
    public void engineInit(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509StreamParserSpi
    public Object engineRead() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509StreamParserSpi
    public Collection engineReadAll() {
        return null;
    }
}
