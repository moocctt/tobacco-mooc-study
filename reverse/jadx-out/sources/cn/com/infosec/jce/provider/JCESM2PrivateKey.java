package cn.com.infosec.jce.provider;

import cn.com.infosec.asn1.DEREncodable;
import cn.com.infosec.asn1.DERObjectIdentifier;
import cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier;
import com.facebook.stetho.dumpapp.Framer;
import java.security.PrivateKey;
import java.util.Enumeration;
import org.eclipse.jetty.http.HttpTokens;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class JCESM2PrivateKey implements PrivateKey, PKCS12BagAttributeCarrier {
    private static final byte[] HEADER = {48, 65, 2, 1, 0, 48, 19, 6, 7, 42, -122, 72, -50, 61, 2, 1, 6, 8, 42, -127, 28, -49, 85, 1, -126, Framer.STDIN_FRAME_PREFIX, 4, 39, 48, 37, 2, 1, 1, 4, HttpTokens.SPACE};
    private static final long serialVersionUID = 9223372036731319018L;
    private byte[] D;
    private PKCS12BagAttributeCarrierImpl attrCarrier;
    private int bits;

    /* JADX WARN: Invalid debug info offset */
    public JCESM2PrivateKey() {
    }

    /* JADX WARN: Invalid debug info offset */
    public JCESM2PrivateKey(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    private byte[] parseKey(byte[] bArr) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public String getAlgorithm() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public DEREncodable getBagAttribute(DERObjectIdentifier dERObjectIdentifier) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public Enumeration getBagAttributeKeys() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int getBits() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public byte[] getD() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public byte[] getEncoded() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // java.security.Key
    public String getFormat() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    @Override // cn.com.infosec.jce.interfaces.PKCS12BagAttributeCarrier
    public void setBagAttribute(DERObjectIdentifier dERObjectIdentifier, DEREncodable dEREncodable) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setBits(int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public void setD(byte[] bArr) {
    }
}
