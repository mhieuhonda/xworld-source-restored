package pro.xworld.usagewindow;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class c0 {
    public static SharedPreferences a(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context);
    }

    public static boolean getBoolean(Context context, String str, boolean z10) {
        return a(context).getBoolean(str, z10);
    }

    public static int getInt(Context context, String str, int i10) {
        return a(context).getInt(str, i10);
    }

    public static long getLong(Context context, String str, long j10) {
        return a(context).getLong(str, j10);
    }

    public static <T> T getObject(Context context, String str, Class<T> cls) {
        try {
            return (T) new Gson().fromJson(getString(context, str, ""), (Class) cls);
        } catch (JsonSyntaxException unused) {
            return null;
        }
    }

    public static String getString(Context context, String str, String str2) {
        return a(context).getString(str, str2);
    }

    public static Set<String> getStringSet(Context context, String str, Set<String> set) {
        return a(context).getStringSet(str, set);
    }

    public static void putBoolean(Context context, String str, boolean z10) {
        a(context).edit().putBoolean(str, z10).apply();
    }

    public static void putInt(Context context, String str, int i10) {
        a(context).edit().putInt(str, i10).apply();
    }

    public static void putLong(Context context, String str, long j10) {
        a(context).edit().putLong(str, j10).apply();
    }

    public static void putString(Context context, String str, String str2) {
        a(context).edit().putString(str, str2).apply();
    }

    public static void putStringSet(Context context, String str, Set<String> set) {
        a(context).edit().putStringSet(str, set).apply();
    }

    public static void remove(Context context, String str) {
        a(context).edit().remove(str).apply();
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
