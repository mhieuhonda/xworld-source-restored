package io.adjoe.executor;

import io.adjoe.executor.JoExecutor;
import io.adjoe.utils.EnvironmentKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ub.n f26877a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ JoExecutor.Type f26878b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ub.n nVar, JoExecutor.Type type) {
        super(1);
        this.f26877a = nVar;
        this.f26878b = type;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (EnvironmentKt.getDebug()) {
            it.printStackTrace();
        }
        ub.n nVar = this.f26877a;
        JoExecutor.Type type = this.f26878b;
        String name = Thread.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        nVar.invoke(type, name, it);
        return Unit.INSTANCE;
    }
}
