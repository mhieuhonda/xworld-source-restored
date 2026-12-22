package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class f extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26872b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(AsyncCall asyncCall, Object obj) {
        super(0);
        this.f26871a = asyncCall;
        this.f26872b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f26871a.f26852e;
        if (function1 != null) {
            function1.invoke(this.f26872b);
        }
        return Unit.INSTANCE;
    }
}
