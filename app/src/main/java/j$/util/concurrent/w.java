package j$.util.concurrent;

import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class w implements Spliterator.OfLong {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f29130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29131d;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17728;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.g(this, consumer);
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
        return j$.com.android.tools.r8.a.v(this, consumer);
    }

    public w(long j10, long j11, long j12, long j13) {
        this.f29128a = j10;
        this.f29129b = j11;
        this.f29130c = j12;
        this.f29131d = j13;
    }

    @Override // j$.util.Spliterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final w trySplit() {
        long j10 = this.f29128a;
        long j11 = (this.f29129b + j10) >>> 1;
        if (j11 <= j10) {
            return null;
        }
        this.f29128a = j11;
        return new w(j10, j11, this.f29130c, this.f29131d);
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29129b - this.f29128a;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j10 = this.f29128a;
        if (j10 >= this.f29129b) {
            return false;
        }
        longConsumer.accept(ThreadLocalRandom.current().c(this.f29130c, this.f29131d));
        this.f29128a = j10 + 1;
        return true;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        longConsumer.getClass();
        long j10 = this.f29128a;
        long j11 = this.f29129b;
        if (j10 < j11) {
            this.f29128a = j11;
            ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
            do {
                longConsumer.accept(threadLocalRandomCurrent.c(this.f29130c, this.f29131d));
                j10++;
            } while (j10 < j11);
        }
    }
}
