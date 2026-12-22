package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.Spliterators;
import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class T2 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f29384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C1247c3 f29385f;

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

    public T2(C1247c3 c1247c3, int i10, int i11, int i12, int i13) {
        this.f29385f = c1247c3;
        this.f29380a = i10;
        this.f29381b = i11;
        this.f29382c = i12;
        this.f29383d = i13;
        Object[][] objArr = c1247c3.f29443f;
        this.f29384e = objArr == null ? c1247c3.f29442e : objArr[i10];
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        int i10 = this.f29380a;
        int i11 = this.f29383d;
        int i12 = this.f29381b;
        if (i10 == i12) {
            return ((long) i11) - ((long) this.f29382c);
        }
        long[] jArr = this.f29385f.f29439d;
        return ((jArr[i12] + ((long) i11)) - jArr[i10]) - ((long) this.f29382c);
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        int i10 = this.f29380a;
        int i11 = this.f29381b;
        if (i10 >= i11 && (i10 != i11 || this.f29382c >= this.f29383d)) {
            return false;
        }
        Object[] objArr = this.f29384e;
        int i12 = this.f29382c;
        this.f29382c = i12 + 1;
        consumer.accept(objArr[i12]);
        if (this.f29382c == this.f29384e.length) {
            this.f29382c = 0;
            int i13 = this.f29380a + 1;
            this.f29380a = i13;
            Object[][] objArr2 = this.f29385f.f29443f;
            if (objArr2 != null && i13 <= i11) {
                this.f29384e = objArr2[i13];
            }
        }
        return true;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        C1247c3 c1247c3;
        Objects.requireNonNull(consumer);
        int i10 = this.f29380a;
        int i11 = this.f29383d;
        int i12 = this.f29381b;
        if (i10 < i12 || (i10 == i12 && this.f29382c < i11)) {
            int i13 = this.f29382c;
            while (true) {
                c1247c3 = this.f29385f;
                if (i10 >= i12) {
                    break;
                }
                Object[] objArr = c1247c3.f29443f[i10];
                while (i13 < objArr.length) {
                    consumer.accept(objArr[i13]);
                    i13++;
                }
                i10++;
                i13 = 0;
            }
            Object[] objArr2 = this.f29380a == i12 ? this.f29384e : c1247c3.f29443f[i12];
            while (i13 < i11) {
                consumer.accept(objArr2[i13]);
                i13++;
            }
            this.f29380a = i12;
            this.f29382c = i11;
        }
    }

    @Override // j$.util.Spliterator
    public final Spliterator trySplit() {
        int i10 = this.f29380a;
        int i11 = this.f29381b;
        if (i10 < i11) {
            int i12 = this.f29382c;
            C1247c3 c1247c3 = this.f29385f;
            T2 t22 = new T2(c1247c3, i10, i11 - 1, i12, c1247c3.f29443f[i11 - 1].length);
            this.f29380a = i11;
            this.f29382c = 0;
            this.f29384e = this.f29385f.f29443f[i11];
            return t22;
        }
        if (i10 != i11) {
            return null;
        }
        int i13 = this.f29382c;
        int i14 = (this.f29383d - i13) / 2;
        if (i14 == 0) {
            return null;
        }
        Spliterator spliterator = Spliterators.spliterator(this.f29384e, i13, i13 + i14, 1040);
        this.f29382c += i14;
        return spliterator;
    }
}
