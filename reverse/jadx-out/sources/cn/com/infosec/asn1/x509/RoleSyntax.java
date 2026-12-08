package cn.com.infosec.asn1.x509;

import cn.com.infosec.asn1.ASN1Encodable;
import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.DERObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class RoleSyntax extends ASN1Encodable {
    private GeneralNames roleAuthority;
    private GeneralName roleName;

    /* JADX WARN: Invalid debug info offset */
    public RoleSyntax(ASN1Sequence aSN1Sequence) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RoleSyntax(GeneralName generalName) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RoleSyntax(GeneralNames generalNames, GeneralName generalName) {
    }

    /* JADX WARN: Invalid debug info offset */
    public RoleSyntax(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static RoleSyntax getInstance(Object obj) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralNames getRoleAuthority() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String[] getRoleAuthorityAsString() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public GeneralName getRoleName() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getRoleNameAsString() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1Encodable
    public DERObject toASN1Object() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String toString() {
        return null;
    }
}
