package cn.com.infosec.math.ec;

import java.math.BigInteger;
import java.util.Random;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class ECFieldElement implements ECConstants {

    public static class F2m extends ECFieldElement {
        public static final int GNB = 1;
        public static final int PPB = 3;
        public static final int TPB = 2;
        private int k1;
        private int k2;
        private int k3;
        private int m;
        private int representation;
        private int t;
        private IntArray x;

        /* JADX WARN: Invalid debug info offset */
        private F2m(int i, int i2, int i3, int i4, IntArray intArray) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger) {
        }

        /* JADX WARN: Invalid debug info offset */
        public F2m(int i, int i2, BigInteger bigInteger) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void checkFieldElements(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public boolean equals(Object obj) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public String getFieldName() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public int getFieldSize() {
            return 0;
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
        public int getRepresentation() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        public int hashCode() {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement invert() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return null;
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement negate() {
            return this;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement sqrt() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement square() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.math.ec.ECFieldElement
        public BigInteger toBigInteger() {
            return null;
        }
    }

    public static class Fp extends ECFieldElement {
        BigInteger q;
        BigInteger x;

        public Fp(BigInteger bigInteger, BigInteger bigInteger2) {
            this.x = bigInteger2;
            if (bigInteger2.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value too large in field element");
            }
            this.q = bigInteger;
        }

        private static BigInteger[] lucasSequence(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4) {
            int iBitLength = bigInteger4.bitLength();
            int lowestSetBit = bigInteger4.getLowestSetBit();
            BigInteger bigIntegerMod = ECConstants.ONE;
            BigInteger bigIntegerMod2 = bigInteger2;
            BigInteger bigIntegerMod3 = bigIntegerMod;
            BigInteger bigIntegerMod4 = ECConstants.TWO;
            BigInteger bigIntegerMod5 = bigIntegerMod3;
            for (int i = iBitLength - 1; i >= lowestSetBit + 1; i--) {
                bigIntegerMod = bigIntegerMod.multiply(bigIntegerMod5).mod(bigInteger);
                if (bigInteger4.testBit(i)) {
                    bigIntegerMod5 = bigIntegerMod.multiply(bigInteger3).mod(bigInteger);
                    bigIntegerMod3 = bigIntegerMod3.multiply(bigIntegerMod2).mod(bigInteger);
                    bigIntegerMod4 = bigIntegerMod2.multiply(bigIntegerMod4).subtract(bigInteger2.multiply(bigIntegerMod)).mod(bigInteger);
                    bigIntegerMod2 = bigIntegerMod2.multiply(bigIntegerMod2).subtract(bigIntegerMod5.shiftLeft(1)).mod(bigInteger);
                } else {
                    BigInteger bigIntegerMod6 = bigIntegerMod3.multiply(bigIntegerMod4).subtract(bigIntegerMod).mod(bigInteger);
                    BigInteger bigIntegerMod7 = bigIntegerMod2.multiply(bigIntegerMod4).subtract(bigInteger2.multiply(bigIntegerMod)).mod(bigInteger);
                    bigIntegerMod4 = bigIntegerMod4.multiply(bigIntegerMod4).subtract(bigIntegerMod.shiftLeft(1)).mod(bigInteger);
                    bigIntegerMod2 = bigIntegerMod7;
                    bigIntegerMod3 = bigIntegerMod6;
                    bigIntegerMod5 = bigIntegerMod;
                }
            }
            BigInteger bigIntegerMod8 = bigIntegerMod.multiply(bigIntegerMod5).mod(bigInteger);
            BigInteger bigIntegerMod9 = bigIntegerMod8.multiply(bigInteger3).mod(bigInteger);
            BigInteger bigIntegerMod10 = bigIntegerMod3.multiply(bigIntegerMod4).subtract(bigIntegerMod8).mod(bigInteger);
            BigInteger bigIntegerMod11 = bigIntegerMod2.multiply(bigIntegerMod4).subtract(bigInteger2.multiply(bigIntegerMod8)).mod(bigInteger);
            BigInteger bigIntegerMod12 = bigIntegerMod8.multiply(bigIntegerMod9).mod(bigInteger);
            for (int i2 = 1; i2 <= lowestSetBit; i2++) {
                bigIntegerMod10 = bigIntegerMod10.multiply(bigIntegerMod11).mod(bigInteger);
                bigIntegerMod11 = bigIntegerMod11.multiply(bigIntegerMod11).subtract(bigIntegerMod12.shiftLeft(1)).mod(bigInteger);
                bigIntegerMod12 = bigIntegerMod12.multiply(bigIntegerMod12).mod(bigInteger);
            }
            return new BigInteger[]{bigIntegerMod10, bigIntegerMod11};
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.x.add(eCFieldElement.toBigInteger()).mod(this.q));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.x.multiply(eCFieldElement.toBigInteger().modInverse(this.q)).mod(this.q));
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Fp)) {
                return false;
            }
            Fp fp = (Fp) obj;
            return this.q.equals(fp.q) && this.x.equals(fp.x);
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public String getFieldName() {
            return "Fp";
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public int getFieldSize() {
            return this.q.bitLength();
        }

        public BigInteger getQ() {
            return this.q;
        }

        public int hashCode() {
            return this.q.hashCode() ^ this.x.hashCode();
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement invert() {
            BigInteger bigInteger = this.q;
            return new Fp(bigInteger, this.x.modInverse(bigInteger));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.x.multiply(eCFieldElement.toBigInteger()).mod(this.q));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement negate() {
            return new Fp(this.q, this.x.negate().mod(this.q));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement sqrt() {
            if (!this.q.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.q.testBit(1)) {
                BigInteger bigInteger = this.q;
                Fp fp = new Fp(bigInteger, this.x.modPow(bigInteger.shiftRight(2).add(ECConstants.ONE), this.q));
                if (fp.square().equals(this)) {
                    return fp;
                }
                return null;
            }
            BigInteger bigInteger2 = this.q;
            BigInteger bigInteger3 = ECConstants.ONE;
            BigInteger bigIntegerSubtract = bigInteger2.subtract(bigInteger3);
            BigInteger bigIntegerShiftRight = bigIntegerSubtract.shiftRight(1);
            if (!this.x.modPow(bigIntegerShiftRight, this.q).equals(bigInteger3)) {
                return null;
            }
            BigInteger bigIntegerAdd = bigIntegerSubtract.shiftRight(2).shiftLeft(1).add(bigInteger3);
            BigInteger bigInteger4 = this.x;
            BigInteger bigIntegerMod = bigInteger4.shiftLeft(2).mod(this.q);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger5 = new BigInteger(this.q.bitLength(), random);
                if (bigInteger5.compareTo(this.q) < 0 && bigInteger5.multiply(bigInteger5).subtract(bigIntegerMod).modPow(bigIntegerShiftRight, this.q).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrLucasSequence = lucasSequence(this.q, bigInteger5, bigInteger4, bigIntegerAdd);
                    BigInteger bigInteger6 = bigIntegerArrLucasSequence[0];
                    BigInteger bigIntegerAdd2 = bigIntegerArrLucasSequence[1];
                    if (bigIntegerAdd2.multiply(bigIntegerAdd2).mod(this.q).equals(bigIntegerMod)) {
                        if (bigIntegerAdd2.testBit(0)) {
                            bigIntegerAdd2 = bigIntegerAdd2.add(this.q);
                        }
                        return new Fp(this.q, bigIntegerAdd2.shiftRight(1));
                    }
                    if (!bigInteger6.equals(ECConstants.ONE) && !bigInteger6.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement square() {
            BigInteger bigInteger = this.q;
            BigInteger bigInteger2 = this.x;
            return new Fp(bigInteger, bigInteger2.multiply(bigInteger2).mod(this.q));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return new Fp(this.q, this.x.subtract(eCFieldElement.toBigInteger()).mod(this.q));
        }

        @Override // cn.com.infosec.math.ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.x;
        }
    }

    public abstract ECFieldElement add(ECFieldElement eCFieldElement);

    public abstract ECFieldElement divide(ECFieldElement eCFieldElement);

    public abstract String getFieldName();

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public abstract ECFieldElement multiply(ECFieldElement eCFieldElement);

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public abstract ECFieldElement subtract(ECFieldElement eCFieldElement);

    public abstract BigInteger toBigInteger();

    public String toString() {
        return toBigInteger().toString(2);
    }
}
