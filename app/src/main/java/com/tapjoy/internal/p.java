package com.tapjoy.internal;

import android.os.SystemClock;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes6.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f23037a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile long f23038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile long f23039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile long f23040d;

    static {
        a(false, "System", System.currentTimeMillis(), SystemClock.elapsedRealtime(), LongCompanionObject.MAX_VALUE);
    }

    public static synchronized void a(boolean z10, String str, long j10, long j11, long j12) {
        f23037a = z10;
        f23038b = j10;
        f23039c = j11;
        f23040d = f23038b - f23039c;
        a();
        System.currentTimeMillis();
    }

    public static long a() {
        return SystemClock.elapsedRealtime() + f23040d;
    }
}
