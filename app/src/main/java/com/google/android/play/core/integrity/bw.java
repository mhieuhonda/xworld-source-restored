package com.google.android.play.core.integrity;

import android.app.Activity;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.StandardIntegrityManager;

/* JADX INFO: loaded from: classes4.dex */
final class bw extends StandardIntegrityManager.StandardIntegrityToken {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ag f18653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f18654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f18655e = new Object();

    public bw(String str, long j10, ag agVar) {
        this.f18651a = str;
        this.f18653c = agVar;
        this.f18652b = j10;
    }

    public final long a() {
        return this.f18652b;
    }

    public final void b(boolean z10) {
        synchronized (this.f18655e) {
            this.f18654d = true;
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f18655e) {
            z10 = !this.f18654d;
        }
        return z10;
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken
    public final Task<Integer> showDialog(Activity activity, int i10) {
        return this.f18653c.a(activity, i10);
    }

    @Override // com.google.android.play.core.integrity.StandardIntegrityManager.StandardIntegrityToken
    public final String token() {
        return this.f18651a;
    }
}
