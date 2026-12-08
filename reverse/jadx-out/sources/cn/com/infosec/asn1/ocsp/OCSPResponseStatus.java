package cn.com.infosec.asn1.ocsp;

import cn.com.infosec.asn1.DEREnumerated;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class OCSPResponseStatus extends DEREnumerated {
    public static final int INTERNAL_ERROR = 2;
    public static final int MALFORMED_REQUEST = 1;
    public static final int SIG_REQUIRED = 5;
    public static final int SUCCESSFUL = 0;
    public static final int TRY_LATER = 3;
    public static final int UNAUTHORIZED = 6;

    /* JADX WARN: Invalid debug info offset */
    public OCSPResponseStatus(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public OCSPResponseStatus(DEREnumerated dEREnumerated) {
    }
}
