package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class t9 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationListener f26586a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t9(RewardsConnectRegistrationListener rewardsConnectRegistrationListener) {
        super(0);
        this.f26586a = rewardsConnectRegistrationListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26586a.onSuccess();
        return Unit.INSTANCE;
    }
}
