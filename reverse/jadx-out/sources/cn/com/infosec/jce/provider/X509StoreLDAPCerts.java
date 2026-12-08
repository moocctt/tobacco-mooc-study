package cn.com.infosec.jce.provider;

import cn.com.infosec.util.Selector;
import cn.com.infosec.x509.X509CertStoreSelector;
import cn.com.infosec.x509.X509StoreParameters;
import cn.com.infosec.x509.X509StoreSpi;
import cn.com.infosec.x509.util.LDAPStoreHelper;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509StoreLDAPCerts extends X509StoreSpi {
    private LDAPStoreHelper helper;

    /* JADX WARN: Invalid debug info offset */
    private Collection getCertificatesFromCrossCertificatePairs(X509CertStoreSelector x509CertStoreSelector) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509StoreSpi
    public Collection engineGetMatches(Selector selector) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.X509StoreSpi
    public void engineInit(X509StoreParameters x509StoreParameters) {
    }
}
