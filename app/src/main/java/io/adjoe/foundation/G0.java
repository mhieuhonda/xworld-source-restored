package io.adjoe.foundation;

import io.adjoe.johttp.Response;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class G0 extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1130n0 f26919a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G0(C1130n0 c1130n0) {
        super(1);
        this.f26919a = c1130n0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Response it = (Response) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.f26919a.invoke();
        return Unit.INSTANCE;
    }
}
