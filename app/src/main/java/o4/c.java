package o4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {
    public static final long Constraints(int i10, int i11, int i12, int i13) {
        if (i11 < i10) {
            throw new IllegalArgumentException(("maxWidth(" + i11 + ") must be >= than minWidth(" + i10 + ')').toString());
        }
        if (i13 < i12) {
            throw new IllegalArgumentException(("maxHeight(" + i13 + ") must be >= than minHeight(" + i12 + ')').toString());
        }
        if (i10 >= 0 && i12 >= 0) {
            return b.Companion.m5589createConstraintsZbe2FdA$ui_unit_release(i10, i11, i12, i13);
        }
        throw new IllegalArgumentException(("minWidth(" + i10 + ") and minHeight(" + i12 + ") must be >= 0").toString());
    }

    public static /* synthetic */ long Constraints$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return Constraints(i10, i11, i12, i13);
    }

    public static final int a(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : kotlin.ranges.f.coerceAtLeast(i10 + i11, 0);
    }

    /* JADX INFO: renamed from: constrain-4WqzIAM, reason: not valid java name */
    public static final long m5593constrain4WqzIAM(long j10, long j11) {
        return v.IntSize(kotlin.ranges.f.coerceIn(u.m5762getWidthimpl(j11), b.m5584getMinWidthimpl(j10), b.m5582getMaxWidthimpl(j10)), kotlin.ranges.f.coerceIn(u.m5761getHeightimpl(j11), b.m5583getMinHeightimpl(j10), b.m5581getMaxHeightimpl(j10)));
    }

    /* JADX INFO: renamed from: constrain-N9IONVI, reason: not valid java name */
    public static final long m5594constrainN9IONVI(long j10, long j11) {
        return Constraints(kotlin.ranges.f.coerceIn(b.m5584getMinWidthimpl(j11), b.m5584getMinWidthimpl(j10), b.m5582getMaxWidthimpl(j10)), kotlin.ranges.f.coerceIn(b.m5582getMaxWidthimpl(j11), b.m5584getMinWidthimpl(j10), b.m5582getMaxWidthimpl(j10)), kotlin.ranges.f.coerceIn(b.m5583getMinHeightimpl(j11), b.m5583getMinHeightimpl(j10), b.m5581getMaxHeightimpl(j10)), kotlin.ranges.f.coerceIn(b.m5581getMaxHeightimpl(j11), b.m5583getMinHeightimpl(j10), b.m5581getMaxHeightimpl(j10)));
    }

    /* JADX INFO: renamed from: constrainHeight-K40F9xA, reason: not valid java name */
    public static final int m5595constrainHeightK40F9xA(long j10, int i10) {
        return kotlin.ranges.f.coerceIn(i10, b.m5583getMinHeightimpl(j10), b.m5581getMaxHeightimpl(j10));
    }

    /* JADX INFO: renamed from: constrainWidth-K40F9xA, reason: not valid java name */
    public static final int m5596constrainWidthK40F9xA(long j10, int i10) {
        return kotlin.ranges.f.coerceIn(i10, b.m5584getMinWidthimpl(j10), b.m5582getMaxWidthimpl(j10));
    }

    /* JADX INFO: renamed from: isSatisfiedBy-4WqzIAM, reason: not valid java name */
    public static final boolean m5597isSatisfiedBy4WqzIAM(long j10, long j11) {
        int iM5584getMinWidthimpl = b.m5584getMinWidthimpl(j10);
        int iM5582getMaxWidthimpl = b.m5582getMaxWidthimpl(j10);
        int iM5762getWidthimpl = u.m5762getWidthimpl(j11);
        if (iM5584getMinWidthimpl > iM5762getWidthimpl || iM5762getWidthimpl > iM5582getMaxWidthimpl) {
            return false;
        }
        int iM5583getMinHeightimpl = b.m5583getMinHeightimpl(j10);
        int iM5581getMaxHeightimpl = b.m5581getMaxHeightimpl(j10);
        int iM5761getHeightimpl = u.m5761getHeightimpl(j11);
        return iM5583getMinHeightimpl <= iM5761getHeightimpl && iM5761getHeightimpl <= iM5581getMaxHeightimpl;
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U, reason: not valid java name */
    public static final long m5598offsetNN6EwU(long j10, int i10, int i11) {
        return Constraints(kotlin.ranges.f.coerceAtLeast(b.m5584getMinWidthimpl(j10) + i10, 0), a(b.m5582getMaxWidthimpl(j10), i10), kotlin.ranges.f.coerceAtLeast(b.m5583getMinHeightimpl(j10) + i11, 0), a(b.m5581getMaxHeightimpl(j10), i11));
    }

    /* JADX INFO: renamed from: offset-NN6Ew-U$default, reason: not valid java name */
    public static /* synthetic */ long m5599offsetNN6EwU$default(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return m5598offsetNN6EwU(j10, i10, i11);
    }
}
