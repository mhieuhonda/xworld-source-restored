package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Supplier;

/* JADX INFO: renamed from: j$.util.stream.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1321r3 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f29579a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Supplier f29580b;

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        Spliterator.CC.$default$forEachRemaining(this, consumer);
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

    public C1321r3(long j10, Supplier supplier) {
        this.f29579a = j10;
        this.f29580b = supplier;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29579a;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 1024;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        consumer.accept(this.f29580b.get());
        return true;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        long j10 = this.f29579a;
        if (j10 == 0) {
            return null;
        }
        long j11 = j10 >>> 1;
        this.f29579a = j11;
        return new C1321r3(j11, this.f29580b);
    }
}
