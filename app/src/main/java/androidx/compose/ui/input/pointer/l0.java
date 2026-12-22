package androidx.compose.ui.input.pointer;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9199a;

    public /* synthetic */ l0(int i10) {
        this.f9199a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ l0 m2860boximpl(int i10) {
        return new l0(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2861constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2862equalsimpl(int i10, Object obj) {
        return (obj instanceof l0) && i10 == ((l0) obj).m2866unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2863equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2864hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2865toStringimpl(int i10) {
        return "PointerKeyboardModifiers(packedValue=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m2862equalsimpl(this.f9199a, obj);
    }

    public int hashCode() {
        return m2864hashCodeimpl(this.f9199a);
    }

    public String toString() {
        return m2865toStringimpl(this.f9199a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2866unboximpl() {
        return this.f9199a;
    }
}
