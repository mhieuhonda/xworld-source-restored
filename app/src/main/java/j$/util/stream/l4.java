package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes2.dex */
public final class l4 extends AbstractC1352y implements m4 {
    @Override // j$.util.stream.AbstractC1231a
    public final Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        return EnumC1262f3.ORDERED.j(abstractC1231a.f29413m) ? D0(abstractC1231a, spliterator, new A3(7)).spliterator() : new q4((Spliterator.OfDouble) abstractC1231a.x0(spliterator));
    }

    @Override // j$.util.stream.AbstractC1231a
    public final F0 D0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, IntFunction intFunction) {
        return (F0) new o4(this, abstractC1354y1, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        return new k4(this, interfaceC1320r2, false);
    }

    @Override // j$.util.stream.m4
    public final n4 g(InterfaceC1348x0 interfaceC1348x0, boolean z10) {
        return new k4(this, interfaceC1348x0, z10);
    }
}
