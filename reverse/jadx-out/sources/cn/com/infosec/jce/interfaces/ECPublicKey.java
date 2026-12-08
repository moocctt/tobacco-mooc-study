package cn.com.infosec.jce.interfaces;

import cn.com.infosec.math.ec.ECPoint;
import java.security.PublicKey;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public interface ECPublicKey extends ECKey, PublicKey {
    ECPoint getQ();
}
