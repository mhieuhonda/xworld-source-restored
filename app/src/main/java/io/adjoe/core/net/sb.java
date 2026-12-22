package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class sb extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n9 f26563a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb(n9 n9Var) {
        super(1);
        this.f26563a = n9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        this.f26563a.onError(new PlaytimeResponseError(error));
        return Unit.INSTANCE;
    }
}
