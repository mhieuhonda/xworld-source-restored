package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public abstract class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spliterator f29293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f29296d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AtomicLong f29297e;

    public abstract Spliterator b(Spliterator spliterator);

    public J3(Spliterator spliterator, long j10, long j11) {
        this.f29293a = spliterator;
        this.f29294b = j11 < 0;
        this.f29296d = j11 >= 0 ? j11 : 0L;
        this.f29295c = 128;
        this.f29297e = new AtomicLong(j11 >= 0 ? j10 + j11 : j10);
    }

    public J3(Spliterator spliterator, J3 j32) {
        this.f29293a = spliterator;
        this.f29294b = j32.f29294b;
        this.f29297e = j32.f29297e;
        this.f29296d = j32.f29296d;
        this.f29295c = j32.f29295c;
    }

    public final long a(long j10) {
        long j11;
        boolean z10;
        long jMin;
        do {
            j11 = this.f29297e.get();
            z10 = this.f29294b;
            if (j11 != 0) {
                jMin = Math.min(j11, j10);
                if (jMin <= 0) {
                    break;
                }
            } else {
                if (z10) {
                    return j10;
                }
                return 0L;
            }
        } while (!this.f29297e.compareAndSet(j11, j11 - jMin));
        if (z10) {
            return Math.max(j10 - jMin, 0L);
        }
        long j12 = this.f29296d;
        return j11 > j12 ? Math.max(jMin - (j11 - j12), 0L) : jMin;
    }

    public final I3 e() {
        if (this.f29297e.get() > 0) {
            return I3.MAYBE_MORE;
        }
        return this.f29294b ? I3.UNLIMITED : I3.NO_MORE;
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m4917trySplit() {
        Spliterator spliteratorTrySplit;
        if (this.f29297e.get() == 0 || (spliteratorTrySplit = this.f29293a.trySplit()) == null) {
            return null;
        }
        return b(spliteratorTrySplit);
    }

    public final long estimateSize() {
        return this.f29293a.estimateSize();
    }

    public final int characteristics() {
        return this.f29293a.characteristics() & (-16465);
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfPrimitive m4916trySplit() {
        return (Spliterator.OfPrimitive) m4917trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfInt m4914trySplit() {
        return (Spliterator.OfInt) m4917trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfLong m4915trySplit() {
        return (Spliterator.OfLong) m4917trySplit();
    }

    public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
        return (Spliterator.OfDouble) m4917trySplit();
    }
}
