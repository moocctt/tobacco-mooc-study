package cn.com.infosec.jce.provider;

import cn.com.infosec.util.CollectionStore;
import cn.com.infosec.util.Selector;
import cn.com.infosec.x509.X509StoreParameters;
import cn.com.infosec.x509.X509StoreSpi;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509StoreCertPairCollection extends X509StoreSpi {
    private CollectionStore _store;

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
