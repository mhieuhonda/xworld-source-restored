package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bq extends bn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bs f18638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(bs bsVar, TaskCompletionSource taskCompletionSource) {
        super(bsVar, taskCompletionSource);
        Objects.requireNonNull(bsVar);
        this.f18638c = bsVar;
        this.f18639d = new com.google.android.play.integrity.internal.s("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.bn, com.google.android.play.integrity.internal.k
    public final void e(Bundle bundle) throws RemoteException {
        super.e(bundle);
        this.f18639d.d("onWarmUpExpressIntegrityToken", new Object[0]);
        ApiException apiExceptionA = this.f18638c.f18646f.a(bundle);
        if (apiExceptionA != null) {
            this.f18632a.trySetException(apiExceptionA);
        } else {
            this.f18632a.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
