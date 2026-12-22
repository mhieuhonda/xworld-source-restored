package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class w4 extends y4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new w4((Spliterator.OfLong) spliterator, this);
    }

    @Override // j$.util.Spliterator.OfLong
    public final boolean tryAdvance(LongConsumer longConsumer) {
        boolean z10 = this.f29209c;
        Spliterator spliterator = this.f29207a;
        if (z10) {
            this.f29209c = false;
            boolean zTryAdvance = ((Spliterator.OfLong) spliterator).tryAdvance((LongConsumer) this);
            if (zTryAdvance && a()) {
                LongPredicate longPredicate = null;
                longPredicate.test(this.f29629e);
                throw null;
            }
            if (zTryAdvance) {
                longConsumer.accept(this.f29629e);
            }
            return zTryAdvance;
        }
        return ((Spliterator.OfLong) spliterator).tryAdvance(longConsumer);
    }
}
