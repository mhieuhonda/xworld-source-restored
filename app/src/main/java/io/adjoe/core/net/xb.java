package io.adjoe.core.net;

import io.adjoe.executor.JoExecutorScope;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class xb extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationListener f26728a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb(RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        super(1);
        this.f26728a = rewardsConnectRegistrationListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        wb t10 = new wb(this.f26728a, error);
        kotlin.i iVar = g9.f26138a;
        Intrinsics.checkNotNullParameter(t10, "t");
        ((JoExecutorScope) g9.f26138a.getValue()).ui(t10);
        return Unit.INSTANCE;
    }
}
