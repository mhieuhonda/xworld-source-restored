package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p9 implements RewardsConnectRegistrationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u9 f26432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncTimer f26433b;

    public p9(u9 u9Var, AsyncTimer asyncTimer) {
        this.f26432a = u9Var;
        this.f26433b = asyncTimer;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        this.f26432a.onFailure(e10);
        this.f26433b.finish(true);
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        this.f26432a.onSuccess();
        AsyncTimer.DefaultImpls.finish$default(this.f26433b, false, 1, null);
    }
}
