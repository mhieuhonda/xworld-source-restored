package j$.util;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.LongConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 implements Spliterator.OfLong {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f29186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29189d;

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.g(this, consumer);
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

    public l0(long[] jArr, int i10, int i11, int i12) {
        this.f29186a = jArr;
        this.f29187b = i10;
        this.f29188c = i11;
        this.f29189d = i12 | 16448;
    }

    @Override // j$.util.Spliterator
    public final Spliterator.OfLong trySplit() {
        int i10 = this.f29187b;
        int i11 = (this.f29188c + i10) >>> 1;
        if (i10 >= i11) {
            return null;
        }
        this.f29187b = i11;
        return new l0(this.f29186a, i10, i11, this.f29189d);
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(LongConsumer longConsumer) {
        int i10;
        longConsumer.getClass();
        long[] jArr = this.f29186a;
        int length = jArr.length;
        int i11 = this.f29188c;
        if (length < i11 || (i10 = this.f29187b) < 0) {
            return;
        }
        this.f29187b = i11;
        if (i10 < i11) {
            do {
                longConsumer.accept(jArr[i10]);
                i10++;
            } while (i10 < i11);
        }
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(LongConsumer longConsumer) {
        longConsumer.getClass();
        int i10 = this.f29187b;
        if (i10 < 0 || i10 >= this.f29188c) {
            return false;
        }
        this.f29187b = i10 + 1;
        longConsumer.accept(this.f29186a[i10]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29188c - this.f29187b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29189d;
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
