package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f26859a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Runnable runnable) {
        super(0);
        this.f26859a = runnable;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f26859a.run();
        return Unit.INSTANCE;
    }
}
