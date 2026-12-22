package j$.util.stream;

import j$.util.Spliterator;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class C2 {
    public static long c(long j10, long j11) {
        long j12 = j11 >= 0 ? j10 + j11 : Long.MAX_VALUE;
        return j12 >= 0 ? j12 : LongCompanionObject.MAX_VALUE;
    }

    public static long a(long j10, long j11, long j12) {
        if (j10 >= 0) {
            return Math.max(-1L, Math.min(j10 - j11, j12));
        }
        return -1L;
    }

    public static Spliterator b(EnumC1267g3 enumC1267g3, Spliterator spliterator, long j10, long j11) {
        long jC = c(j10, j11);
        int i10 = A2.f29205a[enumC1267g3.ordinal()];
        if (i10 == 1) {
            return new B3(spliterator, j10, jC);
        }
        if (i10 == 2) {
            return new C1351x3((Spliterator.OfInt) spliterator, j10, jC);
        }
        if (i10 == 3) {
            return new C1356y3((Spliterator.OfLong) spliterator, j10, jC);
        }
        if (i10 != 4) {
            throw new IllegalStateException("Unknown shape " + enumC1267g3);
        }
        return new C1346w3((Spliterator.OfDouble) spliterator, j10, jC);
    }

    public static C1330t2 h(AbstractC1281j2 abstractC1281j2, long j10, long j11) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j10);
        }
        return new C1330t2(abstractC1281j2, d(j11), j10, j11);
    }

    public static C1340v2 f(AbstractC1238b0 abstractC1238b0, long j10, long j11) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j10);
        }
        return new C1340v2(abstractC1238b0, d(j11), j10, j11);
    }

    public static C1350x2 g(AbstractC1279j0 abstractC1279j0, long j10, long j11) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j10);
        }
        return new C1350x2(abstractC1279j0, d(j11), j10, j11);
    }

    public static C1360z2 e(A a10, long j10, long j11) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Skip must be non-negative: " + j10);
        }
        return new C1360z2(a10, d(j11), j10, j11);
    }

    public static int d(long j10) {
        return (j10 != -1 ? EnumC1262f3.f29483u : 0) | EnumC1262f3.f29482t;
    }
}
