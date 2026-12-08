package cn.com.infosec.x509;

import cn.com.infosec.util.Selector;
import java.security.cert.PKIXParameters;
import java.util.Set;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ExtendedPKIXBuilderParameters extends ExtendedPKIXParameters {
    private Set excludedCerts;
    private int maxPathLength;

    /* JADX WARN: Invalid debug info offset */
    public ExtendedPKIXBuilderParameters(Set set, Selector selector) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static ExtendedPKIXParameters getInstance(PKIXParameters pKIXParameters) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.ExtendedPKIXParameters, java.security.cert.PKIXParameters, java.security.cert.CertPathParameters
    public Object clone() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Set getExcludedCerts() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getMaxPathLength() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public void setExcludedCerts(Set set) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setMaxPathLength(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.x509.ExtendedPKIXParameters
    protected void setParams(PKIXParameters pKIXParameters) {
    }
}
