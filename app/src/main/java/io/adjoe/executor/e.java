package io.adjoe.executor;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Lambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f26868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AsyncCall f26869b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f26870c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AtomicBoolean atomicBoolean, AsyncCall asyncCall, Runnable runnable) {
        super(1);
        this.f26868a = atomicBoolean;
        this.f26869b = asyncCall;
        this.f26870c = runnable;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception error = (Exception) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.f26868a.compareAndSet(false, true)) {
            this.f26869b.f26848a.getCpu().remove(this.f26870c);
            this.f26869b.f26851d.invoke(new d(this.f26869b, error));
        }
        return Unit.INSTANCE;
    }
}
