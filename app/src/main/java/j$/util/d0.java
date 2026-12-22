package j$.util;

import j$.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class d0 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f29135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29138d;

    @Override // j$.util.Spliterator
    public final /* synthetic */ long getExactSizeIfKnown() {
        return Spliterator.CC.$default$getExactSizeIfKnown(this);
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ boolean hasCharacteristics(int i10) {
        return Spliterator.CC.$default$hasCharacteristics(this, i10);
    }

    public d0(Object[] objArr, int i10, int i11, int i12) {
        this.f29135a = objArr;
        this.f29136b = i10;
        this.f29137c = i11;
        this.f29138d = i12 | 16448;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i10 = this.f29136b;
        int i11 = (this.f29137c + i10) >>> 1;
        if (i10 >= i11) {
            return null;
        }
        this.f29136b = i11;
        return new d0(this.f29135a, i10, i11, this.f29138d);
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        int i10;
        consumer.getClass();
        Object[] objArr = this.f29135a;
        int length = objArr.length;
        int i11 = this.f29137c;
        if (length < i11 || (i10 = this.f29136b) < 0) {
            return;
        }
        this.f29136b = i11;
        if (i10 < i11) {
            do {
                consumer.accept(objArr[i10]);
                i10++;
            } while (i10 < i11);
        }
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int i10 = this.f29136b;
        if (i10 < 0 || i10 >= this.f29137c) {
            return false;
        }
        this.f29136b = i10 + 1;
        consumer.accept(this.f29135a[i10]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29137c - this.f29136b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29138d;
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
