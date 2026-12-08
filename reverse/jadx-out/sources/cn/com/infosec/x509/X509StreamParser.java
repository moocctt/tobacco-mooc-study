package cn.com.infosec.x509;

import cn.com.infosec.x509.util.StreamParser;
import java.io.InputStream;
import java.security.Provider;
import java.util.Collection;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class X509StreamParser implements StreamParser {
    private Provider _provider;
    private X509StreamParserSpi _spi;

    /* JADX WARN: Invalid debug info offset */
    private X509StreamParser(Provider provider, X509StreamParserSpi x509StreamParserSpi) {
    }

    /* JADX WARN: Invalid debug info offset */
    private static X509StreamParser createParser(X509Util.Implementation implementation) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509StreamParser getInstance(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509StreamParser getInstance(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static X509StreamParser getInstance(String str, Provider provider) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Provider getProvider() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void init(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.util.StreamParser
    public Object read() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.util.StreamParser
    public Collection readAll() {
        return null;
    }
}
