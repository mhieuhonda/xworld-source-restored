package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Exception f26867b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AsyncCall asyncCall, Exception exc) {
        super(0);
        this.f26866a = asyncCall;
        this.f26867b = exc;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function1 function1 = this.f26866a.f26853f;
        if (function1 != null) {
            function1.invoke(this.f26867b);
        }
        return Unit.INSTANCE;
    }
}
