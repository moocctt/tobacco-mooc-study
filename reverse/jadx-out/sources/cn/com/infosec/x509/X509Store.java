package cn.com.infosec.x509;

import cn.com.infosec.util.Selector;
import cn.com.infosec.util.Store;
import java.security.Provider;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509Store implements Store {
    private Provider _provider;
    private X509StoreSpi _spi;

    /* JADX WARN: Invalid debug info offset */
    private X509Store(Provider provider, X509StoreSpi x509StoreSpi) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static X509Store createStore(X509Util.Implementation implementation, X509StoreParameters x509StoreParameters) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Store getInstance(String str, X509StoreParameters x509StoreParameters) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Store getInstance(String str, X509StoreParameters x509StoreParameters, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509Store getInstance(String str, X509StoreParameters x509StoreParameters, Provider provider) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.util.Store
    public Collection getMatches(Selector selector) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Provider getProvider() {
        return null;
    }
}
