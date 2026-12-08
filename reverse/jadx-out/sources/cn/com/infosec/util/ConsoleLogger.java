package cn.com.infosec.util;

import com.vhall.business.data.WebinarInfoRemote;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ConsoleLogger {
    public static boolean isDebug = true;
    public static boolean isPrintST = true;
    public static boolean isSave = true;
    private static int projectID;
    private static Date now = new Date();
    private static SimpleDateFormat format = new SimpleDateFormat(WebinarInfoRemote.TIME_PATTERN3);

    /* JADX WARN: Invalid debug info offset */
    public static void logArray(Object[] objArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logBinary(String str, byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logException(Throwable th) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logException(Throwable th, String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logMap(Map map) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logString(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logString(String str, int i) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logString(byte[] bArr) {
    }

    /* JADX WARN: Invalid debug info offset */
    public static void logStringForce(String str) {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0041
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void saveBinary(java.lang.String r4, byte[] r5) {
        /*
            return
        L50:
        L53:
        L56:
        L58:
        L61:
        L6e:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.util.ConsoleLogger.saveBinary(java.lang.String, byte[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x0041
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void saveReaded(java.lang.String r4, byte[] r5, byte[] r6, byte r7) {
        /*
            return
        L5f:
        L62:
        L65:
        L67:
        L70:
        L7d:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.util.ConsoleLogger.saveReaded(java.lang.String, byte[], byte[], byte):void");
    }
}
