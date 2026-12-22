package j$.util.stream;

import j$.util.Spliterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f29227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f29228b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Spliterator f29229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f29230d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f29231e;

    public abstract Spliterator a(Spliterator spliterator, long j10, long j11, long j12, long j13);

    public C3(Spliterator spliterator, long j10, long j11, long j12, long j13) {
        this.f29229c = spliterator;
        this.f29227a = j10;
        this.f29228b = j11;
        this.f29230d = j12;
        this.f29231e = j13;
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public final Spliterator m4913trySplit() {
        long j10 = this.f29231e;
        if (this.f29227a >= j10 || this.f29230d >= j10) {
            return null;
        }
        while (true) {
            Spliterator spliteratorTrySplit = this.f29229c.trySplit();
            if (spliteratorTrySplit == null) {
                return null;
            }
            long jEstimateSize = spliteratorTrySplit.estimateSize() + this.f29230d;
            long jMin = Math.min(jEstimateSize, this.f29228b);
            long j11 = this.f29227a;
            if (j11 >= jMin) {
                this.f29230d = jMin;
            } else {
                long j12 = this.f29228b;
                if (jMin >= j12) {
                    this.f29229c = spliteratorTrySplit;
                    this.f29231e = jMin;
                } else {
                    long j13 = this.f29230d;
                    if (j13 >= j11 && jEstimateSize <= j12) {
                        this.f29230d = jMin;
                        return spliteratorTrySplit;
                    }
                    this.f29230d = jMin;
                    return a(spliteratorTrySplit, j11, j12, j13, jMin);
                }
            }
        }
    }

    public final long estimateSize() {
        long j10 = this.f29231e;
        long j11 = this.f29227a;
        if (j11 < j10) {
            return j10 - Math.max(j11, this.f29230d);
        }
        return 0L;
    }

    public final int characteristics() {
        return this.f29229c.characteristics();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfPrimitive m4912trySplit() {
        return (Spliterator.OfPrimitive) m4913trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfInt m4910trySplit() {
        return (Spliterator.OfInt) m4913trySplit();
    }

    /* JADX INFO: renamed from: trySplit, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Spliterator.OfLong m4911trySplit() {
        return (Spliterator.OfLong) m4913trySplit();
    }

    public /* bridge */ /* synthetic */ Spliterator.OfDouble trySplit() {
        return (Spliterator.OfDouble) m4913trySplit();
    }
}
