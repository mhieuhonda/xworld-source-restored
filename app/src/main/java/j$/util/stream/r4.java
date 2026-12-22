package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class r4 extends s4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new r4((Spliterator.OfDouble) spliterator, this);
    }

    @Override // j$.util.stream.s4, j$.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        tryAdvance((DoubleConsumer) obj);
        return false;
    }

    @Override // j$.util.Spliterator.OfDouble
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        if (this.f29209c && a() && ((Spliterator.OfDouble) this.f29207a).tryAdvance((DoubleConsumer) this)) {
            DoublePredicate doublePredicate = null;
            doublePredicate.test(this.f29591e);
            throw null;
        }
        this.f29209c = false;
        return false;
    }

    @Override // j$.util.stream.A4, j$.util.Spliterator
    public final Spliterator.OfDouble trySplit() {
        if (this.f29208b.get()) {
            return null;
        }
        return (Spliterator.OfDouble) super.trySplit();
    }
}
