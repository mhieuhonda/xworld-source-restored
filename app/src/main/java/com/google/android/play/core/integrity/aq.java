package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.vk.silentauth.SilentAuthInfo;
import j$.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class aq extends com.google.android.play.integrity.internal.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ar f18576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.integrity.internal.s f18577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TaskCompletionSource f18578c;

    public aq(ar arVar, TaskCompletionSource taskCompletionSource) {
        Objects.requireNonNull(arVar);
        this.f18576a = arVar;
        this.f18577b = new com.google.android.play.integrity.internal.s("OnRequestIntegrityTokenCallback");
        this.f18578c = taskCompletionSource;
    }

    @Override // com.google.android.play.integrity.internal.p
    public final void b(Bundle bundle) {
        ar arVar = this.f18576a;
        com.google.android.play.integrity.internal.ae aeVar = arVar.f18579a;
        TaskCompletionSource taskCompletionSource = this.f18578c;
        aeVar.v(taskCompletionSource);
        this.f18577b.d("onRequestIntegrityToken", new Object[0]);
        ApiException apiExceptionA = arVar.f18584f.a(bundle);
        if (apiExceptionA != null) {
            taskCompletionSource.trySetException(apiExceptionA);
            return;
        }
        String string = bundle.getString(SilentAuthInfo.KEY_TOKEN);
        if (string == null) {
            taskCompletionSource.trySetException(new IntegrityServiceException(-100, false, null));
            return;
        }
        long j10 = bundle.getLong("request.token.sid");
        ap apVar = new ap(this, arVar.f18581c, j10);
        a aVar = new a();
        aVar.c(string);
        aVar.a(apVar);
        aVar.b(j10);
        taskCompletionSource.trySetResult(aVar.d());
    }
}
