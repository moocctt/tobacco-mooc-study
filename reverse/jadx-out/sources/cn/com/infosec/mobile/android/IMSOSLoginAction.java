package cn.com.infosec.mobile.android;

import android.content.Context;
import cn.com.infosec.mobile.android.result.Result;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSOSLoginAction extends IMSAction {
    /* JADX WARN: Invalid debug info offset */
    public IMSOSLoginAction(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> bindBegin(String str, String str2, String str3, String str4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Result bindFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String deriveComplexPasswd(String str, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> deviceRegisteBegin(String str, String str2, String str3, String str4) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result deviceRegisteFinal(java.lang.String r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L8c:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSOSLoginAction.deviceRegisteFinal(java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getLoginLogBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result getLoginLogFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getPCListBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result getPCListFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getPasswdBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:7:0x0072
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    public cn.com.infosec.mobile.android.result.Result getPasswdFinal(org.json.JSONObject r7) {
        /*
            r6 = this;
            r0 = 0
            return r0
        L70:
        L72:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSOSLoginAction.getPasswdFinal(org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> getPushIDBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result getPushIDFinal(JSONObject jSONObject) {
        return null;
    }
}
