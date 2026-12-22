package j$.util;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.DoubleConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 implements Spliterator.OfDouble {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double[] f29140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29143d;

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.e(this, consumer);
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

    public e0(double[] dArr, int i10, int i11, int i12) {
        this.f29140a = dArr;
        this.f29141b = i10;
        this.f29142c = i11;
        this.f29143d = i12 | 16448;
    }

    @Override // j$.util.Spliterator
    public final Spliterator.OfDouble trySplit() {
        int i10 = this.f29141b;
        int i11 = (this.f29142c + i10) >>> 1;
        if (i10 >= i11) {
            return null;
        }
        this.f29141b = i11;
        return new e0(this.f29140a, i10, i11, this.f29143d);
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(DoubleConsumer doubleConsumer) {
        int i10;
        doubleConsumer.getClass();
        double[] dArr = this.f29140a;
        int length = dArr.length;
        int i11 = this.f29142c;
        if (length < i11 || (i10 = this.f29141b) < 0) {
            return;
        }
        this.f29141b = i11;
        if (i10 < i11) {
            do {
                doubleConsumer.accept(dArr[i10]);
                i10++;
            } while (i10 < i11);
        }
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(DoubleConsumer doubleConsumer) {
        doubleConsumer.getClass();
        int i10 = this.f29141b;
        if (i10 < 0 || i10 >= this.f29142c) {
            return false;
        }
        this.f29141b = i10 + 1;
        doubleConsumer.accept(this.f29140a[i10]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29142c - this.f29141b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29143d;
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
