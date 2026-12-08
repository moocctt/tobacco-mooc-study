package cn.com.infosec.mobile.android.xlog.internal;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import cn.com.infosec.mobile.android.xlog.formatter.message.object.BundleFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.object.IntentFormatter;
import cn.com.infosec.mobile.android.xlog.formatter.message.object.ObjectFormatter;
import cn.com.infosec.mobile.android.xlog.printer.AndroidPrinter;
import cn.com.infosec.mobile.android.xlog.printer.ConsolePrinter;
import cn.com.infosec.mobile.android.xlog.printer.Printer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class Platform {
    private static final Platform PLATFORM = findPlatform();

    static class Android extends Platform {
        private static final Map<Class<?>, ObjectFormatter<?>> BUILTIN_OBJECT_FORMATTERS;

        static {
            HashMap map = new HashMap();
            map.put(Bundle.class, new BundleFormatter());
            map.put(Intent.class, new IntentFormatter());
            BUILTIN_OBJECT_FORMATTERS = Collections.unmodifiableMap(map);
        }

        Android() {
        }

        @Override // cn.com.infosec.mobile.android.xlog.internal.Platform
        Map<Class<?>, ObjectFormatter<?>> builtinObjectFormatters() {
            return BUILTIN_OBJECT_FORMATTERS;
        }

        @Override // cn.com.infosec.mobile.android.xlog.internal.Platform
        Printer defaultPrinter() {
            return new AndroidPrinter();
        }

        @Override // cn.com.infosec.mobile.android.xlog.internal.Platform
        public void error(String str) {
        }

        @Override // cn.com.infosec.mobile.android.xlog.internal.Platform
        String lineSeparator() {
            return Build.VERSION.SDK_INT < 19 ? "\n" : System.lineSeparator();
        }

        @Override // cn.com.infosec.mobile.android.xlog.internal.Platform
        public void warn(String str) {
        }
    }

    private static Platform findPlatform() {
        try {
            Class.forName("android.os.Build");
            if (Build.VERSION.SDK_INT != 0) {
                return new Android();
            }
        } catch (ClassNotFoundException unused) {
        }
        return new Platform();
    }

    public static Platform get() {
        return PLATFORM;
    }

    Map<Class<?>, ObjectFormatter<?>> builtinObjectFormatters() {
        return Collections.emptyMap();
    }

    Printer defaultPrinter() {
        return new ConsolePrinter();
    }

    public void error(String str) {
        System.out.println(str);
    }

    String lineSeparator() {
        return System.lineSeparator();
    }

    public void warn(String str) {
        System.out.println(str);
    }
}
