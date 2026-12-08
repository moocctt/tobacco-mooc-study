package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERInteger;
import cn.com.infosec.asn1.DERObject;
import java.util.Enumeration;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class TBSCertList extends ASN1Encodable {
    X509Extensions crlExtensions;
    X509Name issuer;
    Time nextUpdate;
    ASN1Sequence revokedCertificates;
    ASN1Sequence seq;
    AlgorithmIdentifier signature;
    Time thisUpdate;
    DERInteger version;

    public class CRLEntry extends ASN1Encodable {
        X509Extensions crlEntryExtensions;
        Time revocationDate;
        ASN1Sequence seq;
        final /* synthetic */ TBSCertList this$0;
        DERInteger userCertificate;

        /* JADX WARN: Invalid debug info offset */
        public CRLEntry(TBSCertList tBSCertList, ASN1Sequence aSN1Sequence) {
        }

        /* JADX WARN: Invalid debug info offset */
        public X509Extensions getExtensions() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Time getRevocationDate() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public DERInteger getUserCertificate() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.asn1.ASN1Encodable
        public DERObject toASN1Object() {
            return null;
        }
    }

    private class EmptyEnumeration implements Enumeration {
        final /* synthetic */ TBSCertList this$0;

        /* JADX WARN: Invalid debug info offset */
        private EmptyEnumeration(TBSCertList tBSCertList) {
        }

        /* JADX WARN: Invalid debug info offset */
        /* synthetic */ EmptyEnumeration(TBSCertList tBSCertList, EmptyEnumeration emptyEnumeration) {
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            return null;
        }
    }

    private class RevokedCertificatesEnumeration implements Enumeration {
        private final Enumeration en;
        final /* synthetic */ TBSCertList this$0;

        /* JADX WARN: Invalid debug info offset */
        RevokedCertificatesEnumeration(TBSCertList tBSCertList, Enumeration enumeration) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // java.util.Enumeration
        public Object nextElement() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    public TBSCertList(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static TBSCertList getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static TBSCertList getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Extensions getExtensions() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public X509Name getIssuer() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Time getNextUpdate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Enumeration getRevokedCertificateEnumeration() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public CRLEntry[] getRevokedCertificates() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public AlgorithmIdentifier getSignature() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Time getThisUpdate() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getVersion() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERInteger getVersionNumber() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
