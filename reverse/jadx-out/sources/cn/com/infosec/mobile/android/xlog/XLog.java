package cn.com.infosec.mobile.android.xlog;

import cn.com.infosec.mobile.android.xlog.formatter.border.BorderFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.json.JsonFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.object.ObjectFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.throwable.ThrowableFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.xml.XmlFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.stacktrace.StackTraceFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.thread.ThreadFormatter;
import cn.com.infosec.mobile.android.xlog.interceptor.Interceptor;
import cn.com.infosec.mobile.android.xlog.internal.DefaultsFactory;
import cn.com.infosec.mobile.android.xlog.internal.Platform;
import cn.com.infosec.mobile.android.xlog.printer.Printer;
import cn.com.infosec.mobile.android.xlog.printer.PrinterSet;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class XLog {
    static boolean sIsInitialized;
    static LogConfiguration sLogConfiguration;
    private static Logger sLogger;
    static Printer sPrinter;

    public static class Log {
        /* JADX WARN: Invalid debug info offset */
        public static void d(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void d(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void e(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void e(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static String getStackTraceString(Throwable th) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public static void i(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void i(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static boolean isLoggable(String str, int i) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public static void println(int i, String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void v(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void v(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void w(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void w(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void w(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void wtf(String str, String str2) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void wtf(String str, String str2, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public static void wtf(String str, Throwable th) {
        }
    }

    private XLog() {
    }

    public static Logger.Builder addInterceptor(Interceptor interceptor) {
        return new Logger.Builder().addInterceptor(interceptor);
    }

    public static <T> Logger.Builder addObjectFormatter(Class<T> cls, ObjectFormatter<? super T> objectFormatter) {
        return new Logger.Builder().addObjectFormatter(cls, objectFormatter);
    }

    static void assertInitialization() {
        if (!sIsInitialized) {
            throw new IllegalStateException("Do you forget to initialize XLog?");
        }
    }

    @Deprecated
    public static Logger.Builder b() {
        return enableBorder();
    }

    public static Logger.Builder borderFormatter(BorderFormatter borderFormatter) {
        return new Logger.Builder().borderFormatter(borderFormatter);
    }

    public static void d(Object obj) {
        assertInitialization();
        sLogger.d(obj);
    }

    public static Logger.Builder disableBorder() {
        return new Logger.Builder().disableBorder();
    }

    public static Logger.Builder disableStackTrace() {
        return new Logger.Builder().disableStackTrace();
    }

    public static Logger.Builder disableThreadInfo() {
        return new Logger.Builder().disableThreadInfo();
    }

    public static void e(Object obj) {
        assertInitialization();
        sLogger.e(obj);
    }

    public static Logger.Builder enableBorder() {
        return new Logger.Builder().enableBorder();
    }

    public static Logger.Builder enableStackTrace(int i) {
        return new Logger.Builder().enableStackTrace(i);
    }

    public static Logger.Builder enableThreadInfo() {
        return new Logger.Builder().enableThreadInfo();
    }

    public static void i(Object obj) {
        assertInitialization();
        sLogger.i(obj);
    }

    public static void init() {
        init(new LogConfiguration.Builder().build(), DefaultsFactory.createPrinter());
    }

    public static void json(String str) {
        assertInitialization();
        sLogger.json(str);
    }

    public static Logger.Builder jsonFormatter(JsonFormatter jsonFormatter) {
        return new Logger.Builder().jsonFormatter(jsonFormatter);
    }

    public static void log(int i, Object obj) {
        assertInitialization();
        sLogger.log(i, obj);
    }

    public static Logger.Builder logLevel(int i) {
        return new Logger.Builder().logLevel(i);
    }

    @Deprecated
    public static Logger.Builder nb() {
        return disableBorder();
    }

    @Deprecated
    public static Logger.Builder nst() {
        return disableStackTrace();
    }

    @Deprecated
    public static Logger.Builder nt() {
        return disableThreadInfo();
    }

    public static Logger.Builder printers(Printer... printerArr) {
        return new Logger.Builder().printers(printerArr);
    }

    @Deprecated
    public static Logger.Builder st(int i) {
        return enableStackTrace(i);
    }

    public static Logger.Builder stackTraceFormatter(StackTraceFormatter stackTraceFormatter) {
        return new Logger.Builder().stackTraceFormatter(stackTraceFormatter);
    }

    @Deprecated
    public static Logger.Builder t() {
        return enableThreadInfo();
    }

    public static Logger.Builder tag(String str) {
        return new Logger.Builder().tag(str);
    }

    public static Logger.Builder threadFormatter(ThreadFormatter threadFormatter) {
        return new Logger.Builder().threadFormatter(threadFormatter);
    }

    public static Logger.Builder throwableFormatter(ThrowableFormatter throwableFormatter) {
        return new Logger.Builder().throwableFormatter(throwableFormatter);
    }

    public static void v(Object obj) {
        assertInitialization();
        sLogger.v(obj);
    }

    public static void w(Object obj) {
        assertInitialization();
        sLogger.w(obj);
    }

    public static void xml(String str) {
        assertInitialization();
        sLogger.xml(str);
    }

    public static Logger.Builder xmlFormatter(XmlFormatter xmlFormatter) {
        return new Logger.Builder().xmlFormatter(xmlFormatter);
    }

    public static Logger.Builder enableStackTrace(String str, int i) {
        return new Logger.Builder().enableStackTrace(str, i);
    }

    public static void init(int i) {
        init(new LogConfiguration.Builder().logLevel(i).build(), DefaultsFactory.createPrinter());
    }

    @Deprecated
    public static Logger.Builder st(String str, int i) {
        return enableStackTrace(str, i);
    }

    public static void d(Object[] objArr) {
        assertInitialization();
        sLogger.d(objArr);
    }

    public static void e(Object[] objArr) {
        assertInitialization();
        sLogger.e(objArr);
    }

    public static void i(Object[] objArr) {
        assertInitialization();
        sLogger.i(objArr);
    }

    public static void log(int i, Object[] objArr) {
        assertInitialization();
        sLogger.log(i, objArr);
    }

    public static void v(Object[] objArr) {
        assertInitialization();
        sLogger.v(objArr);
    }

    public static void w(Object[] objArr) {
        assertInitialization();
        sLogger.w(objArr);
    }

    public static void d(String str, Object... objArr) {
        assertInitialization();
        sLogger.d(str, objArr);
    }

    public static void e(String str, Object... objArr) {
        assertInitialization();
        sLogger.e(str, objArr);
    }

    public static void i(String str, Object... objArr) {
        assertInitialization();
        sLogger.i(str, objArr);
    }

    @Deprecated
    public static void init(int i, LogConfiguration logConfiguration) {
        init(new LogConfiguration.Builder(logConfiguration).logLevel(i).build());
    }

    public static void log(int i, String str, Object... objArr) {
        assertInitialization();
        sLogger.log(i, str, objArr);
    }

    public static void v(String str, Object... objArr) {
        assertInitialization();
        sLogger.v(str, objArr);
    }

    public static void w(String str, Object... objArr) {
        assertInitialization();
        sLogger.w(str, objArr);
    }

    public static void init(LogConfiguration logConfiguration) {
        init(logConfiguration, DefaultsFactory.createPrinter());
    }

    public static void d(String str) {
        assertInitialization();
        sLogger.d(str);
    }

    public static void e(String str) {
        assertInitialization();
        sLogger.e(str);
    }

    public static void i(String str) {
        assertInitialization();
        sLogger.i(str);
    }

    public static void init(Printer... printerArr) {
        init(new LogConfiguration.Builder().build(), printerArr);
    }

    public static void log(int i, String str) {
        assertInitialization();
        sLogger.log(i, str);
    }

    public static void v(String str) {
        assertInitialization();
        sLogger.v(str);
    }

    public static void w(String str) {
        assertInitialization();
        sLogger.w(str);
    }

    public static void init(int i, Printer... printerArr) {
        init(new LogConfiguration.Builder().logLevel(i).build(), printerArr);
    }

    public static void d(String str, Throwable th) {
        assertInitialization();
        sLogger.d(str, th);
    }

    public static void e(String str, Throwable th) {
        assertInitialization();
        sLogger.e(str, th);
    }

    public static void i(String str, Throwable th) {
        assertInitialization();
        sLogger.i(str, th);
    }

    @Deprecated
    public static void init(int i, LogConfiguration logConfiguration, Printer... printerArr) {
        init(new LogConfiguration.Builder(logConfiguration).logLevel(i).build(), printerArr);
    }

    public static void log(int i, String str, Throwable th) {
        assertInitialization();
        sLogger.log(i, str, th);
    }

    public static void v(String str, Throwable th) {
        assertInitialization();
        sLogger.v(str, th);
    }

    public static void w(String str, Throwable th) {
        assertInitialization();
        sLogger.w(str, th);
    }

    public static void init(LogConfiguration logConfiguration, Printer... printerArr) {
        if (sIsInitialized) {
            Platform.get().warn("XLog is already initialized, do not initialize again");
        }
        sIsInitialized = true;
        if (logConfiguration != null) {
            sLogConfiguration = logConfiguration;
            PrinterSet printerSet = new PrinterSet(printerArr);
            sPrinter = printerSet;
            sLogger = new Logger(sLogConfiguration, printerSet);
            return;
        }
        throw new IllegalArgumentException("Please specify a LogConfiguration");
    }
}
