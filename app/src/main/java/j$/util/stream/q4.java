package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.DoubleConsumer;
import java.util.function.DoublePredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class q4 extends s4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new q4((Spliterator.OfDouble) spliterator, this);
    }

    @Override // j$.util.Spliterator.OfDouble
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        boolean z10 = this.f29209c;
        Spliterator spliterator = this.f29207a;
        if (z10) {
            this.f29209c = false;
            boolean zTryAdvance = ((Spliterator.OfDouble) spliterator).tryAdvance((DoubleConsumer) this);
            if (zTryAdvance && a()) {
                DoublePredicate doublePredicate = null;
                doublePredicate.test(this.f29591e);
                throw null;
            }
            if (zTryAdvance) {
                doubleConsumer.accept(this.f29591e);
            }
            return zTryAdvance;
        }
        return ((Spliterator.OfDouble) spliterator).tryAdvance(doubleConsumer);
    }
}
