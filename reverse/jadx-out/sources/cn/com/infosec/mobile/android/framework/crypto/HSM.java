package cn.com.infosec.mobile.android.framework.crypto;

import cn.com.infosec.mobile.android.framework.crypto.impl.SoftImpl;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class HSM {
    public static final String CUSTOM_HSM = "_custom_hsm_";
    private static IHSM defaultImpl = new SoftImpl();
    private static Map<String, IHSM> hsms = new HashMap();
    private static Properties hsmDescriptor = new Properties();
    private static Map<String, String[]> gmSupportedSymAlg = new HashMap();

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0037
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static cn.com.infosec.mobile.android.framework.crypto.IHSM getInst(java.lang.String r3) {
        /*
            r0 = 0
            return r0
        L52:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.framework.crypto.HSM.getInst(java.lang.String):cn.com.infosec.mobile.android.framework.crypto.IHSM");
    }

    /* JADX WARN: Invalid debug info offset */
    public static String[] getSupportedHSM() {
        return null;
    }
}
