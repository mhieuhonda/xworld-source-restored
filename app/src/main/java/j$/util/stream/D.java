package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.Predicate;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final class D implements U3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Predicate f29238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Supplier f29239d;

    public D(boolean z10, EnumC1267g3 enumC1267g3, Object obj, Predicate predicate, Supplier supplier) {
        this.f29236a = (z10 ? 0 : EnumC1262f3.f29480r) | EnumC1262f3.f29483u;
        this.f29237b = obj;
        this.f29238c = predicate;
        this.f29239d = supplier;
    }

    @Override // j$.util.stream.U3
    public final int u() {
        return this.f29236a;
    }

    @Override // j$.util.stream.U3
    public final Object e(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        V3 v32 = (V3) this.f29239d.get();
        abstractC1231a.v0(spliterator, v32);
        Object obj = v32.get();
        return obj != null ? obj : this.f29237b;
    }

    @Override // j$.util.stream.U3
    public final Object h(AbstractC1354y1 abstractC1354y1, Spliterator spliterator) {
        AbstractC1231a abstractC1231a = (AbstractC1231a) abstractC1354y1;
        return new J(this, EnumC1262f3.ORDERED.j(abstractC1231a.f29413m), abstractC1231a, spliterator).invoke();
    }
}
