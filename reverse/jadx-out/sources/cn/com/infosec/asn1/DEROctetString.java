package cn.com.infosec.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class DEROctetString extends ASN1OctetString {
    public DEROctetString(byte[] bArr) {
        super(bArr);
    }

    @Override // cn.com.infosec.asn1.ASN1OctetString, cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    void encode(DEROutputStream dEROutputStream) throws IOException {
        dEROutputStream.writeEncoded(4, this.string);
    }

    public DEROctetString(DEREncodable dEREncodable) {
        super(dEREncodable);
    }
}
