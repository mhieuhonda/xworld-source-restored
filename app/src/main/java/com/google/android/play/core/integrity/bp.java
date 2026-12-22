package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.vk.silentauth.SilentAuthInfo;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class bp extends bn {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ bs f18635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f18637e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bp(bs bsVar, TaskCompletionSource taskCompletionSource, long j10) {
        super(bsVar, taskCompletionSource);
        Objects.requireNonNull(bsVar);
        this.f18635c = bsVar;
        this.f18636d = new com.google.android.play.integrity.internal.s("OnRequestIntegrityTokenCallback");
        this.f18637e = j10;
    }

    @Override // com.google.android.play.core.integrity.bn, com.google.android.play.integrity.internal.k
    public final void c(Bundle bundle) throws RemoteException {
        super.c(bundle);
        this.f18636d.d("onRequestExpressIntegrityToken", new Object[0]);
        bs bsVar = this.f18635c;
        ApiException apiExceptionA = bsVar.f18646f.a(bundle);
        if (apiExceptionA != null) {
            this.f18632a.trySetException(apiExceptionA);
            return;
        }
        long j10 = bundle.getLong("request.token.sid");
        bo boVar = new bo(this, bsVar.f18643c, j10);
        TaskCompletionSource taskCompletionSource = this.f18632a;
        b bVar = new b();
        bVar.c(bundle.getString(SilentAuthInfo.KEY_TOKEN));
        bVar.a(boVar);
        bVar.b(j10);
        taskCompletionSource.trySetResult(bVar.d());
    }
}
