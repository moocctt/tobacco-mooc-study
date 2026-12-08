package cn.com.infosec.mobile.android.framework.crypto.impl.gm;

import cn.com.infosec.math.ec.ECConstants;
import cn.com.infosec.math.ec.ECFieldElement;
import java.math.BigInteger;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface SM2Constants {
    public static final ECFieldElement A;
    public static final ECFieldElement EIGHT;
    public static final ECFieldElement FOUR;
    public static final ECFieldElement ONE;
    public static final ECFieldElement THREE;
    public static final ECFieldElement TWO;
    public static final JPECPoint jg;

    static {
        BigInteger bigInteger = SM2GMParameter.gmp;
        ONE = new ECFieldElement.Fp(bigInteger, ECConstants.ONE);
        TWO = new ECFieldElement.Fp(bigInteger, ECConstants.TWO);
        FOUR = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(4L));
        THREE = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(3L));
        EIGHT = new ECFieldElement.Fp(bigInteger, BigInteger.valueOf(8L));
        A = new ECFieldElement.Fp(bigInteger, SM2GMParameter.gma);
        jg = new JPECPoint.Fp(SM2GMParameter.gmg);
    }
}
