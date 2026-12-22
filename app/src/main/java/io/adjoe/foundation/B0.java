package io.adjoe.foundation;

import io.adjoe.utils.Time;
import io.adjoe.utils.TimeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class B0 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0 f26895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Time f26896b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(C0 c02, Time time) {
        super(0);
        this.f26895a = c02;
        this.f26896b = time;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (Intrinsics.areEqual(this.f26895a.f26903e, this.f26896b)) {
            this.f26895a.a();
            C0 c02 = this.f26895a;
            c02.getClass();
            Time timeNow = TimeKt.now();
            c02.f26903e = timeNow;
            c02.f26901c.io(C0.f26898h, new B0(c02, timeNow));
        }
        return Unit.INSTANCE;
    }
}
