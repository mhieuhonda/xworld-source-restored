package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.IntConsumer;
import java.util.function.IntPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class u4 extends v4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new u4((Spliterator.OfInt) spliterator, this);
    }

    @Override // j$.util.stream.v4, j$.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        tryAdvance((IntConsumer) obj);
        return false;
    }

    @Override // j$.util.Spliterator.OfInt
    public final boolean tryAdvance(IntConsumer intConsumer) {
        if (this.f29209c && a() && ((Spliterator.OfInt) this.f29207a).tryAdvance((IntConsumer) this)) {
            IntPredicate intPredicate = null;
            intPredicate.test(this.f29608e);
            throw null;
        }
        this.f29209c = false;
        return false;
    }

    @Override // j$.util.stream.A4, j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        if (this.f29208b.get()) {
            return null;
        }
        return (Spliterator.OfInt) super.trySplit();
    }
}
