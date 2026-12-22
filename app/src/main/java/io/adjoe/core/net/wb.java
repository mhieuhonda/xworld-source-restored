package io.adjoe.core.net;

import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class wb extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RewardsConnectRegistrationListener f26673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f26674b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wb(RewardsConnectRegistrationListener rewardsConnectRegistrationListener, Exception exc) {
        super(0);
        this.f26673a = rewardsConnectRegistrationListener;
        this.f26674b = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26673a.onFailure(new RewardsConnectRegistrationFailureException(new Exception(this.f26674b)));
        return Unit.INSTANCE;
    }
}
