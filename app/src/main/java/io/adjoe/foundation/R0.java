package io.adjoe.foundation;

import io.adjoe.johttp.HttpError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class R0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v1 f26959a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R0(v1 v1Var) {
        super(1);
        this.f26959a = v1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HttpError it = (HttpError) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26959a.invoke(new T0(it));
        return Unit.INSTANCE;
    }
}
