package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class ib extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l9 f26209a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib(l9 l9Var) {
        super(1);
        this.f26209a = l9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        l9 l9Var = this.f26209a;
        PlaytimeResponseError error2 = new PlaytimeResponseError(error);
        Intrinsics.checkNotNullParameter(error2, "error");
        l9Var.f26300a.onError(error2);
        l9Var.f26301b.finish(true);
        return Unit.INSTANCE;
    }
}
