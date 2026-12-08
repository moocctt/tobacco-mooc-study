package cn.com.infosec.asn1.util;

import cn.com.infosec.asn1.ASN1Sequence;
import cn.com.infosec.asn1.ASN1Set;
import cn.com.infosec.asn1.DERConstructedSequence;
import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERObjectIdentifier;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class SubjectDNUtil {
    private static final DERObjectIdentifier CN = new DERObjectIdentifier("2.5.4.3");
    private static final String SORTDN_CN_FIRST = "cnfirst";
    private static final String SORTDN_CN_LAST = "cnlast";

    public static DEREncodable sortDN(ASN1Sequence aSN1Sequence, String str) {
        String property = System.getProperty(str);
        if (property != null && !property.equals("")) {
            if (((DERObjectIdentifier) ((ASN1Sequence) ((ASN1Set) aSN1Sequence.getObjectAt(0)).getObjectAt(0)).getObjectAt(0)).equals(CN)) {
                if (!property.toLowerCase().equals(SORTDN_CN_FIRST) && property.toLowerCase().equals(SORTDN_CN_LAST)) {
                    return turnDN(aSN1Sequence);
                }
            } else {
                if (property.toLowerCase().equals(SORTDN_CN_FIRST)) {
                    return turnDN(aSN1Sequence);
                }
                if (property.toLowerCase().equals(SORTDN_CN_LAST)) {
                }
            }
        }
        return aSN1Sequence;
    }

    private static DEREncodable turnDN(ASN1Sequence aSN1Sequence) {
        DERConstructedSequence dERConstructedSequence = new DERConstructedSequence();
        int size = aSN1Sequence.size();
        for (int i = 0; i < size; i++) {
            dERConstructedSequence.addObject(aSN1Sequence.getObjectAt((size - i) - 1));
        }
        return dERConstructedSequence;
    }
}
