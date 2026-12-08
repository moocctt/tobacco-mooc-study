package cn.com.infosec.jce.provider;

import cn.com.infosec.x509.X509CertificatePair;
import cn.com.infosec.x509.X509StreamParserSpi;
import java.io.InputStream;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509CertPairParser extends X509StreamParserSpi {
    private InputStream currentStream;

    /* JADX WARN: Invalid debug info offset */
    private X509CertificatePair readDERCrossCertificatePair(InputStream inputStream) {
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
