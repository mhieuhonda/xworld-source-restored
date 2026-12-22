package io.adjoe.foundation;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.adjoe.foundation.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1139s0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1143u0 f27089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Time f27090b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1139s0(C1143u0 c1143u0, Time time) {
        super(0);
        this.f27089a = c1143u0;
        this.f27090b = time;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.areEqual(this.f27089a.f27105f, this.f27090b)) {
            this.f27089a.a();
            C1143u0 c1143u0 = this.f27089a;
            c1143u0.getClass();
            Time timeNow = TimeKt.now();
            c1143u0.f27105f = timeNow;
            c1143u0.f27103d.io(C1143u0.f27099g, new C1139s0(c1143u0, timeNow));
        }
        return Unit.INSTANCE;
    }
}
