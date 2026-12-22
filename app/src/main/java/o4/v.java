package o4;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class v {
    public static final long IntSize(int i10, int i11) {
        return u.m5757constructorimpl((((long) i11) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: renamed from: getCenter-ozmzZPI, reason: not valid java name */
    public static final long m5768getCenterozmzZPI(long j10) {
        return r.IntOffset(u.m5762getWidthimpl(j10) / 2, u.m5761getHeightimpl(j10) / 2);
    }

    /* JADX INFO: renamed from: times-O0kMr_c, reason: not valid java name */
    public static final long m5770timesO0kMr_c(int i10, long j10) {
        return u.m5764timesYEO4UFw(j10, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toIntRect-ozmzZPI, reason: not valid java name */
    public static final s m5771toIntRectozmzZPI(long j10) {
        return t.m5752IntRectVbeCjmY(q.Companion.m5730getZeronOccac(), j10);
    }

    /* JADX INFO: renamed from: toSize-ozmzZPI, reason: not valid java name */
    public static final long m5772toSizeozmzZPI(long j10) {
        return z3.m.Size(u.m5762getWidthimpl(j10), u.m5761getHeightimpl(j10));
    }

    /* JADX INFO: renamed from: getCenter-ozmzZPI$annotations, reason: not valid java name */
    public static /* synthetic */ void m5769getCenterozmzZPI$annotations(long j10) {
    }
}
