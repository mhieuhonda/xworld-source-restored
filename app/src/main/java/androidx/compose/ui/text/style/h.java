package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static final int $stable = 0;

    @NotNull
    public static final b Companion;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f10698c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10700b;

    public static final class a {

        @NotNull
        public static final C0160a Companion = new C0160a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final float f10701b = m3684constructorimpl(0.0f);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final float f10702c = m3684constructorimpl(0.5f);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final float f10703d = m3684constructorimpl(-1.0f);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final float f10704e = m3684constructorimpl(1.0f);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f10705a;

        /* JADX INFO: renamed from: androidx.compose.ui.text.style.h$a$a, reason: collision with other inner class name */
        public static final class C0160a {
            public /* synthetic */ C0160a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getBottom-PIaL0Z0, reason: not valid java name */
            public final float m3690getBottomPIaL0Z0() {
                return a.f10704e;
            }

            /* JADX INFO: renamed from: getCenter-PIaL0Z0, reason: not valid java name */
            public final float m3691getCenterPIaL0Z0() {
                return a.f10702c;
            }

            /* JADX INFO: renamed from: getProportional-PIaL0Z0, reason: not valid java name */
            public final float m3692getProportionalPIaL0Z0() {
                return a.f10703d;
            }

            /* JADX INFO: renamed from: getTop-PIaL0Z0, reason: not valid java name */
            public final float m3693getTopPIaL0Z0() {
                return a.f10701b;
            }

            public C0160a() {
            }
        }

        public /* synthetic */ a(float f10) {
            this.f10705a = f10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m3683boximpl(float f10) {
            return new a(f10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static float m3684constructorimpl(float f10) {
            if ((0.0f > f10 || f10 > 1.0f) && f10 != -1.0f) {
                throw new IllegalStateException("topRatio should be in [0..1] range or -1");
            }
            return f10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3685equalsimpl(float f10, Object obj) {
            return (obj instanceof a) && Float.compare(f10, ((a) obj).m3689unboximpl()) == 0;
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3686equalsimpl0(float f10, float f11) {
            return Float.compare(f10, f11) == 0;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3687hashCodeimpl(float f10) {
            return Float.floatToIntBits(f10);
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3688toStringimpl(float f10) {
            if (f10 == f10701b) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f10702c) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f10703d) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f10704e) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public boolean equals(Object obj) {
            return m3685equalsimpl(this.f10705a, obj);
        }

        public int hashCode() {
            return m3687hashCodeimpl(this.f10705a);
        }

        @NotNull
        public String toString() {
            return m3688toStringimpl(this.f10705a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ float m3689unboximpl() {
            return this.f10705a;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final h getDefault() {
            return h.f10698c;
        }

        public b() {
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10706b = a(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10707c = a(16);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f10708d = a(17);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f10709e = a(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10710a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getBoth-EVpEnUU, reason: not valid java name */
            public final int m3702getBothEVpEnUU() {
                return c.f10708d;
            }

            /* JADX INFO: renamed from: getFirstLineTop-EVpEnUU, reason: not valid java name */
            public final int m3703getFirstLineTopEVpEnUU() {
                return c.f10706b;
            }

            /* JADX INFO: renamed from: getLastLineBottom-EVpEnUU, reason: not valid java name */
            public final int m3704getLastLineBottomEVpEnUU() {
                return c.f10707c;
            }

            /* JADX INFO: renamed from: getNone-EVpEnUU, reason: not valid java name */
            public final int m3705getNoneEVpEnUU() {
                return c.f10709e;
            }

            public a() {
            }
        }

        public /* synthetic */ c(int i10) {
            this.f10710a = i10;
        }

        public static int a(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m3694boximpl(int i10) {
            return new c(i10);
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3695equalsimpl(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).m3701unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3696equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3697hashCodeimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: isTrimFirstLineTop-impl$ui_text_release, reason: not valid java name */
        public static final boolean m3698isTrimFirstLineTopimpl$ui_text_release(int i10) {
            return (i10 & 1) > 0;
        }

        /* JADX INFO: renamed from: isTrimLastLineBottom-impl$ui_text_release, reason: not valid java name */
        public static final boolean m3699isTrimLastLineBottomimpl$ui_text_release(int i10) {
            return (i10 & 16) > 0;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3700toStringimpl(int i10) {
            return i10 == f10706b ? "LineHeightStyle.Trim.FirstLineTop" : i10 == f10707c ? "LineHeightStyle.Trim.LastLineBottom" : i10 == f10708d ? "LineHeightStyle.Trim.Both" : i10 == f10709e ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m3695equalsimpl(this.f10710a, obj);
        }

        public int hashCode() {
            return m3697hashCodeimpl(this.f10710a);
        }

        @NotNull
        public String toString() {
            return m3700toStringimpl(this.f10710a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3701unboximpl() {
            return this.f10710a;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        Companion = new b(defaultConstructorMarker);
        f10698c = new h(a.Companion.m3692getProportionalPIaL0Z0(), c.Companion.m3702getBothEVpEnUU(), defaultConstructorMarker);
    }

    public /* synthetic */ h(float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return a.m3686equalsimpl0(this.f10699a, hVar.f10699a) && c.m3696equalsimpl0(this.f10700b, hVar.f10700b);
    }

    /* JADX INFO: renamed from: getAlignment-PIaL0Z0, reason: not valid java name */
    public final float m3681getAlignmentPIaL0Z0() {
        return this.f10699a;
    }

    /* JADX INFO: renamed from: getTrim-EVpEnUU, reason: not valid java name */
    public final int m3682getTrimEVpEnUU() {
        return this.f10700b;
    }

    public int hashCode() {
        return (a.m3687hashCodeimpl(this.f10699a) * 31) + c.m3697hashCodeimpl(this.f10700b);
    }

    @NotNull
    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.m3688toStringimpl(this.f10699a)) + ", trim=" + ((Object) c.m3700toStringimpl(this.f10700b)) + ')';
    }

    public h(float f10, int i10) {
        this.f10699a = f10;
        this.f10700b = i10;
    }
}
