package j$.util.stream;

import java.util.concurrent.CountedCompleter;

/* JADX INFO: renamed from: j$.util.stream.x1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1349x1 extends CountedCompleter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F0 f29614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f29615b;

    public abstract void a();

    public abstract AbstractC1349x1 b(int i10, int i11);

    public AbstractC1349x1(F0 f02) {
        this.f29614a = f02;
        this.f29615b = 0;
    }

    public AbstractC1349x1(AbstractC1349x1 abstractC1349x1, F0 f02, int i10) {
        super(abstractC1349x1);
        this.f29614a = f02;
        this.f29615b = i10;
    }

    @Override // java.util.concurrent.CountedCompleter
    public final void compute() {
        AbstractC1349x1 abstractC1349x1B = this;
        while (abstractC1349x1B.f29614a.o() != 0) {
            abstractC1349x1B.setPendingCount(abstractC1349x1B.f29614a.o() - 1);
            int i10 = 0;
            int iCount = 0;
            while (i10 < abstractC1349x1B.f29614a.o() - 1) {
                AbstractC1349x1 abstractC1349x1B2 = abstractC1349x1B.b(i10, abstractC1349x1B.f29615b + iCount);
                iCount = (int) (abstractC1349x1B2.f29614a.count() + ((long) iCount));
                abstractC1349x1B2.fork();
                i10++;
            }
            abstractC1349x1B = abstractC1349x1B.b(i10, abstractC1349x1B.f29615b + iCount);
        }
        abstractC1349x1B.a();
        abstractC1349x1B.propagateCompletion();
    }
}
