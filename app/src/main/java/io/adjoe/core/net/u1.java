package io.adjoe.core.net;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 extends Lambda implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f26597a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(r1 r1Var) {
        super(0);
        this.f26597a = r1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LinkedHashSet linkedHashSet = v1.f26638a;
        r1 r1Var = this.f26597a;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(r1Var);
        }
        return Unit.INSTANCE;
    }
}
