package io.adjoe.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function1 f27110a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(Function1 function1) {
        super(1);
        this.f27110a = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        T0 it = (T0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f27110a.invoke(it);
        return Unit.INSTANCE;
    }
}
