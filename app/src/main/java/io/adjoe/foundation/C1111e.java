package io.adjoe.foundation;

import androidx.credentials.exceptions.GetCredentialException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.adjoe.foundation.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1111e implements androidx.credentials.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I f27010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ J f27011b;

    public C1111e(I i10, J j10) {
        this.f27010a = i10;
        this.f27011b = j10;
    }

    @Override // androidx.credentials.m
    public final void onError(Object obj) {
        GetCredentialException e10 = (GetCredentialException) obj;
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f27010a.invoke(new Exception("Credential fetch failed.", e10));
    }

    @Override // androidx.credentials.m
    public final void onResult(Object obj) {
        String authenticationResponseJson;
        androidx.credentials.h1 result = (androidx.credentials.h1) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        androidx.credentials.j credential = result.getCredential();
        Unit unit = null;
        androidx.credentials.p1 p1Var = credential instanceof androidx.credentials.p1 ? (androidx.credentials.p1) credential : null;
        if (p1Var != null && (authenticationResponseJson = p1Var.getAuthenticationResponseJson()) != null) {
            this.f27011b.invoke(authenticationResponseJson);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            this.f27010a.invoke(new IllegalStateException("Incorrect response type received for get credential request."));
        }
    }
}
