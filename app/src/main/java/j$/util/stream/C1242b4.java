package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntFunction;

/* JADX INFO: renamed from: j$.util.stream.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1242b4 extends Z {
    @Override // j$.util.stream.AbstractC1231a
    public final Spliterator E0(AbstractC1231a abstractC1231a, Spliterator spliterator) {
        return EnumC1262f3.ORDERED.j(abstractC1231a.f29413m) ? D0(abstractC1231a, spliterator, new A3(2)).spliterator() : new u4((Spliterator.OfInt) abstractC1231a.x0(spliterator));
    }

    @Override // j$.util.stream.AbstractC1231a
    public final F0 D0(AbstractC1354y1 abstractC1354y1, Spliterator spliterator, IntFunction intFunction) {
        return (F0) new p4(this, abstractC1354y1, spliterator, intFunction).invoke();
    }

    @Override // j$.util.stream.AbstractC1231a
    public final InterfaceC1320r2 G0(int i10, InterfaceC1320r2 interfaceC1320r2) {
        return new C1236a4(this, interfaceC1320r2);
    }
}
