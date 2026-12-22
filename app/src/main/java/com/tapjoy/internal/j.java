package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class j extends i<String> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22803c;

    public j(SharedPreferences sharedPreferences, String str, String str2) {
        super(sharedPreferences, str);
        this.f22803c = str2;
    }

    public void a(String str) {
        this.f22733a.edit().putString(this.f22734b, str).apply();
    }

    public String b() {
        return this.f22733a.getString(this.f22734b, this.f22803c);
    }
}
