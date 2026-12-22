package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u9 implements RewardsConnectRegistrationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationListener f26621a;

    public u9(RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        this.f26621a = rewardsConnectRegistrationListener;
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onFailure(RewardsConnectRegistrationFailureException e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        s9 t10 = new s9(this.f26621a, e10);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).ui(t10);
    }

    @Override // io.adjoe.sdk.connect.RewardsConnectRegistrationListener
    public final void onSuccess() {
        t9 t10 = new t9(this.f26621a);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).ui(t10);
    }
}
