package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class e extends i<Boolean> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f22558c;

    public e(SharedPreferences sharedPreferences, String str, boolean z10) {
        super(sharedPreferences, str);
        this.f22558c = z10;
    }

    public void a(boolean z10) {
        this.f22733a.edit().putBoolean(this.f22734b, z10).apply();
    }
}
