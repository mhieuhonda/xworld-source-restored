package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f22733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f22734b;

    public i(SharedPreferences sharedPreferences, String str) {
        this.f22733a = sharedPreferences;
        this.f22734b = str;
    }

    public void a() {
        this.f22733a.edit().remove(this.f22734b).apply();
    }
}
