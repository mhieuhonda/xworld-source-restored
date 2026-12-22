package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class S3 implements Spliterator.OfInt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29375a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29376b;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 17749;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.f(this, consumer);
    }

    @Override // j$.util.Spliterator
    public final Comparator getComparator() {
        return null;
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

    public S3(int i10, int i11) {
        this.f29375a = i10;
        this.f29376b = i11;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        int i10 = this.f29375a;
        if (i10 >= this.f29376b) {
            return false;
        }
        this.f29375a = i10 + 1;
        intConsumer.accept(i10);
        return true;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        Objects.requireNonNull(intConsumer);
        int i10 = this.f29376b;
        this.f29375a = i10;
        for (int i11 = this.f29375a; i11 < i10; i11++) {
            intConsumer.accept(i11);
        }
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return (((long) this.f29376b) - ((long) this.f29375a)) + ((long) 0);
    }

    @Override // j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        long jEstimateSize = estimateSize();
        if (jEstimateSize <= 1) {
            return null;
        }
        int i10 = this.f29375a;
        int i11 = ((int) (jEstimateSize / ((long) (jEstimateSize < 16777216 ? 2 : 8)))) + i10;
        this.f29375a = i11;
        return new S3(i10, i11);
    }
}
