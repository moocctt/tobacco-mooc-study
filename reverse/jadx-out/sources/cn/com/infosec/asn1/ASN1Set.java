package cn.com.infosec.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ASN1Set extends ASN1Object {
    protected Vector set = new Vector();

    private byte[] getEncoded(DEREncodable dEREncodable) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new ASN1OutputStream(byteArrayOutputStream).writeObject(dEREncodable);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException unused) {
            throw new IllegalArgumentException("cannot encode object added to SET");
        }
    }

    public static ASN1Set getInstance(Object obj) {
        if (obj == null || (obj instanceof ASN1Set)) {
            return (ASN1Set) obj;
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + obj.getClass().getName());
    }

    private boolean lessThanOrEqual(byte[] bArr, byte[] bArr2) {
        int i;
        int i2;
        if (bArr.length <= bArr2.length) {
            for (int i3 = 0; i3 != bArr.length && (i2 = bArr2[i3] & 255) <= (i = bArr[i3] & 255); i3++) {
                if (i > i2) {
                    return false;
                }
            }
            return true;
        }
        for (int i4 = 0; i4 != bArr2.length; i4++) {
            int i5 = bArr[i4] & 255;
            int i6 = bArr2[i4] & 255;
            if (i6 > i5) {
                return true;
            }
            if (i5 > i6) {
                return false;
            }
        }
        return false;
    }

    protected void addObject(DEREncodable dEREncodable) {
        this.set.addElement(dEREncodable);
    }

    @Override // cn.com.infosec.asn1.ASN1Object
    boolean asn1Equals(DERObject dERObject) {
        if (!(dERObject instanceof ASN1Set)) {
            return false;
        }
        ASN1Set aSN1Set = (ASN1Set) dERObject;
        if (size() != aSN1Set.size()) {
            return false;
        }
        Enumeration objects = getObjects();
        Enumeration objects2 = aSN1Set.getObjects();
        while (objects.hasMoreElements()) {
            DERObject dERObject2 = ((DEREncodable) objects.nextElement()).getDERObject();
            DERObject dERObject3 = ((DEREncodable) objects2.nextElement()).getDERObject();
            if (dERObject2 != dERObject3 && (dERObject2 == null || !dERObject2.equals(dERObject3))) {
                return false;
            }
        }
        return true;
    }

    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject
    abstract void encode(DEROutputStream dEROutputStream);

    public DEREncodable getObjectAt(int i) {
        return (DEREncodable) this.set.elementAt(i);
    }

    public Enumeration getObjects() {
        return this.set.elements();
    }

    @Override // cn.com.infosec.asn1.ASN1Object, cn.com.infosec.asn1.DERObject, cn.com.infosec.asn1.ASN1Encodable
    public int hashCode() {
        Enumeration objects = getObjects();
        int iHashCode = 0;
        while (objects.hasMoreElements()) {
            iHashCode ^= objects.nextElement().hashCode();
        }
        return iHashCode;
    }

    public ASN1SetParser parser() {
        return new ASN1SetParser(this, this) { // from class: cn.com.infosec.asn1.ASN1Set.1
            private int index;
            private final int max;
            final /* synthetic */ ASN1Set this$0;
            private final /* synthetic */ ASN1Set val$outer;

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.asn1.DEREncodable
            public DERObject getDERObject() {
                return null;
            }

            /* JADX WARN: Invalid debug info offset */
            @Override // cn.com.infosec.asn1.ASN1SetParser
            public DEREncodable readObject() {
                return null;
            }
        };
    }

    public int size() {
        return this.set.size();
    }

    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    protected void sort() {
        /*
            r9 = this;
            java.util.Vector r0 = r9.set
            int r0 = r0.size()
            r1 = 1
            if (r0 <= r1) goto L56
            java.util.Vector r0 = r9.set
            int r0 = r0.size()
            int r0 = r0 - r1
            r2 = 1
        L11:
            if (r2 != 0) goto L14
            goto L56
        L14:
            java.util.Vector r2 = r9.set
            r3 = 0
            java.lang.Object r2 = r2.elementAt(r3)
            cn.com.infosec.asn1.DEREncodable r2 = (cn.com.infosec.asn1.DEREncodable) r2
            byte[] r2 = r9.getEncoded(r2)
            r4 = 0
            r5 = 0
        L23:
            if (r5 != r0) goto L28
            r0 = r3
            r2 = r4
            goto L11
        L28:
            java.util.Vector r6 = r9.set
            int r7 = r5 + 1
            java.lang.Object r6 = r6.elementAt(r7)
            cn.com.infosec.asn1.DEREncodable r6 = (cn.com.infosec.asn1.DEREncodable) r6
            byte[] r6 = r9.getEncoded(r6)
            boolean r8 = r9.lessThanOrEqual(r2, r6)
            if (r8 == 0) goto L3e
            r2 = r6
            goto L54
        L3e:
            java.util.Vector r3 = r9.set
            java.lang.Object r3 = r3.elementAt(r5)
            java.util.Vector r4 = r9.set
            java.lang.Object r6 = r4.elementAt(r7)
            r4.setElementAt(r6, r5)
            java.util.Vector r4 = r9.set
            r4.setElementAt(r3, r7)
            r3 = r5
            r4 = 1
        L54:
            r5 = r7
            goto L23
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.asn1.ASN1Set.sort():void");
    }

    public String toString() {
        return this.set.toString();
    }

    public static ASN1Set getInstance(ASN1TaggedObject aSN1TaggedObject, boolean z) {
        if (z) {
            if (aSN1TaggedObject.isExplicit()) {
                return (ASN1Set) aSN1TaggedObject.getObject();
            }
            throw new IllegalArgumentException("object implicit - explicit expected.");
        }
        if (aSN1TaggedObject.isExplicit()) {
            return new DERSet(aSN1TaggedObject.getObject());
        }
        if (aSN1TaggedObject.getObject() instanceof ASN1Set) {
            return (ASN1Set) aSN1TaggedObject.getObject();
        }
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        if (aSN1TaggedObject.getObject() instanceof ASN1Sequence) {
            Enumeration objects = ((ASN1Sequence) aSN1TaggedObject.getObject()).getObjects();
            while (objects.hasMoreElements()) {
                aSN1EncodableVector.add((DEREncodable) objects.nextElement());
            }
            return new DERSet(aSN1EncodableVector, false);
        }
        throw new IllegalArgumentException("unknown object in getInstance: " + aSN1TaggedObject.getClass().getName());
    }
}
