package cn.com.infosec.mobile.android;

import android.content.Context;
import cn.com.infosec.mobile.android.result.Result;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class IMSUserAction extends IMSAction {
    /* JADX WARN: Invalid debug info offset */
    public IMSUserAction(Context context) {
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean deleteUser(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getEmail(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getMobileNo(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getRealName(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getSignCode(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public List<String> getSignedUsers() {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public String getUID(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isCertUser(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isLocked(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public boolean isTokenUser(String str) {
        return false;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> lockBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result lockFinal(String str, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> newUserBegin(String str, String str2, String str3, String str4, int i, int i2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result newUserFinal(java.lang.String r5, org.json.JSONObject r6) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L51:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.newUserFinal(java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> queryCertBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result queryCertFinal(java.lang.String r9, org.json.JSONObject r10) {
        /*
            r8 = this;
            r0 = 0
            return r0
        L8f:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.queryCertFinal(java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> signCodeBegin(String str, String str2, int i) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result signCodeFinal(JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> signupBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0008
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result signupFinal(org.json.JSONObject r9) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.signupFinal(org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> statusOnLineBegin(String str) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result statusOnLineFinal(org.json.JSONObject r5) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L44:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.statusOnLineFinal(org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> unLockBegin(String str, String str2) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Result unLockFinal(String str, JSONObject jSONObject) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> updateEmailBegin(String str, String str2, String str3) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0004
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result updateEmailFinal(java.lang.String r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            r0 = 0
            return r0
        L5a:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.updateEmailFinal(java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }

    /* JADX WARN: Invalid debug info offset */
    public Map<String, String> updateUserForAllBegin(String str, String str2, String str3, String str4, String str5) {
        return null;
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:4:0x0002
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public cn.com.infosec.mobile.android.result.Result updateUserForAllFinal(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, org.json.JSONObject r9) {
        /*
            r4 = this;
            r0 = 0
            return r0
        L5e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.mobile.android.IMSUserAction.updateUserForAllFinal(java.lang.String, java.lang.String, java.lang.String, java.lang.String, org.json.JSONObject):cn.com.infosec.mobile.android.result.Result");
    }
}
