package cn.com.infosec.asn1;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface ASN1TaggedObjectParser extends DEREncodable {
    DEREncodable getObjectParser(int i, boolean z);

    int getTagNo();
}
