package cn.com.infosec.asn1.isismtt.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1TaggedObject;
import cn.com.infosec.asn1.DERObject;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.asn1.isismtt.ISISMTTObjectIdentifiers;
import cn.com.infosec.asn1.x500.DirectoryString;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class NamingAuthority extends ASN1Encodable {
    public static final DERObjectIdentifier id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern;
    private DERObjectIdentifier namingAuthorityId;
    private DirectoryString namingAuthorityText;
    private String namingAuthorityUrl;

    static {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(ISISMTTObjectIdentifiers.id_isismtt_at_namingAuthorities);
        stringBuffer.append(".1");
        id_isismtt_at_namingAuthorities_RechtWirtschaftSteuern = new DERObjectIdentifier(stringBuffer.toString());
    }

    /* JADX WARN: Invalid debug info offset */
    private NamingAuthority(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public NamingAuthority(DERObjectIdentifier dERObjectIdentifier, String str, DirectoryString directoryString) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static NamingAuthority getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public static NamingAuthority getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DERObjectIdentifier getNamingAuthorityId() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public DirectoryString getNamingAuthorityText() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getNamingAuthorityUrl() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }
}
