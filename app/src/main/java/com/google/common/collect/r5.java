package com.google.common.collect;

import j$.util.function.Predicate$CC;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r5 implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f18924a;

    public /* synthetic */ r5(Set set) {
        this.f18924a = set;
    }

    public /* synthetic */ Predicate and(Predicate predicate) {
        return Predicate$CC.$default$and(this, predicate);
    }

    public /* synthetic */ Predicate negate() {
        return Predicate$CC.$default$negate(this);
    }

    public /* synthetic */ Predicate or(Predicate predicate) {
        return Predicate$CC.$default$or(this, predicate);
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f18924a.contains(obj);
    }
}
