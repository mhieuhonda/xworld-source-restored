package io.adjoe.executor;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f26873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f26875c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(AtomicBoolean atomicBoolean, AsyncCall asyncCall, Runnable runnable) {
        super(1);
        this.f26873a = atomicBoolean;
        this.f26874b = asyncCall;
        this.f26875c = runnable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (this.f26873a.compareAndSet(false, true)) {
            this.f26874b.f26848a.getCpu().remove(this.f26875c);
            this.f26874b.f26851d.invoke(new f(this.f26874b, obj));
        }
        return Unit.INSTANCE;
    }
}
