package cn.com.infosec.mobile.android.framework.crypto.impl.gm;

import cn.com.infosec.asn1.x9.X9IntegerConverter;
import cn.com.infosec.math.ec.ECCurve;
import cn.com.infosec.math.ec.ECFieldElement;
import cn.com.infosec.math.ec.ECPoint;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public abstract class JPECPoint {
    private static X9IntegerConverter converter = new X9IntegerConverter();
    ECCurve curve;
    protected JPECPoint infinity;
    protected JPECMultiplier multiplier;
    protected JPPreCompInfo preCompInfo;
    protected boolean withCompression;
    ECFieldElement x;
    ECFieldElement y;
    ECFieldElement z;

    public static class Fp extends JPECPoint {
        /* JADX WARN: Invalid debug info offset */
        public Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Fp(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3, boolean z) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Fp(ECPoint eCPoint) {
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        public JPECPoint add(JPECPoint jPECPoint) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
            jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
            	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
            	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
            */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        synchronized void assertECMultiplier() {
            /*
                r1 = this;
                return
            Le:
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint.Fp.assertECMultiplier():void");
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        public byte[] getEncoded() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        public JPECPoint negate() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        public JPECPoint subtract(JPECPoint jPECPoint) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Override // cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint
        public JPECPoint twice() {
            return null;
        }
    }

    /* JADX WARN: Invalid debug info offset */
    protected JPECPoint(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
    }

    /* JADX WARN: Invalid debug info offset */
    public JPECPoint(ECPoint eCPoint) {
    }

    /* JADX WARN: Invalid debug info offset */
    static /* synthetic */ X9IntegerConverter access$000() {
        return null;
    }

    public abstract JPECPoint add(JPECPoint jPECPoint);

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0001
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    synchronized void assertECMultiplier() {
        /*
            r1 = this;
            return
        Le:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.impl.gm.JPECPoint.assertECMultiplier():void");
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean equals(Object obj) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public ECCurve getCurve() {
        return null;
    }

    public abstract byte[] getEncoded();

    /* JADX WARN: Invalid debug info offset */
    public JPECPoint getInfinity() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ECFieldElement getX() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ECFieldElement getY() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public ECFieldElement getZ() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public int hashCode() {
        return 0;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isCompressed() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isInfinity() {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public JPECPoint multiply(BigInteger bigInteger) {
        return null;
    }

    public abstract JPECPoint negate();

    /* JADX WARN: Invalid debug info offset */
    void setPreCompInfo(JPPreCompInfo jPPreCompInfo) {
    }

    public abstract JPECPoint subtract(JPECPoint jPECPoint);

    /* JADX WARN: Invalid debug info offset */
    ECPoint toECPoint() {
        return null;
    }

    public abstract JPECPoint twice();
}
