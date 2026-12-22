package j$.util.stream;

import j$.util.Spliterator;
import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;

/* JADX INFO: renamed from: j$.util.stream.i1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1275i1 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public F0 f29506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Spliterator f29508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Spliterator f29509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Deque f29510e;

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 64;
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

    public AbstractC1275i1(F0 f02) {
        this.f29506a = f02;
    }

    public final Deque b() {
        ArrayDeque arrayDeque = new ArrayDeque(8);
        int iO = this.f29506a.o();
        while (true) {
            iO--;
            if (iO < this.f29507b) {
                return arrayDeque;
            }
            arrayDeque.addFirst(this.f29506a.a(iO));
        }
    }

    public static F0 a(Deque deque) {
        while (true) {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            F0 f02 = (F0) arrayDeque.pollFirst();
            if (f02 == null) {
                return null;
            }
            if (f02.o() != 0) {
                for (int iO = f02.o() - 1; iO >= 0; iO--) {
                    arrayDeque.addFirst(f02.a(iO));
                }
            } else if (f02.count() > 0) {
                return f02;
            }
        }
    }

    public final boolean c() {
        if (this.f29506a == null) {
            return false;
        }
        if (this.f29509d != null) {
            return true;
        }
        Spliterator spliterator = this.f29508c;
        if (spliterator == null) {
            Deque dequeB = b();
            this.f29510e = dequeB;
            F0 f0A = a(dequeB);
            if (f0A != null) {
                this.f29509d = f0A.spliterator();
                return true;
            }
            this.f29506a = null;
            return false;
        }
        this.f29509d = spliterator;
        return true;
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        F0 f02 = this.f29506a;
        if (f02 == null || this.f29509d != null) {
            return null;
        }
        Spliterator spliterator = this.f29508c;
        if (spliterator != null) {
            return spliterator.trySplit();
        }
        if (this.f29507b < f02.o() - 1) {
            F0 f03 = this.f29506a;
            int i10 = this.f29507b;
            this.f29507b = i10 + 1;
            return f03.a(i10).spliterator();
        }
        F0 f0A = this.f29506a.a(this.f29507b);
        this.f29506a = f0A;
        if (f0A.o() == 0) {
            Spliterator spliterator2 = this.f29506a.spliterator();
            this.f29508c = spliterator2;
            return spliterator2.trySplit();
        }
        F0 f04 = this.f29506a;
        this.f29507b = 1;
        return f04.a(0).spliterator();
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        long jCount = 0;
        if (this.f29506a == null) {
            return 0L;
        }
        Spliterator spliterator = this.f29508c;
        if (spliterator != null) {
            return spliterator.estimateSize();
        }
        for (int i10 = this.f29507b; i10 < this.f29506a.o(); i10++) {
            jCount += this.f29506a.a(i10).count();
        }
        return jCount;
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfPrimitive trySplit() {
        return (Spliterator.OfPrimitive) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return (Spliterator.OfLong) trySplit();
    }

    @Override // j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
        return (Spliterator.OfDouble) trySplit();
    }
}
