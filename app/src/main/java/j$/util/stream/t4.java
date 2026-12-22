package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class t4 extends v4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new t4((Spliterator.OfInt) spliterator, this);
    }

    @Override // j$.util.Spliterator.OfInt
    public final boolean tryAdvance(IntConsumer intConsumer) {
        boolean z10 = this.f29209c;
        Spliterator spliterator = this.f29207a;
        if (z10) {
            this.f29209c = false;
            boolean zTryAdvance = ((Spliterator.OfInt) spliterator).tryAdvance((IntConsumer) this);
            if (zTryAdvance && a()) {
                IntPredicate intPredicate = null;
                intPredicate.test(this.f29608e);
                throw null;
            }
            if (zTryAdvance) {
                intConsumer.accept(this.f29608e);
            }
            return zTryAdvance;
        }
        return ((Spliterator.OfInt) spliterator).tryAdvance(intConsumer);
    }
}
