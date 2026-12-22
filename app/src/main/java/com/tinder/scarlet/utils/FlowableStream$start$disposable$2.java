package com.tinder.scarlet.utils;

import androidx.appcompat.app.d0;
import fa.k;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
public /* synthetic */ class FlowableStream$start$disposable$2 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    public FlowableStream$start$disposable$2(Object obj) {
        super(1, obj, k.b.class, "onError", "onError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Throwable th2) {
        invoke2(th2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Throwable p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        d0.a(this.receiver);
        throw null;
    }
}
