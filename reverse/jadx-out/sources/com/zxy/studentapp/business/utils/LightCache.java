package com.zxy.studentapp.business.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /Users/user/tobacco-re/dump/fixed/dump_7a2894d000_8937992.dex */
public class LightCache {
    private static final String CACHA = "ZXYCACHE";
    private SharedPreferences sharedPreferences;

    private LightCache() {
    }

    private static class SingleTon {
        private static LightCache lightCache = new LightCache();

        private SingleTon() {
        }
    }

    public static LightCache getInstance(Context context) {
        SingleTon.lightCache.init(context);
        return SingleTon.lightCache;
    }

    private void init(Context context) {
        if (this.sharedPreferences == null) {
            this.sharedPreferences = context.getSharedPreferences(CACHA, 0);
        }
    }

    public synchronized String get(String key) {
        if (key.startsWith("zxy.")) {
            Type type = new TypeToken<List<String>>(this) { // from class: com.zxy.studentapp.business.utils.LightCache.1
                final /* synthetic */ LightCache this$0;
            }.getType();
            List list = (List) new Gson().fromJson(this.sharedPreferences.getString("languageKey", ""), type);
            if (list == null) {
                return "";
            }
            for (int i = 0; i < list.size(); i++) {
                String string = this.sharedPreferences.getString((String) list.get(i), "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        String strOptString = new JSONObject(string).optString(key);
                        if (!TextUtils.isEmpty(strOptString)) {
                            return strOptString;
                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            return "";
        }
        return this.sharedPreferences.getString(key, "");
    }

    public synchronized String get(String key, String def) {
        if (key.startsWith("zxy.")) {
            Type type = new TypeToken<List<String>>(this) { // from class: com.zxy.studentapp.business.utils.LightCache.2
                final /* synthetic */ LightCache this$0;
            }.getType();
            List list = (List) new Gson().fromJson(this.sharedPreferences.getString("languageKey", ""), type);
            if (list == null) {
                return def;
            }
            for (int i = 0; i < list.size(); i++) {
                String string = this.sharedPreferences.getString((String) list.get(i), "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        String strOptString = new JSONObject(string).optString(key);
                        if (!TextUtils.isEmpty(strOptString)) {
                            return strOptString;
                        }
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
            return def;
        }
        return this.sharedPreferences.getString(key, def);
    }

    public synchronized void set(String key, String value) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }

    public synchronized void setLong(String key, long value) {
        SharedPreferences.Editor editorEdit = this.sharedPreferences.edit();
        editorEdit.putLong(key, value);
        editorEdit.apply();
    }

    public synchronized long getLong(String key) {
        return this.sharedPreferences.getLong(key, -1L);
    }
}
