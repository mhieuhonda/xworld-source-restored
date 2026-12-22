package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: renamed from: j$.util.stream.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1361z3 extends C3 implements Spliterator.OfPrimitive {
    public abstract Object b();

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

    public AbstractC1361z3(Spliterator.OfPrimitive ofPrimitive, long j10, long j11) {
        super(ofPrimitive, j10, j11, 0L, Math.min(ofPrimitive.estimateSize(), j11));
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(Object obj) {
        long j10;
        Objects.requireNonNull(obj);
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
            ((Spliterator.OfPrimitive) this.f29229c).tryAdvance(b());
            this.f29230d++;
        }
        if (j10 >= this.f29231e) {
            return false;
        }
        this.f29230d = j10 + 1;
        return ((Spliterator.OfPrimitive) this.f29229c).tryAdvance(obj);
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(Object obj) {
        Objects.requireNonNull(obj);
        long j10 = this.f29231e;
        long j11 = this.f29227a;
        if (j11 >= j10) {
            return;
        }
        long j12 = this.f29230d;
        if (j12 >= j10) {
            return;
        }
        if (j12 >= j11 && ((Spliterator.OfPrimitive) this.f29229c).estimateSize() + j12 <= this.f29228b) {
            ((Spliterator.OfPrimitive) this.f29229c).forEachRemaining(obj);
            this.f29230d = this.f29231e;
            return;
        }
        while (j11 > this.f29230d) {
            ((Spliterator.OfPrimitive) this.f29229c).tryAdvance(b());
            this.f29230d++;
        }
        while (this.f29230d < this.f29231e) {
            ((Spliterator.OfPrimitive) this.f29229c).tryAdvance(obj);
            this.f29230d++;
        }
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }
}
