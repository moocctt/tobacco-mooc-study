package com.zxy.studentapp.common.utils;

import android.text.TextUtils;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class StringUtils {
    private static final String REGEX_EMAIL = "^\\w+([-+.]\\w+)*@\\w+([-.]\\w+)*\\.\\w+([-.]\\w+)*$";

    public static boolean isEmpty(String str) {
        return str == null || "".equals(str.trim());
    }

    public static boolean isEmail(String string) {
        return isMatch(REGEX_EMAIL, string);
    }

    public static boolean isMatch(String regex, String string) {
        return !TextUtils.isEmpty(string) && Pattern.matches(regex, string);
    }

    public static String getUrlName(String origin) {
        try {
            String[] strArrSplit = origin.split("/");
            return strArrSplit[strArrSplit.length - 2] + File.separator + strArrSplit[strArrSplit.length - 1];
        } catch (Exception unused) {
            return "";
        }
    }

    public static int colorNumTrans(String origin) {
        String str;
        if (origin.length() == 3) {
            StringBuffer stringBuffer = new StringBuffer(origin);
            for (int i = 0; i < stringBuffer.length(); i++) {
                stringBuffer.insert(i, "0");
            }
            str = "ff" + stringBuffer.toString();
        } else if (origin.length() == 6) {
            str = "ff" + origin;
        } else {
            str = null;
        }
        return HexToInt(str);
    }

    public static int HexToInt(String strHex) {
        if (!IsHex(strHex)) {
            return 0;
        }
        String upperCase = strHex.toUpperCase();
        if (upperCase.length() > 2 && upperCase.charAt(0) == '0' && upperCase.charAt(1) == 'X') {
            upperCase = upperCase.substring(2);
        }
        int length = upperCase.length();
        int iGetHex = 0;
        for (int i = 0; i < length; i++) {
            try {
                iGetHex += GetHex(upperCase.charAt((length - i) - 1)) * GetPower(16, i);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return iGetHex;
    }

    public static int GetHex(char ch) throws Exception {
        if (ch >= '0' && ch <= '9') {
            return ch - '0';
        }
        char c = 'a';
        if (ch < 'a' || ch > 'f') {
            c = 'A';
            if (ch < 'A' || ch > 'F') {
                throw new Exception("error param");
            }
        }
        return (ch - c) + 10;
    }

    public static int GetPower(int nValue, int nCount) throws Exception {
        if (nCount < 0) {
            throw new Exception("nCount can't small than 1!");
        }
        int i = 1;
        if (nCount == 0) {
            return 1;
        }
        for (int i2 = 0; i2 < nCount; i2++) {
            i *= nValue;
        }
        return i;
    }

    public static boolean IsHex(String strHex) {
        int i = 2;
        if (strHex.length() <= 2 || strHex.charAt(0) != '0' || (strHex.charAt(1) != 'X' && strHex.charAt(1) != 'x')) {
            i = 0;
        }
        while (i < strHex.length()) {
            char cCharAt = strHex.charAt(i);
            if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'A' || cCharAt > 'F') && (cCharAt < 'a' || cCharAt > 'f'))) {
                return false;
            }
            i++;
        }
        return true;
    }
}
