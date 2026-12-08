package cn.com.infosec.mobile.android.xlog;

import cn.com.infosec.mobile.android.xlog.formatter.border.BorderFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.json.JsonFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.object.ObjectFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.throwable.ThrowableFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.xml.XmlFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.stacktrace.StackTraceFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.thread.ThreadFormatter;
import cn.com.infosec.mobile.android.xlog.interceptor.Interceptor;
import cn.com.infosec.mobile.android.xlog.internal.Platform;
import cn.com.infosec.mobile.android.xlog.internal.SystemCompat;
import cn.com.infosec.mobile.android.xlog.internal.util.StackTraceUtil;
import cn.com.infosec.mobile.android.xlog.printer.Printer;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Logger {
    private LogConfiguration logConfiguration;
    private Printer printer;

    public static class Builder {
        private BorderFormatter borderFormatter;
        private boolean borderSet;
        private List<Interceptor> interceptors;
        private JsonFormatter jsonFormatter;
        private int logLevel;
        private Map<Class<?>, ObjectFormatter<?>> objectFormatters;
        private Printer printer;
        private int stackTraceDepth;
        private StackTraceFormatter stackTraceFormatter;
        private String stackTraceOrigin;
        private boolean stackTraceSet;
        private String tag;
        private ThreadFormatter threadFormatter;
        private boolean threadSet;
        private ThrowableFormatter throwableFormatter;
        private boolean withBorder;
        private boolean withStackTrace;
        private boolean withThread;
        private XmlFormatter xmlFormatter;

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$000(Builder builder) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ String access$100(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ JsonFormatter access$1000(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ XmlFormatter access$1100(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ ThrowableFormatter access$1200(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ ThreadFormatter access$1300(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ StackTraceFormatter access$1400(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ BorderFormatter access$1500(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ Map access$1600(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ List access$1700(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ Printer access$1800(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$200(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$300(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$400(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$500(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ String access$600(Builder builder) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ int access$700(Builder builder) {
            return 0;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$800(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        static /* synthetic */ boolean access$900(Builder builder) {
            return false;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder addInterceptor(Interceptor interceptor) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public <T> Builder addObjectFormatter(Class<T> cls, ObjectFormatter<? super T> objectFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder b() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder borderFormatter(BorderFormatter borderFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Logger build() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void d(Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void d(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void d(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void d(String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void d(Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder disableBorder() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder disableStackTrace() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder disableThreadInfo() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void e(Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void e(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void e(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void e(String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void e(Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder enableBorder() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder enableStackTrace(int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder enableStackTrace(String str, int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder enableThreadInfo() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void i(Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void i(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void i(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void i(String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void i(Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void json(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder jsonFormatter(JsonFormatter jsonFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void log(int i, Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void log(int i, String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void log(int i, String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void log(int i, String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void log(int i, Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder logLevel(int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder nb() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder nst() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder nt() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder printers(Printer... printerArr) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder st(int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder st(String str, int i) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder stackTraceFormatter(StackTraceFormatter stackTraceFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        @Deprecated
        public Builder t() {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder tag(String str) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder threadFormatter(ThreadFormatter threadFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder throwableFormatter(ThrowableFormatter throwableFormatter) {
            return null;
        }

        /* JADX WARN: Invalid debug info offset */
        public void v(Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void v(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void v(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void v(String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void v(Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void w(Object obj) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void w(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void w(String str, Throwable th) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void w(String str, Object... objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void w(Object[] objArr) {
        }

        /* JADX WARN: Invalid debug info offset */
        public void xml(String str) {
        }

        /* JADX WARN: Invalid debug info offset */
        public Builder xmlFormatter(XmlFormatter xmlFormatter) {
            return null;
        }
    }

    Logger(LogConfiguration logConfiguration, Printer printer) {
        this.logConfiguration = logConfiguration;
        this.printer = printer;
    }

    private String formatArgs(String str, Object... objArr) {
        if (str != null) {
            return String.format(str, objArr);
        }
        StringBuilder sb = new StringBuilder();
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(objArr[i]);
        }
        return sb.toString();
    }

    private <T> void println(int i, T t) {
        String string;
        LogConfiguration logConfiguration = this.logConfiguration;
        if (i < logConfiguration.logLevel) {
            return;
        }
        if (t != null) {
            ObjectFormatter<? super T> objectFormatter = logConfiguration.getObjectFormatter(t);
            string = objectFormatter != null ? objectFormatter.format(t) : t.toString();
        } else {
            string = "null";
        }
        printlnInternal(i, string);
    }

    private void printlnInternal(int i, String str) {
        String str2;
        String string;
        LogConfiguration logConfiguration = this.logConfiguration;
        String str3 = logConfiguration.tag;
        String str4 = logConfiguration.withThread ? logConfiguration.threadFormatter.format(Thread.currentThread()) : null;
        LogConfiguration logConfiguration2 = this.logConfiguration;
        if (logConfiguration2.withStackTrace) {
            StackTraceFormatter stackTraceFormatter = logConfiguration2.stackTraceFormatter;
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            LogConfiguration logConfiguration3 = this.logConfiguration;
            str2 = stackTraceFormatter.format(StackTraceUtil.getCroppedRealStackTrack(stackTrace, logConfiguration3.stackTraceOrigin, logConfiguration3.stackTraceDepth));
        } else {
            str2 = null;
        }
        if (this.logConfiguration.interceptors != null) {
            LogItem logItem = new LogItem(i, str3, str4, str2, str);
            for (Interceptor interceptor : this.logConfiguration.interceptors) {
                logItem = interceptor.intercept(logItem);
                if (logItem == null) {
                    return;
                }
                if (logItem.tag == null || logItem.msg == null) {
                    Platform.get().error("Interceptor " + interceptor + " should not remove the tag or message of a log, if you don't want to print this log, just return a null when intercept.");
                    return;
                }
            }
            i = logItem.level;
            str3 = logItem.tag;
            str4 = logItem.threadInfo;
            str2 = logItem.stackTraceInfo;
            str = logItem.msg;
        }
        Printer printer = this.printer;
        LogConfiguration logConfiguration4 = this.logConfiguration;
        if (logConfiguration4.withBorder) {
            string = logConfiguration4.borderFormatter.format(new String[]{str4, str2, str});
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append(str4 != null ? str4 + SystemCompat.lineSeparator : "");
            sb.append(str2 != null ? str2 + SystemCompat.lineSeparator : "");
            sb.append(str);
            string = sb.toString();
        }
        printer.println(i, str3, string);
    }

    public void d(Object obj) {
        println(3, obj);
    }

    public void e(Object obj) {
        println(6, obj);
    }

    public void i(Object obj) {
        println(4, obj);
    }

    public void json(String str) {
        LogConfiguration logConfiguration = this.logConfiguration;
        if (3 < logConfiguration.logLevel) {
            return;
        }
        printlnInternal(3, logConfiguration.jsonFormatter.format(str));
    }

    public void log(int i, Object obj) {
        println(i, obj);
    }

    public void v(Object obj) {
        println(2, obj);
    }

    public void w(Object obj) {
        println(5, obj);
    }

    public void xml(String str) {
        LogConfiguration logConfiguration = this.logConfiguration;
        if (3 < logConfiguration.logLevel) {
            return;
        }
        printlnInternal(3, logConfiguration.xmlFormatter.format(str));
    }

    public void d(Object[] objArr) {
        println(3, objArr);
    }

    public void e(Object[] objArr) {
        println(6, objArr);
    }

    public void i(Object[] objArr) {
        println(4, objArr);
    }

    public void log(int i, Object[] objArr) {
        println(i, objArr);
    }

    public void v(Object[] objArr) {
        println(2, objArr);
    }

    public void w(Object[] objArr) {
        println(5, objArr);
    }

    public void d(String str, Object... objArr) {
        println(3, str, objArr);
    }

    public void e(String str, Object... objArr) {
        println(6, str, objArr);
    }

    public void i(String str, Object... objArr) {
        println(4, str, objArr);
    }

    public void log(int i, String str, Object... objArr) {
        println(i, str, objArr);
    }

    public void v(String str, Object... objArr) {
        println(2, str, objArr);
    }

    public void w(String str, Object... objArr) {
        println(5, str, objArr);
    }

    Logger(Builder builder) {
        LogConfiguration.Builder builder2 = new LogConfiguration.Builder(XLog.sLogConfiguration);
        if (Builder.access$000(builder) != 0) {
            builder2.logLevel(Builder.access$000(builder));
        }
        if (Builder.access$100(builder) != null) {
            builder2.tag(Builder.access$100(builder));
        }
        if (Builder.access$200(builder)) {
            if (Builder.access$300(builder)) {
                builder2.enableThreadInfo();
            } else {
                builder2.disableThreadInfo();
            }
        }
        if (Builder.access$400(builder)) {
            if (Builder.access$500(builder)) {
                builder2.enableStackTrace(Builder.access$600(builder), Builder.access$700(builder));
            } else {
                builder2.disableStackTrace();
            }
        }
        if (Builder.access$800(builder)) {
            if (Builder.access$900(builder)) {
                builder2.enableBorder();
            } else {
                builder2.disableBorder();
            }
        }
        if (Builder.access$1000(builder) != null) {
            builder2.jsonFormatter(Builder.access$1000(builder));
        }
        if (Builder.access$1100(builder) != null) {
            builder2.xmlFormatter(Builder.access$1100(builder));
        }
        if (Builder.access$1200(builder) != null) {
            builder2.throwableFormatter(Builder.access$1200(builder));
        }
        if (Builder.access$1300(builder) != null) {
            builder2.threadFormatter(Builder.access$1300(builder));
        }
        if (Builder.access$1400(builder) != null) {
            builder2.stackTraceFormatter(Builder.access$1400(builder));
        }
        if (Builder.access$1500(builder) != null) {
            builder2.borderFormatter(Builder.access$1500(builder));
        }
        if (Builder.access$1600(builder) != null) {
            builder2.objectFormatters(Builder.access$1600(builder));
        }
        if (Builder.access$1700(builder) != null) {
            builder2.interceptors(Builder.access$1700(builder));
        }
        this.logConfiguration = builder2.build();
        if (Builder.access$1800(builder) != null) {
            this.printer = Builder.access$1800(builder);
        } else {
            this.printer = XLog.sPrinter;
        }
    }

    public void d(String str) {
        println(3, str);
    }

    public void e(String str) {
        println(6, str);
    }

    public void i(String str) {
        println(4, str);
    }

    public void log(int i, String str) {
        println(i, str);
    }

    public void v(String str) {
        println(2, str);
    }

    public void w(String str) {
        println(5, str);
    }

    public void d(String str, Throwable th) {
        println(3, str, th);
    }

    public void e(String str, Throwable th) {
        println(6, str, th);
    }

    public void i(String str, Throwable th) {
        println(4, str, th);
    }

    public void log(int i, String str, Throwable th) {
        println(i, str, th);
    }

    public void v(String str, Throwable th) {
        println(2, str, th);
    }

    public void w(String str, Throwable th) {
        println(5, str, th);
    }

    private void println(int i, Object[] objArr) {
        if (i < this.logConfiguration.logLevel) {
            return;
        }
        printlnInternal(i, Arrays.deepToString(objArr));
    }

    private void println(int i, String str, Object... objArr) {
        if (i < this.logConfiguration.logLevel) {
            return;
        }
        printlnInternal(i, formatArgs(str, objArr));
    }

    void println(int i, String str) {
        if (i < this.logConfiguration.logLevel) {
            return;
        }
        if (str == null) {
            str = "";
        }
        printlnInternal(i, str);
    }

    private void println(int i, String str, Throwable th) {
        String str2;
        if (i < this.logConfiguration.logLevel) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (str == null || str.length() == 0) {
            str2 = "";
        } else {
            str2 = str + SystemCompat.lineSeparator;
        }
        sb.append(str2);
        sb.append(this.logConfiguration.throwableFormatter.format(th));
        printlnInternal(i, sb.toString());
    }
}
