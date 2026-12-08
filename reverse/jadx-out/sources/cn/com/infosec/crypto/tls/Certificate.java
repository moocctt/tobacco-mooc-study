package cn.com.infosec.crypto.tls;

import cn.com.infosec.asn1.x509.X509CertificateStructure;
import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Certificate {
    protected X509CertificateStructure[] certs;

    /* JADX WARN: Invalid debug info offset */
    private Certificate(X509CertificateStructure[] x509CertificateStructureArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    protected static Certificate parse(InputStream inputStream) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509CertificateStructure[] getCerts() {
        return null;
    }
}
