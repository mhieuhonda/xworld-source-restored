package j$.util.stream;

import j$.util.function.IntConsumer$CC;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* JADX INFO: renamed from: j$.util.stream.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1304o0 extends AbstractC1318r0 implements InterfaceC1311p2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        d((Integer) obj);
    }

    public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
        return IntConsumer$CC.$default$andThen(this, intConsumer);
    }

    @Override // j$.util.stream.InterfaceC1311p2
    public final /* synthetic */ void d(Integer num) {
        AbstractC1354y1.F(this, num);
    }

    @Override // j$.util.stream.AbstractC1318r0, j$.util.stream.InterfaceC1320r2
    public final void accept(int i10) {
        if (this.f29577a) {
            return;
        }
        IntPredicate intPredicate = null;
        intPredicate.test(i10);
        throw null;
    }
}
