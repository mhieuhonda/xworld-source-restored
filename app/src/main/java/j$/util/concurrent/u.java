package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class u implements Spliterator.OfDouble {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f29122c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f29123d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.e(this, consumer);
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
        return j$.com.android.tools.r8.a.t(this, consumer);
    }

    public u(long j10, long j11, double d10, double d11) {
        this.f29120a = j10;
        this.f29121b = j11;
        this.f29122c = d10;
        this.f29123d = d11;
    }

    @Override // j$.util.Spliterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final u trySplit() {
        long j10 = this.f29120a;
        long j11 = (this.f29121b + j10) >>> 1;
        if (j11 <= j10) {
            return null;
        }
        this.f29120a = j11;
        return new u(j10, j11, this.f29122c, this.f29123d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29121b - this.f29120a;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j10 = this.f29120a;
        if (j10 >= this.f29121b) {
            return false;
        }
        doubleConsumer.accept(ThreadLocalRandom.current().a(this.f29122c, this.f29123d));
        this.f29120a = j10 + 1;
        return true;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        long j10 = this.f29120a;
        long j11 = this.f29121b;
        if (j10 < j11) {
            this.f29120a = j11;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                doubleConsumer.accept(threadLocalRandomCurrent.a(this.f29122c, this.f29123d));
                j10++;
            } while (j10 < j11);
        }
    }
}
