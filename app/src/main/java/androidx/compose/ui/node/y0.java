package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9697a;

    public /* synthetic */ y0(int i10) {
        this.f9697a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ y0 m3168boximpl(int i10) {
        return new y0(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static <T> int m3169constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3170equalsimpl(int i10, Object obj) {
        return (obj instanceof y0) && i10 == ((y0) obj).m3176unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3171equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3172hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: or-H91voCI, reason: not valid java name */
    public static final int m3173orH91voCI(int i10, int i11) {
        return i10 | i11;
    }

    /* JADX INFO: renamed from: or-impl, reason: not valid java name */
    public static final int m3174orimpl(int i10, int i11) {
        return i10 | i11;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3175toStringimpl(int i10) {
        return "NodeKind(mask=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m3170equalsimpl(this.f9697a, obj);
    }

    public final int getMask() {
        return this.f9697a;
    }

    public int hashCode() {
        return m3172hashCodeimpl(this.f9697a);
    }

    public String toString() {
        return m3175toStringimpl(this.f9697a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3176unboximpl() {
        return this.f9697a;
    }
}
