package io.adjoe.executor;

import io.adjoe.executor.JoExecutor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends Lambda implements ub.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ub.n f26883a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f26884b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(ub.n nVar, String str) {
        super(3);
        this.f26883a = nVar;
        this.f26884b = str;
    }

    @Override // ub.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Throwable error = (Throwable) obj3;
        Intrinsics.checkNotNullParameter((JoExecutor.Type) obj, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter((String) obj2, "<anonymous parameter 1>");
        Intrinsics.checkNotNullParameter(error, "error");
        String name = Thread.currentThread().getName();
        this.f26883a.invoke(m.f26882a, this.f26884b + " (" + name + ')', error);
        return Unit.INSTANCE;
    }
}
