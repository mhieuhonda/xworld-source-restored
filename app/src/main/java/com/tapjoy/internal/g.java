package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class g extends i<Integer> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22679c;

    public g(SharedPreferences sharedPreferences, String str, int i10) {
        super(sharedPreferences, str);
        this.f22679c = i10;
    }

    public void a(Integer num) {
        if (num != null) {
            a(num.intValue());
        } else {
            a();
        }
    }

    public int b() {
        return this.f22733a.getInt(this.f22734b, this.f22679c);
    }

    public Integer c() {
        return Integer.valueOf(b());
    }

    public void a(int i10) {
        this.f22733a.edit().putInt(this.f22734b, i10).apply();
    }
}
