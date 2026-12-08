package cn.com.infosec.math.ec;

import cn.com.infosec.asn1.x9.X9IntegerConverter;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ECPoint {
    private static X9IntegerConverter converter = new X9IntegerConverter();
    ECCurve curve;
    protected ECMultiplier multiplier = null;
    protected PreCompInfo preCompInfo = null;
    protected boolean withCompression;
    ECFieldElement x;
    ECFieldElement y;

    public static class F2m extends ECPoint {
        /* JADX WARN: Invalid debug info offset */
        public F2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        }

        /* JADX WARN: Invalid debug info offset */
        private static void checkPoints(ECPoint eCPoint, ECPoint eCPoint2) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint add(ECPoint eCPoint) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m addSimple(F2m f2m) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.math.ec.ECPoint
        synchronized void assertECMultiplier() {
            /*
                r1 = this;
                return
            L20:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.math.ec.ECPoint.F2m.assertECMultiplier():void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECPoint
        public byte[] getEncoded() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint negate() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint subtract(ECPoint eCPoint) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m subtractSimple(F2m f2m) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint twice() {
            return null;
        }
    }

    public static class Fp extends ECPoint {
        public Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            this(eCCurve, eCFieldElement, eCFieldElement2, false);
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint add(ECPoint eCPoint) {
            if (isInfinity()) {
                return eCPoint;
            }
            if (eCPoint.isInfinity()) {
                return this;
            }
            if (this.x.equals(eCPoint.x)) {
                return this.y.equals(eCPoint.y) ? twice() : this.curve.getInfinity();
            }
            ECFieldElement eCFieldElementDivide = eCPoint.y.subtract(this.y).divide(eCPoint.x.subtract(this.x));
            ECFieldElement eCFieldElementSubtract = eCFieldElementDivide.square().subtract(this.x).subtract(eCPoint.x);
            return new Fp(this.curve, eCFieldElementSubtract, eCFieldElementDivide.multiply(this.x.subtract(eCFieldElementSubtract)).subtract(this.y));
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        synchronized void assertECMultiplier() {
            if (this.multiplier == null) {
                this.multiplier = new WNafMultiplier();
            }
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        public byte[] getEncoded() {
            if (isInfinity()) {
                return new byte[1];
            }
            int byteLength = ECPoint.converter.getByteLength(this.x);
            if (this.withCompression) {
                byte b = getY().toBigInteger().testBit(0) ? (byte) 3 : (byte) 2;
                byte[] bArrIntegerToBytes = ECPoint.converter.integerToBytes(getX().toBigInteger(), byteLength);
                byte[] bArr = new byte[bArrIntegerToBytes.length + 1];
                bArr[0] = b;
                System.arraycopy(bArrIntegerToBytes, 0, bArr, 1, bArrIntegerToBytes.length);
                return bArr;
            }
            byte[] bArrIntegerToBytes2 = ECPoint.converter.integerToBytes(getX().toBigInteger(), byteLength);
            byte[] bArrIntegerToBytes3 = ECPoint.converter.integerToBytes(getY().toBigInteger(), byteLength);
            byte[] bArr2 = new byte[bArrIntegerToBytes2.length + bArrIntegerToBytes3.length + 1];
            bArr2[0] = 4;
            System.arraycopy(bArrIntegerToBytes2, 0, bArr2, 1, bArrIntegerToBytes2.length);
            System.arraycopy(bArrIntegerToBytes3, 0, bArr2, bArrIntegerToBytes2.length + 1, bArrIntegerToBytes3.length);
            return bArr2;
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint negate() {
            return new Fp(this.curve, this.x, this.y.negate(), this.withCompression);
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint subtract(ECPoint eCPoint) {
            return eCPoint.isInfinity() ? this : add(eCPoint.negate());
        }

        @Override // cn.com.infosec.math.ec.ECPoint
        public ECPoint twice() {
            if (isInfinity()) {
                return this;
            }
            if (this.y.toBigInteger().signum() == 0) {
                return this.curve.getInfinity();
            }
            ECFieldElement eCFieldElementFromBigInteger = this.curve.fromBigInteger(BigInteger.valueOf(2L));
            ECFieldElement eCFieldElementDivide = this.x.square().multiply(this.curve.fromBigInteger(BigInteger.valueOf(3L))).add(this.curve.a).divide(this.y.multiply(eCFieldElementFromBigInteger));
            ECFieldElement eCFieldElementSubtract = eCFieldElementDivide.square().subtract(this.x.multiply(eCFieldElementFromBigInteger));
            return new Fp(this.curve, eCFieldElementSubtract, eCFieldElementDivide.multiply(this.x.subtract(eCFieldElementSubtract)).subtract(this.y), this.withCompression);
        }

        public Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
            super(eCCurve, eCFieldElement, eCFieldElement2);
            if ((eCFieldElement != null && eCFieldElement2 == null) || (eCFieldElement == null && eCFieldElement2 != null)) {
                throw new IllegalArgumentException("Exactly one of the field elements is null");
            }
            this.withCompression = z;
        }
    }

    protected ECPoint(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        this.curve = eCCurve;
        this.x = eCFieldElement;
        this.y = eCFieldElement2;
    }

    public abstract ECPoint add(ECPoint eCPoint);

    synchronized void assertECMultiplier() {
        if (this.multiplier == null) {
            this.multiplier = new FpNafMultiplier();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ECPoint)) {
            return false;
        }
        ECPoint eCPoint = (ECPoint) obj;
        if (isInfinity()) {
            return eCPoint.isInfinity();
        }
        return this.x.equals(eCPoint.x) && this.y.equals(eCPoint.y);
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public abstract byte[] getEncoded();

    public ECFieldElement getX() {
        return this.x;
    }

    public ECFieldElement getY() {
        return this.y;
    }

    public int hashCode() {
        if (isInfinity()) {
            return 0;
        }
        return this.x.hashCode() ^ this.y.hashCode();
    }

    public boolean isCompressed() {
        return this.withCompression;
    }

    public boolean isInfinity() {
        return this.x == null && this.y == null;
    }

    public ECPoint multiply(BigInteger bigInteger) {
        if (bigInteger.signum() < 0) {
            throw new IllegalArgumentException("The multiplicator cannot be negative");
        }
        if (isInfinity()) {
            return this;
        }
        if (bigInteger.signum() == 0) {
            return this.curve.getInfinity();
        }
        assertECMultiplier();
        return this.multiplier.multiply(this, bigInteger, this.preCompInfo);
    }

    public abstract ECPoint negate();

    void setPreCompInfo(PreCompInfo preCompInfo) {
        this.preCompInfo = preCompInfo;
    }

    public abstract ECPoint subtract(ECPoint eCPoint);

    public abstract ECPoint twice();
}
