package io.adjoe.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1134p0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1137r0 f27064a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1134p0(C1137r0 c1137r0) {
        super(0);
        this.f27064a = c1137r0;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        C0 c02 = this.f27064a.f27074b;
        synchronized (c02) {
            c02.f26905g.set(false);
        }
        this.f27064a.f27083k.set(false);
        if (this.f27064a.f27084l.getAndSet(false)) {
            C1137r0 c1137r0 = this.f27064a;
            c1137r0.f27082j = null;
            c1137r0.a(true);
        }
        return Unit.INSTANCE;
    }
}
