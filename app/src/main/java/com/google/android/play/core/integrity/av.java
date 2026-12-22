package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
final class av extends IntegrityTokenResponse {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ag f18590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f18591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f18593e = new Object();

    public av(String str, long j10, ag agVar) {
        this.f18589a = str;
        this.f18590b = agVar;
        this.f18591c = j10;
    }

    public final long a() {
        return this.f18591c;
    }

    public final void b(boolean z10) {
        synchronized (this.f18593e) {
            this.f18592d = true;
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f18593e) {
            z10 = !this.f18592d;
        }
        return z10;
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final Task<Integer> showDialog(Activity activity, int i10) {
        return this.f18590b.a(activity, i10);
    }

    @Override // com.google.android.play.core.integrity.IntegrityTokenResponse
    public final String token() {
        return this.f18589a;
    }
}
