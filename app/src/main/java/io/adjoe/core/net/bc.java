package io.adjoe.core.net;

import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class bc extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m9 f25908a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc(m9 m9Var) {
        super(1);
        this.f25908a = m9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        this.f25908a.onError(new PlaytimeResponseError(error));
        return Unit.INSTANCE;
    }
}
