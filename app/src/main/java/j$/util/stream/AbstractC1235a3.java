package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import java.util.Comparator;
import java.util.function.DoubleConsumer;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;

/* JADX INFO: renamed from: j$.util.stream.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1235a3 implements Spliterator.OfPrimitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29424c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29425d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f29426e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AbstractC1241b3 f29427f;

    public abstract void a(int i10, Object obj, Object obj2);

    public abstract Spliterator.OfPrimitive b(Object obj, int i10, int i11);

    public abstract Spliterator.OfPrimitive c(int i10, int i11, int i12, int i13);

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return 16464;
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

    public AbstractC1235a3(AbstractC1241b3 abstractC1241b3, int i10, int i11, int i12, int i13) {
        this.f29427f = abstractC1241b3;
        this.f29422a = i10;
        this.f29423b = i11;
        this.f29424c = i12;
        this.f29425d = i13;
        Object[] objArr = abstractC1241b3.f29435f;
        this.f29426e = objArr == null ? abstractC1241b3.f29434e : objArr[i10];
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        int i10 = this.f29422a;
        int i11 = this.f29425d;
        int i12 = this.f29423b;
        if (i10 == i12) {
            return ((long) i11) - ((long) this.f29424c);
        }
        long[] jArr = this.f29427f.f29439d;
        return ((jArr[i12] + ((long) i11)) - jArr[i10]) - ((long) this.f29424c);
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(Object obj) {
        Objects.requireNonNull(obj);
        int i10 = this.f29422a;
        int i11 = this.f29423b;
        if (i10 >= i11 && (i10 != i11 || this.f29424c >= this.f29425d)) {
            return false;
        }
        Object obj2 = this.f29426e;
        int i12 = this.f29424c;
        this.f29424c = i12 + 1;
        a(i12, obj2, obj);
        int i13 = this.f29424c;
        Object obj3 = this.f29426e;
        AbstractC1241b3 abstractC1241b3 = this.f29427f;
        if (i13 == abstractC1241b3.q(obj3)) {
            this.f29424c = 0;
            int i14 = this.f29422a + 1;
            this.f29422a = i14;
            Object[] objArr = abstractC1241b3.f29435f;
            if (objArr != null && i14 <= i11) {
                this.f29426e = objArr[i14];
            }
        }
        return true;
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(Object obj) {
        AbstractC1241b3 abstractC1241b3;
        Objects.requireNonNull(obj);
        int i10 = this.f29422a;
        int i11 = this.f29425d;
        int i12 = this.f29423b;
        if (i10 < i12 || (i10 == i12 && this.f29424c < i11)) {
            int i13 = this.f29424c;
            while (true) {
                abstractC1241b3 = this.f29427f;
                if (i10 >= i12) {
                    break;
                }
                Object obj2 = abstractC1241b3.f29435f[i10];
                abstractC1241b3.p(obj2, i13, abstractC1241b3.q(obj2), obj);
                i10++;
                i13 = 0;
            }
            abstractC1241b3.p(this.f29422a == i12 ? this.f29426e : abstractC1241b3.f29435f[i12], i13, i11, obj);
            this.f29422a = i12;
            this.f29424c = i11;
        }
    }

    @Override // j$.util.Spliterator
    public final Spliterator.OfPrimitive trySplit() {
        int i10 = this.f29422a;
        int i11 = this.f29423b;
        if (i10 < i11) {
            int i12 = i11 - 1;
            int i13 = this.f29424c;
            AbstractC1241b3 abstractC1241b3 = this.f29427f;
            Spliterator.OfPrimitive ofPrimitiveC = c(i10, i12, i13, abstractC1241b3.q(abstractC1241b3.f29435f[i12]));
            this.f29422a = i11;
            this.f29424c = 0;
            this.f29426e = abstractC1241b3.f29435f[i11];
            return ofPrimitiveC;
        }
        if (i10 != i11) {
            return null;
        }
        int i14 = this.f29424c;
        int i15 = (this.f29425d - i14) / 2;
        if (i15 == 0) {
            return null;
        }
        Spliterator.OfPrimitive ofPrimitiveB = b(this.f29426e, i14, i15);
        this.f29424c += i15;
        return ofPrimitiveB;
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(IntConsumer intConsumer) {
        forEachRemaining((Object) intConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(IntConsumer intConsumer) {
        return tryAdvance((Object) intConsumer);
    }

    @Override // j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfInt trySplit() {
        return (Spliterator.OfInt) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(LongConsumer longConsumer) {
        forEachRemaining((Object) longConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(LongConsumer longConsumer) {
        return tryAdvance((Object) longConsumer);
    }

    @Override // j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfLong trySplit() {
        return (Spliterator.OfLong) trySplit();
    }

    public /* bridge */ /* synthetic */ void forEachRemaining(DoubleConsumer doubleConsumer) {
        forEachRemaining((Object) doubleConsumer);
    }

    public /* bridge */ /* synthetic */ boolean tryAdvance(DoubleConsumer doubleConsumer) {
        return tryAdvance((Object) doubleConsumer);
    }

    @Override // j$.util.Spliterator.OfPrimitive, j$.util.Spliterator
    public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
        return (Spliterator.OfDouble) trySplit();
    }
}
