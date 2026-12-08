package cn.com.infosec.crypto.tls;

import cn.com.infosec.asn1.x509.X509CertificateStructure;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class AlwaysValidVerifyer implements CertificateVerifyer {
    @Override // cn.com.infosec.crypto.tls.CertificateVerifyer
    public boolean isValid(X509CertificateStructure[] x509CertificateStructureArr) {
        return true;
    }
}
