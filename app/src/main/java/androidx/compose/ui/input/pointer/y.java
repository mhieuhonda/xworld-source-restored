package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9254a;

    public /* synthetic */ y(long j10) {
        this.f9254a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ y m2941boximpl(long j10) {
        return new y(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2942constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2943equalsimpl(long j10, Object obj) {
        return (obj instanceof y) && j10 == ((y) obj).m2947unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2944equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2945hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2946toStringimpl(long j10) {
        return "PointerId(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return m2943equalsimpl(this.f9254a, obj);
    }

    public final long getValue() {
        return this.f9254a;
    }

    public int hashCode() {
        return m2945hashCodeimpl(this.f9254a);
    }

    public String toString() {
        return m2946toStringimpl(this.f9254a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2947unboximpl() {
        return this.f9254a;
    }
}
