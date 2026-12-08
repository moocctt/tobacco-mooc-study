package cn.com.infosec.asn1;

import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class BERConstructedOctetString extends DEROctetString {
    private static final int MAX_LENGTH = 1000;
    private Vector octs;

    /* JADX WARN: Invalid debug info offset */
    public BERConstructedOctetString(DEREncodable dEREncodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BERConstructedOctetString(DERObject dERObject) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BERConstructedOctetString(Vector vector) {
    }

    /* JADX WARN: Invalid debug info offset */
    public BERConstructedOctetString(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private Vector generateOcts() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0011
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    private static byte[] toBytes(java.util.Vector r3) {
        /*
            r0 = 0
            return r0
        L21:
        L3a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.asn1.BERConstructedOctetString.toBytes(java.util.Vector):byte[]");
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.DEROctetString, cn.com.infosec.asn1.ASN1OctetString, cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    public void encode(DEROutputStream dEROutputStream) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Enumeration getObjects() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.asn1.ASN1OctetString
    public byte[] getOctets() {
        return null;
    }
}
