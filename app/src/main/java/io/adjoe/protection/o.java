package io.adjoe.protection;

import android.util.Base64;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f27572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f27573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f27574c;

    public o(String str, String str2, long j10) {
        this.f27572a = str;
        this.f27573b = str2;
        this.f27574c = j10;
    }

    public final String a() throws NoSuchAlgorithmException {
        return Base64.encodeToString(h.a(String.format(Locale.ENGLISH, "%s%s%d", this.f27572a, this.f27573b, Long.valueOf(this.f27574c))), 10);
    }

    public final long b() {
        return this.f27574c;
    }
}
