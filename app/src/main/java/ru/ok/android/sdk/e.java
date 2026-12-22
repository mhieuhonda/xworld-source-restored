package ru.ok.android.sdk;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes8.dex */
public abstract class e {
    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences(d.PREFERENCES_FILE, 0);
    }

    public static String b(Context context) {
        return a(context).getString("ok_sdk_tkn", null);
    }

    public static String c(Context context) {
        return a(context).getString("acctkn", null);
    }

    public static String d(Context context) {
        return a(context).getString("ssk", null);
    }

    public static void e(Context context) {
        SharedPreferences.Editor editorEdit = a(context).edit();
        editorEdit.remove("acctkn");
        editorEdit.remove("ssk");
        editorEdit.remove("ok_sdk_tkn");
        editorEdit.apply();
    }

    public static void f(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = a(context).edit();
        editorEdit.putString("acctkn", str);
        editorEdit.putString("ssk", str2);
        editorEdit.apply();
    }
}
