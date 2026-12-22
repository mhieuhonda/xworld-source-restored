package j$.util.stream;

import j$.util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.concurrent.ForkJoinPool;

/* JADX INFO: renamed from: j$.util.stream.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1248d extends CountedCompleter {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f29444g = ForkJoinPool.getCommonPoolParallelism() << 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1354y1 f29445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spliterator f29446b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f29447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AbstractC1248d f29448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC1248d f29449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f29450f;

    public abstract Object a();

    public abstract AbstractC1248d c(Spliterator spliterator);

    public AbstractC1248d(AbstractC1354y1 abstractC1354y1, Spliterator spliterator) {
        super(null);
        this.f29445a = abstractC1354y1;
        this.f29446b = spliterator;
        this.f29447c = 0L;
    }

    public AbstractC1248d(AbstractC1248d abstractC1248d, Spliterator spliterator) {
        super(abstractC1248d);
        this.f29446b = spliterator;
        this.f29445a = abstractC1248d.f29445a;
        this.f29447c = abstractC1248d.f29447c;
    }

    public static long e(long j10) {
        long j11 = j10 / ((long) f29444g);
        if (j11 > 0) {
            return j11;
        }
        return 1L;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public Object getRawResult() {
        return this.f29450f;
    }

    @Override // java.util.concurrent.CountedCompleter, java.util.concurrent.ForkJoinTask
    public final void setRawResult(Object obj) {
        if (obj != null) {
            throw new IllegalStateException();
        }
    }

    public void d(Object obj) {
        this.f29450f = obj;
    }

    public final boolean b() {
        return ((AbstractC1248d) getCompleter()) == null;
    }

    @Override // java.util.concurrent.CountedCompleter
    public void compute() {
        Spliterator spliteratorTrySplit;
        Spliterator spliterator = this.f29446b;
        long jEstimateSize = spliterator.estimateSize();
        long jE = this.f29447c;
        if (jE == 0) {
            jE = e(jEstimateSize);
            this.f29447c = jE;
        }
        boolean z10 = false;
        AbstractC1248d abstractC1248d = this;
        while (jEstimateSize > jE && (spliteratorTrySplit = spliterator.trySplit()) != null) {
            AbstractC1248d abstractC1248dC = abstractC1248d.c(spliteratorTrySplit);
            abstractC1248d.f29448d = abstractC1248dC;
            AbstractC1248d abstractC1248dC2 = abstractC1248d.c(spliterator);
            abstractC1248d.f29449e = abstractC1248dC2;
            abstractC1248d.setPendingCount(1);
            if (z10) {
                spliterator = spliteratorTrySplit;
                abstractC1248d = abstractC1248dC;
                abstractC1248dC = abstractC1248dC2;
            } else {
                abstractC1248d = abstractC1248dC2;
            }
            z10 = !z10;
            abstractC1248dC.fork();
            jEstimateSize = spliterator.estimateSize();
        }
        abstractC1248d.d(abstractC1248d.a());
        abstractC1248d.tryComplete();
    }

    @Override // java.util.concurrent.CountedCompleter
    public void onCompletion(CountedCompleter countedCompleter) {
        this.f29446b = null;
        this.f29449e = null;
        this.f29448d = null;
    }
}
