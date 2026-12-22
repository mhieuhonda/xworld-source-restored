package androidx.compose.foundation.layout;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5255a;

    public /* synthetic */ h0(long j10) {
        this.f5255a = j10;
    }

    public static long a(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ h0 m623boximpl(long j10) {
        return new h0(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m624constructorimpl(int i10, int i11, int i12, int i13) {
        return a(o4.c.Constraints(i10, i11, i12, i13));
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0, reason: not valid java name */
    public static final long m626copyyUG9Ft0(long j10, int i10, int i11, int i12, int i13) {
        return m624constructorimpl(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: copy-yUG9Ft0$default, reason: not valid java name */
    public static /* synthetic */ long m627copyyUG9Ft0$default(long j10, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = o4.b.m5584getMinWidthimpl(j10);
        }
        int i15 = i10;
        if ((i14 & 2) != 0) {
            i11 = o4.b.m5582getMaxWidthimpl(j10);
        }
        int i16 = i11;
        if ((i14 & 4) != 0) {
            i12 = o4.b.m5583getMinHeightimpl(j10);
        }
        int i17 = i12;
        if ((i14 & 8) != 0) {
            i13 = o4.b.m5581getMaxHeightimpl(j10);
        }
        return m626copyyUG9Ft0(j10, i15, i16, i17, i13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m628equalsimpl(long j10, Object obj) {
        return (obj instanceof h0) && o4.b.m5576equalsimpl0(j10, ((h0) obj).m640unboximpl());
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m629equalsimpl0(long j10, long j11) {
        return o4.b.m5576equalsimpl0(j10, j11);
    }

    /* JADX INFO: renamed from: getCrossAxisMax-impl, reason: not valid java name */
    public static final int m630getCrossAxisMaximpl(long j10) {
        return o4.b.m5581getMaxHeightimpl(j10);
    }

    /* JADX INFO: renamed from: getCrossAxisMin-impl, reason: not valid java name */
    public static final int m631getCrossAxisMinimpl(long j10) {
        return o4.b.m5583getMinHeightimpl(j10);
    }

    /* JADX INFO: renamed from: getMainAxisMax-impl, reason: not valid java name */
    public static final int m632getMainAxisMaximpl(long j10) {
        return o4.b.m5582getMaxWidthimpl(j10);
    }

    /* JADX INFO: renamed from: getMainAxisMin-impl, reason: not valid java name */
    public static final int m633getMainAxisMinimpl(long j10) {
        return o4.b.m5584getMinWidthimpl(j10);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m634hashCodeimpl(long j10) {
        return o4.b.m5585hashCodeimpl(j10);
    }

    /* JADX INFO: renamed from: maxHeight-impl, reason: not valid java name */
    public static final int m635maxHeightimpl(long j10, @NotNull LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? o4.b.m5581getMaxHeightimpl(j10) : o4.b.m5582getMaxWidthimpl(j10);
    }

    /* JADX INFO: renamed from: maxWidth-impl, reason: not valid java name */
    public static final int m636maxWidthimpl(long j10, @NotNull LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? o4.b.m5582getMaxWidthimpl(j10) : o4.b.m5581getMaxHeightimpl(j10);
    }

    /* JADX INFO: renamed from: stretchCrossAxis-q4ezo7Y, reason: not valid java name */
    public static final long m637stretchCrossAxisq4ezo7Y(long j10) {
        return m624constructorimpl(o4.b.m5584getMinWidthimpl(j10), o4.b.m5582getMaxWidthimpl(j10), o4.b.m5581getMaxHeightimpl(j10) != Integer.MAX_VALUE ? o4.b.m5581getMaxHeightimpl(j10) : o4.b.m5583getMinHeightimpl(j10), o4.b.m5581getMaxHeightimpl(j10));
    }

    /* JADX INFO: renamed from: toBoxConstraints-OenEA2s, reason: not valid java name */
    public static final long m638toBoxConstraintsOenEA2s(long j10, @NotNull LayoutOrientation layoutOrientation) {
        return layoutOrientation == LayoutOrientation.Horizontal ? o4.c.Constraints(o4.b.m5584getMinWidthimpl(j10), o4.b.m5582getMaxWidthimpl(j10), o4.b.m5583getMinHeightimpl(j10), o4.b.m5581getMaxHeightimpl(j10)) : o4.c.Constraints(o4.b.m5583getMinHeightimpl(j10), o4.b.m5581getMaxHeightimpl(j10), o4.b.m5584getMinWidthimpl(j10), o4.b.m5582getMaxWidthimpl(j10));
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m639toStringimpl(long j10) {
        return "OrientationIndependentConstraints(value=" + ((Object) o4.b.m5587toStringimpl(j10)) + ')';
    }

    public boolean equals(Object obj) {
        return m628equalsimpl(this.f5255a, obj);
    }

    public int hashCode() {
        return m634hashCodeimpl(this.f5255a);
    }

    public String toString() {
        return m639toStringimpl(this.f5255a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m640unboximpl() {
        return this.f5255a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m625constructorimpl(long j10, @NotNull LayoutOrientation layoutOrientation) {
        LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
        return m624constructorimpl(layoutOrientation == layoutOrientation2 ? o4.b.m5584getMinWidthimpl(j10) : o4.b.m5583getMinHeightimpl(j10), layoutOrientation == layoutOrientation2 ? o4.b.m5582getMaxWidthimpl(j10) : o4.b.m5581getMaxHeightimpl(j10), layoutOrientation == layoutOrientation2 ? o4.b.m5583getMinHeightimpl(j10) : o4.b.m5584getMinWidthimpl(j10), layoutOrientation == layoutOrientation2 ? o4.b.m5581getMaxHeightimpl(j10) : o4.b.m5582getMaxWidthimpl(j10));
    }
}
