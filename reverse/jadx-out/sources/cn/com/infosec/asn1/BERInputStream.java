package cn.com.infosec.asn1;

import java.io.InputStream;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BERInputStream extends DERInputStream {
    private static final DERObject END_OF_STREAM = new DERObject() { // from class: cn.com.infosec.asn1.BERInputStream.1
        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.asn1.DERObject
        void encode(DEROutputStream dEROutputStream) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
        public boolean equals(Object obj) {
            return false;
        }

        @Override // cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
        public int hashCode() {
            return 0;
        }
    };

    /* JADX WARN: Invalid debug info offset */
    public BERInputStream(InputStream inputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    private BERConstructedOctetString buildConstructedOctetString() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] readIndefiniteLengthFully() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0099
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    @Override // cn.com.infosec.asn1.DERInputStream
    public cn.com.infosec.asn1.DERObject readObject() {
        /*
            r5 = this;
            r0 = 0
            return r0
        Lc4:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.asn1.BERInputStream.readObject():cn.com.infosec.asn1.DERObject");
    }
}
