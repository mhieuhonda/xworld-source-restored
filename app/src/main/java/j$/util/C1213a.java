package j$.util;

import j$.util.Spliterator;
import java.util.ConcurrentModificationException;
import java.util.function.Consumer;

/* JADX INFO: renamed from: j$.util.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1213a implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List f29044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29046c;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 16464;
    }

    @Override // j$.util.Spliterator
    public final /* synthetic */ java.util.Comparator getComparator() {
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

    public C1213a(java.util.List list) {
        this.f29044a = list;
        this.f29045b = 0;
        this.f29046c = -1;
    }

    public C1213a(C1213a c1213a, int i10, int i11) {
        this.f29044a = c1213a.f29044a;
        this.f29045b = i10;
        this.f29046c = i11;
    }

    public final int a() {
        java.util.List list = this.f29044a;
        int i10 = this.f29046c;
        if (i10 >= 0) {
            return i10;
        }
        int size = list.size();
        this.f29046c = size;
        return size;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int iA = a();
        int i10 = this.f29045b;
        int i11 = (iA + i10) >>> 1;
        if (i10 >= i11) {
            return null;
        }
        this.f29045b = i11;
        return new C1213a(this, i10, i11);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        consumer.getClass();
        int iA = a();
        int i10 = this.f29045b;
        if (i10 >= iA) {
            return false;
        }
        this.f29045b = i10 + 1;
        try {
            consumer.accept(this.f29044a.get(i10));
            return true;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        java.util.List list = this.f29044a;
        int iA = a();
        this.f29045b = iA;
        for (int i10 = this.f29045b; i10 < iA; i10++) {
            try {
                consumer.accept(list.get(i10));
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return a() - this.f29045b;
    }
}
