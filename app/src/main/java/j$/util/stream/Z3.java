package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes2.dex */
public final class Z3 extends AbstractC1271h2 implements m4 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Predicate f29407s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z3(AbstractC1281j2 abstractC1281j2, int i10, Predicate predicate) {
        super(abstractC1281j2, i10);
        this.f29407s = predicate;
    }

    @Override // j$.util.stream.AbstractC1231a
    public final Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        return EnumC1262f3.ORDERED.j(abstractC1231a.f29413m) ? D0(abstractC1231a, spliterator, new T(18)).spliterator() : new z4(abstractC1231a.x0(spliterator), this.f29407s, 0);
    }

    @Override // j$.util.stream.AbstractC1231a
    public final F0 D0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, IntFunction intFunction) {
        return (F0) new o4(this, abstractC1354y1, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        return new Y3(this, interfaceC1320r2, false);
    }

    @Override // j$.util.stream.m4
    public final n4 g(InterfaceC1348x0 interfaceC1348x0, boolean z10) {
        return new Y3(this, interfaceC1348x0, z10);
    }
}
