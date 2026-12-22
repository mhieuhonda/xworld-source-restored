package j$.util.stream;

import j$.util.Objects;
import j$.util.Spliterator;
import j$.util.function.Consumer$CC;
import java.util.Comparator;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final class H3 extends J3 implements Spliterator, Consumer {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f29274f;

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$CC.$default$andThen(this, consumer);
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

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f29274f = obj;
    }

    @Override // j$.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        Objects.requireNonNull(consumer);
        while (e() != I3.NO_MORE && this.f29293a.tryAdvance(this)) {
            if (a(1L) == 1) {
                consumer.accept(this.f29274f);
                this.f29274f = null;
                return true;
            }
        }
        return false;
    }

    @Override // j$.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        Objects.requireNonNull(consumer);
        C1297m3 c1297m3 = null;
        while (true) {
            I3 i3E = e();
            if (i3E == I3.NO_MORE) {
                return;
            }
            I3 i32 = I3.MAYBE_MORE;
            Spliterator spliterator = this.f29293a;
            if (i3E == i32) {
                int i10 = this.f29295c;
                if (c1297m3 == null) {
                    c1297m3 = new C1297m3(i10);
                } else {
                    c1297m3.f29544a = 0;
                }
                long j10 = 0;
                while (spliterator.tryAdvance(c1297m3)) {
                    j10++;
                    if (j10 >= i10) {
                        break;
                    }
                }
                if (j10 == 0) {
                    return;
                }
                long jA = a(j10);
                for (int i11 = 0; i11 < jA; i11++) {
                    consumer.accept(c1297m3.f29537b[i11]);
                }
            } else {
                spliterator.forEachRemaining(consumer);
                return;
            }
        }
    }

    @Override // j$.util.stream.J3
    public final Spliterator b(Spliterator spliterator) {
        return new H3(spliterator, this);
    }
}
