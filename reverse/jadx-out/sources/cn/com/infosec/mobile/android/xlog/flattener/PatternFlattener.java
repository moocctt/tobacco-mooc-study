package cn.com.infosec.mobile.android.xlog.flattener;

import cn.com.infosec.mobile.android.xlog.LogLevel;
import com.alipay.sdk.util.h;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2bcbb000_9718144.dex */
public class PatternFlattener implements Flattener, Flattener2 {
    static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss.SSS";
    private static final String PARAM = "[^{}]*";
    private static final String PARAMETER_DATE = "d";
    private static final String PARAMETER_LEVEL_LONG = "L";
    private static final String PARAMETER_LEVEL_SHORT = "l";
    private static final String PARAMETER_MESSAGE = "m";
    private static final String PARAMETER_TAG = "t";
    private static final Pattern PARAM_REGEX = Pattern.compile("\\{([^{}]*)\\}");
    private List<ParameterFiller> parameterFillers;
    private String pattern;

    static class DateFiller extends ParameterFiller {
        String dateFormat;
        private ThreadLocal<SimpleDateFormat> threadLocalDateFormat;

        DateFiller(String str, String str2, String str3) {
            super(str, str2);
            ThreadLocal<SimpleDateFormat> threadLocal = new ThreadLocal<SimpleDateFormat>() { // from class: cn.com.infosec.mobile.android.xlog.flattener.PatternFlattener.DateFiller.1
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // java.lang.ThreadLocal
                public SimpleDateFormat initialValue() {
                    return new SimpleDateFormat(DateFiller.this.dateFormat, Locale.US);
                }
            };
            this.threadLocalDateFormat = threadLocal;
            this.dateFormat = str3;
            try {
                threadLocal.get().format(new Date());
            } catch (Exception e) {
                throw new IllegalArgumentException("Bad date pattern: " + str3, e);
            }
        }

        @Override // cn.com.infosec.mobile.android.xlog.flattener.PatternFlattener.ParameterFiller
        protected String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.wrappedParameter, this.threadLocalDateFormat.get().format(new Date(j)));
        }
    }

    static class LevelFiller extends ParameterFiller {
        boolean useLongName;

        LevelFiller(String str, String str2, boolean z) {
            super(str, str2);
            this.useLongName = z;
        }

        @Override // cn.com.infosec.mobile.android.xlog.flattener.PatternFlattener.ParameterFiller
        protected String fill(String str, long j, int i, String str2, String str3) {
            return this.useLongName ? str.replace(this.wrappedParameter, LogLevel.getLevelName(i)) : str.replace(this.wrappedParameter, LogLevel.getShortLevelName(i));
        }
    }

    static class MessageFiller extends ParameterFiller {
        MessageFiller(String str, String str2) {
            super(str, str2);
        }

        @Override // cn.com.infosec.mobile.android.xlog.flattener.PatternFlattener.ParameterFiller
        protected String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.wrappedParameter, str3);
        }
    }

    static abstract class ParameterFiller {
        String trimmedParameter;
        String wrappedParameter;

        ParameterFiller(String str, String str2) {
            this.wrappedParameter = str;
            this.trimmedParameter = str2;
        }

        protected abstract String fill(String str, long j, int i, String str2, String str3);
    }

    static class TagFiller extends ParameterFiller {
        TagFiller(String str, String str2) {
            super(str, str2);
        }

        @Override // cn.com.infosec.mobile.android.xlog.flattener.PatternFlattener.ParameterFiller
        protected String fill(String str, long j, int i, String str2, String str3) {
            return str.replace(this.wrappedParameter, str2);
        }
    }

    public PatternFlattener(String str) {
        Objects.requireNonNull(str, "Pattern should not be null");
        this.pattern = str;
        List<ParameterFiller> parameters = parseParameters(parsePattern(str));
        this.parameterFillers = parameters;
        if (parameters.size() != 0) {
            return;
        }
        throw new IllegalArgumentException("No recognizable parameter found in the pattern " + str);
    }

    static DateFiller parseDateParameter(String str, String str2) {
        if (str2.startsWith("d ") && str2.length() > 2) {
            return new DateFiller(str, str2, str2.substring(2));
        }
        if (str2.equals("d")) {
            return new DateFiller(str, str2, DEFAULT_DATE_FORMAT);
        }
        return null;
    }

    static LevelFiller parseLevelParameter(String str, String str2) {
        if (str2.equals(PARAMETER_LEVEL_SHORT)) {
            return new LevelFiller(str, str2, false);
        }
        if (str2.equals(PARAMETER_LEVEL_LONG)) {
            return new LevelFiller(str, str2, true);
        }
        return null;
    }

    static MessageFiller parseMessageParameter(String str, String str2) {
        if (str2.equals("m")) {
            return new MessageFiller(str, str2);
        }
        return null;
    }

    private static ParameterFiller parseParameter(String str) {
        String str2 = "{" + str + h.d;
        String strTrim = str.trim();
        DateFiller dateParameter = parseDateParameter(str2, strTrim);
        if (dateParameter != null) {
            return dateParameter;
        }
        LevelFiller levelParameter = parseLevelParameter(str2, strTrim);
        if (levelParameter != null) {
            return levelParameter;
        }
        TagFiller tagParameter = parseTagParameter(str2, strTrim);
        if (tagParameter != null) {
            return tagParameter;
        }
        MessageFiller messageParameter = parseMessageParameter(str2, strTrim);
        if (messageParameter != null) {
            return messageParameter;
        }
        return null;
    }

    private static List<ParameterFiller> parseParameters(List<String> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            ParameterFiller parameter = parseParameter(it.next());
            if (parameter != null) {
                arrayList.add(parameter);
            }
        }
        return arrayList;
    }

    static List<String> parsePattern(String str) {
        ArrayList arrayList = new ArrayList(4);
        Matcher matcher = PARAM_REGEX.matcher(str);
        while (matcher.find()) {
            arrayList.add(matcher.group(1));
        }
        return arrayList;
    }

    static TagFiller parseTagParameter(String str, String str2) {
        if (str2.equals(PARAMETER_TAG)) {
            return new TagFiller(str, str2);
        }
        return null;
    }

    @Override // cn.com.infosec.mobile.android.xlog.flattener.Flattener
    public CharSequence flatten(int i, String str, String str2) {
        return flatten(System.currentTimeMillis(), i, str, str2);
    }

    @Override // cn.com.infosec.mobile.android.xlog.flattener.Flattener2
    public CharSequence flatten(long j, int i, String str, String str2) {
        String str3 = this.pattern;
        Iterator<ParameterFiller> it = this.parameterFillers.iterator();
        String strFill = str3;
        while (it.hasNext()) {
            strFill = it.next().fill(strFill, j, i, str, str2);
        }
        return strFill;
    }
}
