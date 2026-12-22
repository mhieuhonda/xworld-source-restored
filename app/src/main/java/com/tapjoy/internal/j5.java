package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes6.dex */
public class j5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j5 f22816c = new j5(-1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f22818b;

    public j5(long j10) {
        this.f22817a = j10;
        this.f22818b = SystemClock.elapsedRealtime();
    }

    public boolean a() {
        try {
            return SystemClock.elapsedRealtime() - this.f22818b > this.f22817a;
        } catch (NullPointerException unused) {
            return true;
        }
    }

    public boolean a(long j10) {
        try {
            return (SystemClock.elapsedRealtime() - this.f22818b) + j10 > this.f22817a;
        } catch (NullPointerException unused) {
            return true;
        }
    }

    public j5(long j10, long j11) {
        this.f22817a = j10;
        try {
            this.f22818b = SystemClock.elapsedRealtime() - j11;
        } catch (NullPointerException unused) {
            this.f22818b = -1L;
        }
    }
}
