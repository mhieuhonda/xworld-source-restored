package j$.util.stream;

import j$.util.Spliterator;
import java.util.function.LongConsumer;
import java.util.function.LongPredicate;

/* JADX INFO: loaded from: classes2.dex */
public final class x4 extends y4 {
    @Override // j$.util.stream.A4
    public final Spliterator b(Spliterator spliterator) {
        return new x4((Spliterator.OfLong) spliterator, this);
    }

    @Override // j$.util.stream.y4, j$.util.Spliterator.OfPrimitive
    public final /* bridge */ /* synthetic */ boolean tryAdvance(Object obj) {
        tryAdvance((LongConsumer) obj);
        return false;
    }

    @Override // j$.util.Spliterator.OfLong
    public final boolean tryAdvance(LongConsumer longConsumer) {
        if (this.f29209c && a() && ((Spliterator.OfLong) this.f29207a).tryAdvance((LongConsumer) this)) {
            LongPredicate longPredicate = null;
            longPredicate.test(this.f29629e);
            throw null;
        }
        this.f29209c = false;
        return false;
    }

    @Override // j$.util.stream.A4, j$.util.Spliterator
    public final Spliterator.OfLong trySplit() {
        if (this.f29208b.get()) {
            return null;
        }
        return (Spliterator.OfLong) super.trySplit();
    }
}
