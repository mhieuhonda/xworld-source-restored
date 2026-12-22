package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class B3 extends C3 implements Spliterator {
    @Override // j$.util.Spliterator
    public final /* synthetic */ Comparator getComparator() {
        return Spliterator.CC.$default$getComparator(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public B3(Spliterator spliterator, long j10, long j11) {
        super(spliterator, j10, j11, 0L, Math.min(spliterator.estimateSize(), j11));
    }

    @Override // j$.util.stream.C3
    public final Spliterator a(Spliterator spliterator, long j10, long j11, long j12, long j13) {
        return new B3(spliterator, j10, j11, j12, j13);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        long j10;
        Objects.requireNonNull(consumer);
        long j11 = this.f29231e;
        long j12 = this.f29227a;
        if (j12 >= j11) {
            return false;
        }
        while (true) {
            j10 = this.f29230d;
            if (j12 <= j10) {
                break;
            }
            this.f29229c.tryAdvance(new A3(0));
            this.f29230d++;
        }
        if (j10 >= this.f29231e) {
            return false;
        }
        this.f29230d = j10 + 1;
        return this.f29229c.tryAdvance(consumer);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        long j10 = this.f29231e;
        long j11 = this.f29227a;
        if (j11 >= j10) {
            return;
        }
        long j12 = this.f29230d;
        if (j12 >= j10) {
            return;
        }
        if (j12 >= j11 && this.f29229c.estimateSize() + j12 <= this.f29228b) {
            this.f29229c.forEachRemaining(consumer);
            this.f29230d = this.f29231e;
            return;
        }
        while (j11 > this.f29230d) {
            this.f29229c.tryAdvance(new A3(1));
            this.f29230d++;
        }
        while (this.f29230d < this.f29231e) {
            this.f29229c.tryAdvance(consumer);
            this.f29230d++;
        }
    }
}
