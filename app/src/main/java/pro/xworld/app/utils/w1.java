package pro.xworld.app.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class w1 {
    public static boolean contains(Context context, String str) {
        return getPreferences(context).contains(str);
    }

    public static boolean getBoolean(Context context, String str, boolean z10) {
        return getPreferences(context).getBoolean(str, z10);
    }

    public static int getInt(Context context, String str, int i10) {
        return getPreferences(context).getInt(str, i10);
    }

    public static long getLong(Context context, String str, long j10) {
        return getPreferences(context).getLong(str, j10);
    }

    public static <T> T getObject(Context context, String str, Class<T> cls) {
        try {
            return (T) new Gson().fromJson(getString(context, str, ""), (Class) cls);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public static SharedPreferences getPreferences(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static String getString(Context context, String str, String str2) {
        return getPreferences(context).getString(str, str2);
    }

    public static Set<String> getStringSet(Context context, String str, Set<String> set) {
        return getPreferences(context).getStringSet(str, set);
    }

    public static void putBoolean(Context context, String str, boolean z10) {
        getPreferences(context).edit().putBoolean(str, z10).apply();
    }

    public static void putInt(Context context, String str, int i10) {
        getPreferences(context).edit().putInt(str, i10).apply();
    }

    public static void putLong(Context context, String str, long j10) {
        getPreferences(context).edit().putLong(str, j10).apply();
    }

    public static void putString(Context context, String str, String str2) {
        getPreferences(context).edit().putString(str, str2).apply();
    }

    public static void putStringSet(Context context, String str, Set<String> set) {
        getPreferences(context).edit().putStringSet(str, set).apply();
    }

    public static void remove(Context context, String str) {
        getPreferences(context).edit().remove(str).apply();
    }

    public static void setObject(Context context, String str, Object obj) {
        Gson gson = new Gson();
        if (obj != null) {
            putString(context, str, gson.toJson(obj));
        } else {
            remove(context, str);
        }
    }
}
