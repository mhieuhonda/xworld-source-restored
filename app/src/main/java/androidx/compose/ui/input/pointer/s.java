package androidx.compose.ui.input.pointer;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9225b = a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9226c = a(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f9227d = a(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f9228e = a(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f9229f = a(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f9230g = a(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f9231h = a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9232a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEnter-7fucELk, reason: not valid java name */
        public final int m2910getEnter7fucELk() {
            return s.f9229f;
        }

        /* JADX INFO: renamed from: getExit-7fucELk, reason: not valid java name */
        public final int m2911getExit7fucELk() {
            return s.f9230g;
        }

        /* JADX INFO: renamed from: getMove-7fucELk, reason: not valid java name */
        public final int m2912getMove7fucELk() {
            return s.f9228e;
        }

        /* JADX INFO: renamed from: getPress-7fucELk, reason: not valid java name */
        public final int m2913getPress7fucELk() {
            return s.f9226c;
        }

        /* JADX INFO: renamed from: getRelease-7fucELk, reason: not valid java name */
        public final int m2914getRelease7fucELk() {
            return s.f9227d;
        }

        /* JADX INFO: renamed from: getScroll-7fucELk, reason: not valid java name */
        public final int m2915getScroll7fucELk() {
            return s.f9231h;
        }

        /* JADX INFO: renamed from: getUnknown-7fucELk, reason: not valid java name */
        public final int m2916getUnknown7fucELk() {
            return s.f9225b;
        }

        public a() {
        }
    }

    public /* synthetic */ s(int i10) {
        this.f9232a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ s m2904boximpl(int i10) {
        return new s(i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2905equalsimpl(int i10, Object obj) {
        return (obj instanceof s) && i10 == ((s) obj).m2909unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2906equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2907hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2908toStringimpl(int i10) {
        return m2906equalsimpl0(i10, f9226c) ? "Press" : m2906equalsimpl0(i10, f9227d) ? "Release" : m2906equalsimpl0(i10, f9228e) ? "Move" : m2906equalsimpl0(i10, f9229f) ? "Enter" : m2906equalsimpl0(i10, f9230g) ? "Exit" : m2906equalsimpl0(i10, f9231h) ? "Scroll" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2905equalsimpl(this.f9232a, obj);
    }

    public int hashCode() {
        return m2907hashCodeimpl(this.f9232a);
    }

    @NotNull
    public String toString() {
        return m2908toStringimpl(this.f9232a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2909unboximpl() {
        return this.f9232a;
    }
}
