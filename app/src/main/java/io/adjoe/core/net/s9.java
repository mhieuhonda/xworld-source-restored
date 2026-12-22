package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class s9 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationListener f26561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationFailureException f26562b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(RewardsConnectRegistrationListener rewardsConnectRegistrationListener, RewardsConnectRegistrationFailureException rewardsConnectRegistrationFailureException) {
        super(0);
        this.f26561a = rewardsConnectRegistrationListener;
        this.f26562b = rewardsConnectRegistrationFailureException;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26561a.onFailure(this.f26562b);
        return Unit.INSTANCE;
    }
}
