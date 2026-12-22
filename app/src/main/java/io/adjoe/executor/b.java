package io.adjoe.executor;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f26860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f26861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f26862c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Function2 function2, g gVar, e eVar) {
        super(0);
        this.f26860a = function2;
        this.f26861b = gVar;
        this.f26862c = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            this.f26860a.invoke(this.f26861b, this.f26862c);
        } catch (Exception e10) {
            this.f26862c.invoke(e10);
        }
        return Unit.INSTANCE;
    }
}
