package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
class bn extends com.google.android.play.integrity.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TaskCompletionSource f18632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ bs f18633b;

    public bn(bs bsVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(bsVar);
        this.f18633b = bsVar;
        this.f18632a = taskCompletionSource;
    }

    @Override // com.google.android.play.integrity.internal.k
    public final void b(Bundle bundle) throws RemoteException {
        this.f18633b.f18641a.v(this.f18632a);
    }

    @Override // com.google.android.play.integrity.internal.k
    public void c(Bundle bundle) throws RemoteException {
        this.f18633b.f18641a.v(this.f18632a);
    }

    @Override // com.google.android.play.integrity.internal.k
    public final void d(Bundle bundle) throws RemoteException {
        this.f18633b.f18641a.v(this.f18632a);
    }

    @Override // com.google.android.play.integrity.internal.k
    public void e(Bundle bundle) throws RemoteException {
        this.f18633b.f18641a.v(this.f18632a);
    }
}
