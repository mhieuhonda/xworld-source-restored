package o4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static final long IntOffset(int i10, int i11) {
        return q.m5714constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: renamed from: lerp-81ZRxRo, reason: not valid java name */
    public static final long m5731lerp81ZRxRo(long j10, long j11, float f10) {
        return IntOffset(q4.b.lerp(q.m5720getXimpl(j10), q.m5720getXimpl(j11), f10), q4.b.lerp(q.m5721getYimpl(j10), q.m5721getYimpl(j11), f10));
    }

    /* JADX INFO: renamed from: minus-Nv-tHpc, reason: not valid java name */
    public static final long m5732minusNvtHpc(long j10, long j11) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10) - q.m5720getXimpl(j11), z3.f.m6848getYimpl(j10) - q.m5721getYimpl(j11));
    }

    /* JADX INFO: renamed from: minus-oCl6YwE, reason: not valid java name */
    public static final long m5733minusoCl6YwE(long j10, long j11) {
        return z3.g.Offset(q.m5720getXimpl(j10) - z3.f.m6847getXimpl(j11), q.m5721getYimpl(j10) - z3.f.m6848getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-Nv-tHpc, reason: not valid java name */
    public static final long m5734plusNvtHpc(long j10, long j11) {
        return z3.g.Offset(z3.f.m6847getXimpl(j10) + q.m5720getXimpl(j11), z3.f.m6848getYimpl(j10) + q.m5721getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-oCl6YwE, reason: not valid java name */
    public static final long m5735plusoCl6YwE(long j10, long j11) {
        return z3.g.Offset(q.m5720getXimpl(j10) + z3.f.m6847getXimpl(j11), q.m5721getYimpl(j10) + z3.f.m6848getYimpl(j11));
    }

    /* JADX INFO: renamed from: round-k-4lQ0M, reason: not valid java name */
    public static final long m5736roundk4lQ0M(long j10) {
        return IntOffset(vb.d.roundToInt(z3.f.m6847getXimpl(j10)), vb.d.roundToInt(z3.f.m6848getYimpl(j10)));
    }

    /* JADX INFO: renamed from: toOffset--gyyYBs, reason: not valid java name */
    public static final long m5737toOffsetgyyYBs(long j10) {
        return z3.g.Offset(q.m5720getXimpl(j10), q.m5721getYimpl(j10));
    }
}
