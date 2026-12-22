package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class f extends i<Double> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f22644c;

    public f(SharedPreferences sharedPreferences, String str, double d10) {
        super(sharedPreferences, str);
        this.f22644c = d10;
    }

    public SharedPreferences.Editor a(SharedPreferences.Editor editor, Double d10) {
        if (d10 == null) {
            return editor.remove(this.f22734b);
        }
        return editor.putString(this.f22734b, Double.toString(d10.doubleValue()));
    }

    public double b() {
        String string = this.f22733a.getString(this.f22734b, null);
        if (string != null) {
            try {
                return Double.parseDouble(string);
            } catch (NumberFormatException unused) {
            }
        }
        return this.f22644c;
    }
}
