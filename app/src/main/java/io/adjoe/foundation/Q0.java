package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class Q0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u1 f26958a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q0(u1 u1Var) {
        super(1);
        this.f26958a = u1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26958a.invoke();
        return Unit.INSTANCE;
    }
}
