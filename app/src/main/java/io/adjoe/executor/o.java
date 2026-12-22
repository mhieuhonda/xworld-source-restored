package io.adjoe.executor;

import java.util.concurrent.Future;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Future f26885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f26886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f26887c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Future future, boolean z10, Function0 function0) {
        super(0);
        this.f26885a = future;
        this.f26886b = z10;
        this.f26887c = function0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!this.f26885a.isDone()) {
            if (this.f26886b) {
                this.f26885a.cancel(true);
            }
            Function0 function0 = this.f26887c;
            if (function0 != null) {
                function0.invoke();
            }
        }
        return Unit.INSTANCE;
    }
}
