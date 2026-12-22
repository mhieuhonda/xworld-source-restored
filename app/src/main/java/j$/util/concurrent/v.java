package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements Spliterator.OfInt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29126c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29127d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.f(this, consumer);
    }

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

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean tryAdvance(Consumer consumer) {
        return j$.com.android.tools.r8.a.u(this, consumer);
    }

    public v(long j10, long j11, int i10, int i11) {
        this.f29124a = j10;
        this.f29125b = j11;
        this.f29126c = i10;
        this.f29127d = i11;
    }

    @Override // j$.util.Spliterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final v trySplit() {
        long j10 = this.f29124a;
        long j11 = (this.f29125b + j10) >>> 1;
        if (j11 <= j10) {
            return null;
        }
        this.f29124a = j11;
        return new v(j10, j11, this.f29126c, this.f29127d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29125b - this.f29124a;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j10 = this.f29124a;
        if (j10 >= this.f29125b) {
            return false;
        }
        intConsumer.accept(ThreadLocalRandom.current().b(this.f29126c, this.f29127d));
        this.f29124a = j10 + 1;
        return true;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        intConsumer.getClass();
        long j10 = this.f29124a;
        long j11 = this.f29125b;
        if (j10 < j11) {
            this.f29124a = j11;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                intConsumer.accept(threadLocalRandomCurrent.b(this.f29126c, this.f29127d));
                j10++;
            } while (j10 < j11);
        }
    }
}
