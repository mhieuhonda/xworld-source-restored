package org.web3j.abi;

import j$.util.function.Predicate$CC;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class i implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Class f37266a;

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
        return this.f37266a.isAssignableFrom((Class) obj);
    }
}
