package com.tinder.scarlet.lifecycle;

import fa.c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements fa.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LifecycleRegistry f23580a;

    /* JADX WARN: Multi-variable type inference failed */
    public a() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // fa.c
    @NotNull
    public fa.c combineWith(@NotNull fa.c... others) {
        Intrinsics.checkNotNullParameter(others, "others");
        return this.f23580a.combineWith(others);
    }

    @Override // fa.c, gk.b
    public void subscribe(gk.c cVar) {
        this.f23580a.subscribe(cVar);
    }

    public a(@NotNull LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "lifecycleRegistry");
        this.f23580a = lifecycleRegistry;
        lifecycleRegistry.onNext((c.a) c.a.b.INSTANCE);
    }

    public /* synthetic */ a(LifecycleRegistry lifecycleRegistry, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new LifecycleRegistry(0L, 1, null) : lifecycleRegistry);
    }
}
