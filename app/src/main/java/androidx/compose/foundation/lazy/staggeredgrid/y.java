package androidx.compose.foundation.lazy.staggeredgrid;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5824a;

    public /* synthetic */ y(long j10) {
        this.f5824a = j10;
    }

    public static long a(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ y m767boximpl(long j10) {
        return new y(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m768constructorimpl(int i10, int i11) {
        return a((((long) (i11 + i10)) & 4294967295L) | (((long) i10) << 32));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m769equalsimpl(long j10, Object obj) {
        return (obj instanceof y) && j10 == ((y) obj).m776unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m770equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getEnd-impl, reason: not valid java name */
    public static final int m771getEndimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: getSize-impl, reason: not valid java name */
    public static final int m772getSizeimpl(long j10) {
        return ((int) (4294967295L & j10)) - ((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getStart-impl, reason: not valid java name */
    public static final int m773getStartimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m774hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m775toStringimpl(long j10) {
        return "SpanRange(packedValue=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m769equalsimpl(this.f5824a, obj);
    }

    public final long getPackedValue() {
        return this.f5824a;
    }

    public int hashCode() {
        return m774hashCodeimpl(this.f5824a);
    }

    public String toString() {
        return m775toStringimpl(this.f5824a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m776unboximpl() {
        return this.f5824a;
    }
}
