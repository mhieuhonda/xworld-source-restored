package c4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final C0249a Companion = new C0249a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f16414b = m3843constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f16415c = m3843constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f16416a;

    /* JADX INFO: renamed from: c4.a$a, reason: collision with other inner class name */
    public static final class C0249a {
        public /* synthetic */ C0249a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getKeyboard-aOaMEAU, reason: not valid java name */
        public final int m3849getKeyboardaOaMEAU() {
            return a.f16415c;
        }

        /* JADX INFO: renamed from: getTouch-aOaMEAU, reason: not valid java name */
        public final int m3850getTouchaOaMEAU() {
            return a.f16414b;
        }

        public C0249a() {
        }
    }

    public /* synthetic */ a(int i10) {
        this.f16416a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m3842boximpl(int i10) {
        return new a(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3844equalsimpl(int i10, Object obj) {
        return (obj instanceof a) && i10 == ((a) obj).m3848unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3845equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3847toStringimpl(int i10) {
        return m3845equalsimpl0(i10, f16414b) ? "Touch" : m3845equalsimpl0(i10, f16415c) ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return m3844equalsimpl(this.f16416a, obj);
    }

    public int hashCode() {
        return m3846hashCodeimpl(this.f16416a);
    }

    @NotNull
    public String toString() {
        return m3847toStringimpl(this.f16416a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3848unboximpl() {
        return this.f16416a;
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3843constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3846hashCodeimpl(int i10) {
        return i10;
    }
}
