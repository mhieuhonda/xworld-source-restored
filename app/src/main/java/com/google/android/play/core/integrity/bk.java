package com.google.android.play.core.integrity;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bk extends br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ long f18619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f18620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bs f18621c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(bs bsVar, TaskCompletionSource taskCompletionSource, int i10, long j10, TaskCompletionSource taskCompletionSource2) {
        super(bsVar, taskCompletionSource);
        this.f18619a = j10;
        this.f18620b = taskCompletionSource2;
        Objects.requireNonNull(bsVar);
        this.f18621c = bsVar;
    }

    @Override // com.google.android.play.integrity.internal.t
    public final void b() {
        bs bsVar = this.f18621c;
        if (bs.m(bsVar)) {
            super.a(new StandardIntegrityException(-2, false, null));
            return;
        }
        if (bs.l(bsVar, 0)) {
            super.a(new StandardIntegrityException(-14, false, null));
            return;
        }
        try {
            ((com.google.android.play.integrity.internal.i) bsVar.f18641a.e()).e(bs.b(bsVar, this.f18619a, 0), new bq(bsVar, this.f18620b));
        } catch (RemoteException e10) {
            this.f18621c.f18642b.c(e10, "warmUpIntegrityToken(%s)", Long.valueOf(this.f18619a));
            this.f18620b.trySetException(new StandardIntegrityException(-100, false, e10));
        }
    }
}
