package com.tapjoy.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes6.dex */
public class h extends i<Long> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22701c;

    public h(SharedPreferences sharedPreferences, String str, long j10) {
        super(sharedPreferences, str);
        this.f22701c = j10;
    }

    public SharedPreferences.Editor a(SharedPreferences.Editor editor, Long l10) {
        if (l10 == null) {
            return editor.remove(this.f22734b);
        }
        return editor.putLong(this.f22734b, l10.longValue());
    }

    public long b() {
        return this.f22733a.getLong(this.f22734b, this.f22701c);
    }
}
