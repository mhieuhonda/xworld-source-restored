package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectResetFailureException;
import io.adjoe.sdk.connect.RewardsConnectResetListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class zb extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectResetListener f26840a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb(RewardsConnectResetListener rewardsConnectResetListener) {
        super(1);
        this.f26840a = rewardsConnectResetListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        this.f26840a.onFailure(new RewardsConnectResetFailureException(error.getMessage()));
        return Unit.INSTANCE;
    }
}
