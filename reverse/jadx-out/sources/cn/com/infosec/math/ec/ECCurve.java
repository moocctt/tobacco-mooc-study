package cn.com.infosec.math.ec;

import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ECCurve {
    ECFieldElement a;
    ECFieldElement b;

    public static class F2m extends ECCurve {
        private BigInteger h;
        private ECPoint.F2m infinity;
        private int k1;
        private int k2;
        private int k3;
        private int m;
        private byte mu;
        private BigInteger n;
        private BigInteger[] si;

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
        }

        /* JADX WARN: Invalid debug info offset */
        private ECPoint decompressPoint(byte[] bArr, int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        private ECFieldElement solveQuadradicEquation(ECFieldElement eCFieldElement) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint createPoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint decodePoint(byte[] bArr) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean equals(Object obj) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECCurve
        public ECFieldElement fromBigInteger(BigInteger bigInteger) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECCurve
        public int getFieldSize() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public BigInteger getH() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint getInfinity() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getK1() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getK2() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getK3() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int getM() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        synchronized byte getMu() {
            return (byte) 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public BigInteger getN() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        synchronized BigInteger[] getSi() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public int hashCode() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean isKoblitz() {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean isTrinomial() {
            return false;
        }
    }

    public static class Fp extends ECCurve {
        ECPoint.Fp infinity;
        BigInteger q;

        public Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            this.q = bigInteger;
            this.a = fromBigInteger(bigInteger2);
            this.b = fromBigInteger(bigInteger3);
            this.infinity = new ECPoint.Fp(this, null, null);
        }

        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint createPoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z) {
            return new ECPoint.Fp(this, fromBigInteger(bigInteger), fromBigInteger(bigInteger2), z);
        }

        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint decodePoint(byte[] bArr) {
            ECPoint.Fp fp;
            byte b = bArr[0];
            if (b == 0) {
                if (bArr.length <= 1) {
                    return getInfinity();
                }
                throw new RuntimeException("Invalid point encoding");
            }
            if (b == 2 || b == 3) {
                int i = bArr[0] & 1;
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                System.arraycopy(bArr, 1, bArr2, 0, length);
                ECFieldElement.Fp fp2 = new ECFieldElement.Fp(this.q, new BigInteger(1, bArr2));
                ECFieldElement eCFieldElementSqrt = fp2.multiply(fp2.square().add(this.a)).add(this.b).sqrt();
                if (eCFieldElementSqrt == null) {
                    throw new RuntimeException("Invalid point compression");
                }
                if (eCFieldElementSqrt.toBigInteger().testBit(0) == i) {
                    fp = new ECPoint.Fp(this, fp2, eCFieldElementSqrt, true);
                } else {
                    BigInteger bigInteger = this.q;
                    fp = new ECPoint.Fp(this, fp2, new ECFieldElement.Fp(bigInteger, bigInteger.subtract(eCFieldElementSqrt.toBigInteger())), true);
                }
                return fp;
            }
            if (b != 4 && b != 6 && b != 7) {
                StringBuffer stringBuffer = new StringBuffer("Invalid point encoding 0x");
                stringBuffer.append(Integer.toString(bArr[0], 16));
                throw new RuntimeException(stringBuffer.toString());
            }
            int length2 = (bArr.length - 1) / 2;
            byte[] bArr3 = new byte[length2];
            int length3 = (bArr.length - 1) / 2;
            byte[] bArr4 = new byte[length3];
            System.arraycopy(bArr, 1, bArr3, 0, length2);
            System.arraycopy(bArr, length2 + 1, bArr4, 0, length3);
            return new ECPoint.Fp(this, new ECFieldElement.Fp(this.q, new BigInteger(1, bArr3)), new ECFieldElement.Fp(this.q, new BigInteger(1, bArr4)));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Fp)) {
                return false;
            }
            Fp fp = (Fp) obj;
            return this.q.equals(fp.q) && this.a.equals(fp.a) && this.b.equals(fp.b);
        }

        @Override // cn.com.infosec.math.ec.ECCurve
        public ECFieldElement fromBigInteger(BigInteger bigInteger) {
            return new ECFieldElement.Fp(this.q, bigInteger);
        }

        @Override // cn.com.infosec.math.ec.ECCurve
        public int getFieldSize() {
            return this.q.bitLength();
        }

        @Override // cn.com.infosec.math.ec.ECCurve
        public ECPoint getInfinity() {
            return this.infinity;
        }

        public BigInteger getQ() {
            return this.q;
        }

        public int hashCode() {
            return (this.a.hashCode() ^ this.b.hashCode()) ^ this.q.hashCode();
        }
    }

    public abstract ECPoint createPoint(BigInteger bigInteger, BigInteger bigInteger2, boolean z);

    public abstract ECPoint decodePoint(byte[] bArr);

    public abstract ECFieldElement fromBigInteger(BigInteger bigInteger);

    public ECFieldElement getA() {
        return this.a;
    }

    public ECFieldElement getB() {
        return this.b;
    }

    public abstract int getFieldSize();

    public abstract ECPoint getInfinity();
}
