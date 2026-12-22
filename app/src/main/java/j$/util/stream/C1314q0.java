package j$.util.stream;

import j$.util.function.DoubleConsumer$CC;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* JADX INFO: renamed from: j$.util.stream.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1314q0 extends AbstractC1318r0 implements InterfaceC1306o2 {
    @Override // java.util.function.Consumer
    public final /* bridge */ /* synthetic */ void accept(Object obj) {
        n((Double) obj);
    }

    public final /* synthetic */ DoubleConsumer andThen(DoubleConsumer doubleConsumer) {
        return DoubleConsumer$CC.$default$andThen(this, doubleConsumer);
    }

    @Override // j$.util.stream.InterfaceC1306o2
    public final /* synthetic */ void n(Double d10) {
        AbstractC1354y1.D(this, d10);
    }

    @Override // j$.util.stream.AbstractC1318r0, j$.util.stream.InterfaceC1320r2
    public final void accept(double d10) {
        if (this.f29577a) {
            return;
        }
        DoublePredicate doublePredicate = null;
        doublePredicate.test(d10);
        throw null;
    }
}
