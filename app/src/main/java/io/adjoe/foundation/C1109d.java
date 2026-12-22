package io.adjoe.foundation;

import androidx.credentials.exceptions.CreateCredentialException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1109d implements androidx.credentials.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f27007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f27008b;

    public C1109d(H h10, J j10) {
        this.f27007a = h10;
        this.f27008b = j10;
    }

    @Override // androidx.credentials.m
    public final void onError(Object obj) {
        CreateCredentialException e10 = (CreateCredentialException) obj;
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f27007a.invoke(new Exception("Credential creation failed.", e10));
    }

    @Override // androidx.credentials.m
    public final void onResult(Object obj) {
        String registrationResponseJson;
        androidx.credentials.c result = (androidx.credentials.c) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        Unit unit = null;
        androidx.credentials.i iVar = result instanceof androidx.credentials.i ? (androidx.credentials.i) result : null;
        if (iVar != null && (registrationResponseJson = iVar.getRegistrationResponseJson()) != null) {
            this.f27008b.invoke(registrationResponseJson);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.f27007a.invoke(new IllegalStateException("Incorrect response type received for credential creation request."));
        }
    }
}
