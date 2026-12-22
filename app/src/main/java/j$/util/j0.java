package j$.util;

import j$.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements Spliterator.OfInt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f29177a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29178b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29179c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f29180d;

    @Override // j$.util.Spliterator
    public final /* synthetic */ void forEachRemaining(Consumer consumer) {
        j$.com.android.tools.r8.a.f(this, consumer);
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

    public j0(int[] iArr, int i10, int i11, int i12) {
        this.f29177a = iArr;
        this.f29178b = i10;
        this.f29179c = i11;
        this.f29180d = i12 | 16448;
    }

    @Override // j$.util.Spliterator
    public final Spliterator.OfInt trySplit() {
        int i10 = this.f29178b;
        int i11 = (this.f29179c + i10) >>> 1;
        if (i10 >= i11) {
            return null;
        }
        this.f29178b = i11;
        return new j0(this.f29177a, i10, i11, this.f29180d);
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final void forEachRemaining(IntConsumer intConsumer) {
        int i10;
        intConsumer.getClass();
        int[] iArr = this.f29177a;
        int length = iArr.length;
        int i11 = this.f29179c;
        if (length < i11 || (i10 = this.f29178b) < 0) {
            return;
        }
        this.f29178b = i11;
        if (i10 < i11) {
            do {
                intConsumer.accept(iArr[i10]);
                i10++;
            } while (i10 < i11);
        }
    }

    @Override // j$.util.Spliterator.OfPrimitive
    public final boolean tryAdvance(IntConsumer intConsumer) {
        intConsumer.getClass();
        int i10 = this.f29178b;
        if (i10 < 0 || i10 >= this.f29179c) {
            return false;
        }
        this.f29178b = i10 + 1;
        intConsumer.accept(this.f29177a[i10]);
        return true;
    }

    @Override // j$.util.Spliterator
    public final long estimateSize() {
        return this.f29179c - this.f29178b;
    }

    @Override // j$.util.Spliterator
    public final int characteristics() {
        return this.f29180d;
    }

    @Override // j$.util.Spliterator
    public final java.util.Comparator getComparator() {
        if (Spliterator.CC.$default$hasCharacteristics(this, 4)) {
            return null;
        }
        throw new IllegalStateException();
    }
}
