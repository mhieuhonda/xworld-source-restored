package j$.util;

import j$.util.Spliterator;
import java.util.Iterator;
import java.util.function.Consumer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public final class Spliterators {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i0 f29020a = new i0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g0 f29021b = new g0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h0 f29022c = new h0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f29023d = new f0();

    public static <T> Spliterator<T> emptySpliterator() {
        return f29020a;
    }

    public static <T> Spliterator<T> spliterator(Object[] objArr, int i10) {
        Object[] objArr2 = (Object[]) Objects.requireNonNull(objArr);
        return new d0(objArr2, 0, objArr2.length, i10);
    }

    public static <T> Spliterator<T> spliterator(Object[] objArr, int i10, int i11, int i12) {
        a(((Object[]) Objects.requireNonNull(objArr)).length, i10, i11);
        return new d0(objArr, i10, i11, i12);
    }

    public static Spliterator.OfInt spliterator(int[] iArr, int i10, int i11, int i12) {
        a(((int[]) Objects.requireNonNull(iArr)).length, i10, i11);
        return new j0(iArr, i10, i11, i12);
    }

    public static Spliterator.OfLong spliterator(long[] jArr, int i10, int i11, int i12) {
        a(((long[]) Objects.requireNonNull(jArr)).length, i10, i11);
        return new l0(jArr, i10, i11, i12);
    }

    public static Spliterator.OfDouble spliterator(double[] dArr, int i10, int i11, int i12) {
        a(((double[]) Objects.requireNonNull(dArr)).length, i10, i11);
        return new e0(dArr, i10, i11, i12);
    }

    public static void a(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i11 < 0) {
                throw new ArrayIndexOutOfBoundsException(i11);
            }
            if (i12 > i10) {
                throw new ArrayIndexOutOfBoundsException(i12);
            }
            return;
        }
        throw new ArrayIndexOutOfBoundsException("origin(" + i11 + ") > fence(" + i12 + ")");
    }

    public static <T> Spliterator<T> spliterator(java.util.Collection<? extends T> collection, int i10) {
        return new k0((java.util.Collection) Objects.requireNonNull(collection), i10);
    }

    public static <T> Spliterator<T> spliterator(Iterator<? extends T> it, long j10, int i10) {
        return new k0((Iterator) Objects.requireNonNull(it), j10, i10);
    }

    public static <T> Spliterator<T> spliteratorUnknownSize(Iterator<? extends T> it, int i10) {
        return new k0((Iterator) Objects.requireNonNull(it), i10);
    }

    public static <T> Iterator<T> iterator(Spliterator<? extends T> spliterator) {
        Objects.requireNonNull(spliterator);
        return new Y(spliterator);
    }

    public static PrimitiveIterator$OfInt iterator(Spliterator.OfInt ofInt) {
        Objects.requireNonNull(ofInt);
        return new Z(ofInt);
    }

    public static PrimitiveIterator$OfLong iterator(Spliterator.OfLong ofLong) {
        Objects.requireNonNull(ofLong);
        return new a0(ofLong);
    }

    public static PrimitiveIterator$OfDouble iterator(Spliterator.OfDouble ofDouble) {
        Objects.requireNonNull(ofDouble);
        return new b0(ofDouble);
    }

    public static abstract class AbstractSpliterator<T> implements Spliterator<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f29024a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f29025b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f29026c;

        @Override // j$.util.Spliterator
        public /* synthetic */ void forEachRemaining(Consumer consumer) {
            Spliterator.CC.$default$forEachRemaining(this, consumer);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ java.util.Comparator getComparator() {
            return Spliterator.CC.$default$getComparator(this);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ long getExactSizeIfKnown() {
            return Spliterator.CC.$default$getExactSizeIfKnown(this);
        }

        @Override // j$.util.Spliterator
        public /* synthetic */ boolean hasCharacteristics(int i10) {
            return Spliterator.CC.$default$hasCharacteristics(this, i10);
        }

        public AbstractSpliterator(long j10, int i10) {
            this.f29025b = j10;
            this.f29024a = (i10 & 64) != 0 ? i10 | 16384 : i10;
        }

        @Override // j$.util.Spliterator
        public final Spliterator trySplit() {
            c0 c0Var = new c0();
            long j10 = this.f29025b;
            if (j10 <= 1 || !tryAdvance(c0Var)) {
                return null;
            }
            int i10 = this.f29026c + 1024;
            if (i10 > j10) {
                i10 = (int) j10;
            }
            if (i10 > 33554432) {
                i10 = 33554432;
            }
            Object[] objArr = new Object[i10];
            int i11 = 0;
            do {
                objArr[i11] = c0Var.f29055a;
                i11++;
                if (i11 >= i10) {
                    break;
                }
            } while (tryAdvance(c0Var));
            this.f29026c = i11;
            long j11 = this.f29025b;
            if (j11 != LongCompanionObject.MAX_VALUE) {
                this.f29025b = j11 - ((long) i11);
            }
            return new d0(objArr, 0, i11, this.f29024a);
        }

        @Override // j$.util.Spliterator
        public final long estimateSize() {
            return this.f29025b;
        }

        @Override // j$.util.Spliterator
        public final int characteristics() {
            return this.f29024a;
        }
    }
}
