package cn.com.infosec.jce.logger;

import com.vhall.business.data.WebinarInfoRemote;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class ConsoleLogger {
    public static boolean isDebug = false;
    public static boolean isPrintST = true;
    public static boolean isSave = false;
    private static int projectID = 0;
    private static final String title = "ISFJ";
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
    private static void printHead() {
    }

    /* JADX WARN: Invalid debug info offset */
    private static void printTail() {
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void saveBinary(java.lang.String r3, byte[] r4) {
        /*
            return
        L2a:
        L2d:
        L30:
        L32:
        L3b:
        L44:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.logger.ConsoleLogger.saveBinary(java.lang.String, byte[]):void");
    }

    /* JADX WARN: Invalid debug info offset */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockSplitter
        jadx.core.utils.exceptions.JadxRuntimeException: Unexpected missing predecessor for block: B:3:0x001b
        	at jadx.core.dex.visitors.blocks.BlockSplitter.addTempConnectionsForExcHandlers(BlockSplitter.java:280)
        	at jadx.core.dex.visitors.blocks.BlockSplitter.visit(BlockSplitter.java:79)
        */
    public static void saveReaded(java.lang.String r3, byte[] r4, byte[] r5, byte r6) {
        /*
            return
        L39:
        L3c:
        L3f:
        L41:
        L4a:
        L53:
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.infosec.jce.logger.ConsoleLogger.saveReaded(java.lang.String, byte[], byte[], byte):void");
    }
}
