package androidx.compose.foundation;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f4800b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f4801c = a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4802a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getImmediately-ZbEOnfQ$annotations, reason: not valid java name */
        public static /* synthetic */ void m396getImmediatelyZbEOnfQ$annotations() {
        }

        /* JADX INFO: renamed from: getWhileFocused-ZbEOnfQ$annotations, reason: not valid java name */
        public static /* synthetic */ void m397getWhileFocusedZbEOnfQ$annotations() {
        }

        /* JADX INFO: renamed from: getImmediately-ZbEOnfQ, reason: not valid java name */
        public final int m398getImmediatelyZbEOnfQ() {
            return f0.f4800b;
        }

        /* JADX INFO: renamed from: getWhileFocused-ZbEOnfQ, reason: not valid java name */
        public final int m399getWhileFocusedZbEOnfQ() {
            return f0.f4801c;
        }

        public a() {
        }
    }

    public /* synthetic */ f0(int i10) {
        this.f4802a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f0 m390boximpl(int i10) {
        return new f0(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m391equalsimpl(int i10, Object obj) {
        return (obj instanceof f0) && i10 == ((f0) obj).m395unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m392equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m393hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m394toStringimpl(int i10) {
        if (m392equalsimpl0(i10, f4800b)) {
            return "Immediately";
        }
        if (m392equalsimpl0(i10, f4801c)) {
            return "WhileFocused";
        }
        throw new IllegalStateException(("invalid value: " + i10).toString());
    }

    public boolean equals(Object obj) {
        return m391equalsimpl(this.f4802a, obj);
    }

    public int hashCode() {
        return m393hashCodeimpl(this.f4802a);
    }

    @NotNull
    public String toString() {
        return m394toStringimpl(this.f4802a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m395unboximpl() {
        return this.f4802a;
    }
}
