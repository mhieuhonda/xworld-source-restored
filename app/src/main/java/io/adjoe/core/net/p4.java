package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.passkey.PasskeyException;
import io.adjoe.sdk.connect.RewardsConnectRegistrationFailureException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class p4 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f26404a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(g4 g4Var) {
        super(1);
        this.f26404a = g4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PasskeyException it = (PasskeyException) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((JoeLogger) e7.f26033a.getValue()).error("User registration failed.").withError(it).log();
        this.f26404a.onFailure(new RewardsConnectRegistrationFailureException(it));
        return Unit.INSTANCE;
    }
}
