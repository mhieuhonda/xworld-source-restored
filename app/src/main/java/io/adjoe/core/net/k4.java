package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class k4 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g4 f26267a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(g4 g4Var) {
        super(0);
        this.f26267a = g4Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((JoeLogger) e7.f26033a.getValue()).debug("User was successfully logged in.").withTag(f7.f26063e).log();
        this.f26267a.onSuccess();
        return Unit.INSTANCE;
    }
}
