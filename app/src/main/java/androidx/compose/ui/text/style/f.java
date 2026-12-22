package androidx.compose.ui.text.style;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class f {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10681e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10682a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHeading-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3640getHeadingrAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getParagraph-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3641getParagraphrAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getSimple-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3642getSimplerAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-rAG3T2k$annotations, reason: not valid java name */
        public static /* synthetic */ void m3643getUnspecifiedrAG3T2k$annotations() {
        }

        /* JADX INFO: renamed from: getHeading-rAG3T2k, reason: not valid java name */
        public final int m3644getHeadingrAG3T2k() {
            return f.f10679c;
        }

        /* JADX INFO: renamed from: getParagraph-rAG3T2k, reason: not valid java name */
        public final int m3645getParagraphrAG3T2k() {
            return f.f10680d;
        }

        /* JADX INFO: renamed from: getSimple-rAG3T2k, reason: not valid java name */
        public final int m3646getSimplerAG3T2k() {
            return f.f10678b;
        }

        /* JADX INFO: renamed from: getUnspecified-rAG3T2k, reason: not valid java name */
        public final int m3647getUnspecifiedrAG3T2k() {
            return f.f10681e;
        }

        public a() {
        }
    }

    public static final class b {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10683b = m3649constructorimpl(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10684c = m3649constructorimpl(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f10685d = m3649constructorimpl(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f10686e = m3649constructorimpl(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10687a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getBalanced-fcGXIks, reason: not valid java name */
            public final int m3655getBalancedfcGXIks() {
                return b.f10685d;
            }

            /* JADX INFO: renamed from: getHighQuality-fcGXIks, reason: not valid java name */
            public final int m3656getHighQualityfcGXIks() {
                return b.f10684c;
            }

            /* JADX INFO: renamed from: getSimple-fcGXIks, reason: not valid java name */
            public final int m3657getSimplefcGXIks() {
                return b.f10683b;
            }

            /* JADX INFO: renamed from: getUnspecified-fcGXIks, reason: not valid java name */
            public final int m3658getUnspecifiedfcGXIks() {
                return b.f10686e;
            }

            public a() {
            }
        }

        public /* synthetic */ b(int i10) {
            this.f10687a = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ b m3648boximpl(int i10) {
            return new b(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m3649constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3650equalsimpl(int i10, Object obj) {
            return (obj instanceof b) && i10 == ((b) obj).m3654unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3651equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3652hashCodeimpl(int i10) {
            return i10;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3653toStringimpl(int i10) {
            return m3651equalsimpl0(i10, f10683b) ? "Strategy.Simple" : m3651equalsimpl0(i10, f10684c) ? "Strategy.HighQuality" : m3651equalsimpl0(i10, f10685d) ? "Strategy.Balanced" : m3651equalsimpl0(i10, f10686e) ? "Strategy.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m3650equalsimpl(this.f10687a, obj);
        }

        public int hashCode() {
            return m3652hashCodeimpl(this.f10687a);
        }

        @NotNull
        public String toString() {
            return m3653toStringimpl(this.f10687a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3654unboximpl() {
            return this.f10687a;
        }
    }

    public static final class c {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10688b = m3660constructorimpl(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10689c = m3660constructorimpl(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f10690d = m3660constructorimpl(3);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f10691e = m3660constructorimpl(4);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final int f10692f = m3660constructorimpl(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10693a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-usljTpc, reason: not valid java name */
            public final int m3666getDefaultusljTpc() {
                return c.f10688b;
            }

            /* JADX INFO: renamed from: getLoose-usljTpc, reason: not valid java name */
            public final int m3667getLooseusljTpc() {
                return c.f10689c;
            }

            /* JADX INFO: renamed from: getNormal-usljTpc, reason: not valid java name */
            public final int m3668getNormalusljTpc() {
                return c.f10690d;
            }

            /* JADX INFO: renamed from: getStrict-usljTpc, reason: not valid java name */
            public final int m3669getStrictusljTpc() {
                return c.f10691e;
            }

            /* JADX INFO: renamed from: getUnspecified-usljTpc, reason: not valid java name */
            public final int m3670getUnspecifiedusljTpc() {
                return c.f10692f;
            }

            public a() {
            }
        }

        public /* synthetic */ c(int i10) {
            this.f10693a = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m3659boximpl(int i10) {
            return new c(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m3660constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3661equalsimpl(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).m3665unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3662equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3663hashCodeimpl(int i10) {
            return i10;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3664toStringimpl(int i10) {
            return m3662equalsimpl0(i10, f10688b) ? "Strictness.None" : m3662equalsimpl0(i10, f10689c) ? "Strictness.Loose" : m3662equalsimpl0(i10, f10690d) ? "Strictness.Normal" : m3662equalsimpl0(i10, f10691e) ? "Strictness.Strict" : m3662equalsimpl0(i10, f10692f) ? "Strictness.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m3661equalsimpl(this.f10693a, obj);
        }

        public int hashCode() {
            return m3663hashCodeimpl(this.f10693a);
        }

        @NotNull
        public String toString() {
            return m3664toStringimpl(this.f10693a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3665unboximpl() {
            return this.f10693a;
        }
    }

    public static final class d {

        @NotNull
        public static final a Companion = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f10694b = m3672constructorimpl(1);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f10695c = m3672constructorimpl(2);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f10696d = m3672constructorimpl(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f10697a;

        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: getDefault-jp8hJ3c, reason: not valid java name */
            public final int m3678getDefaultjp8hJ3c() {
                return d.f10694b;
            }

            /* JADX INFO: renamed from: getPhrase-jp8hJ3c, reason: not valid java name */
            public final int m3679getPhrasejp8hJ3c() {
                return d.f10695c;
            }

            /* JADX INFO: renamed from: getUnspecified-jp8hJ3c, reason: not valid java name */
            public final int m3680getUnspecifiedjp8hJ3c() {
                return d.f10696d;
            }

            public a() {
            }
        }

        public /* synthetic */ d(int i10) {
            this.f10697a = i10;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ d m3671boximpl(int i10) {
            return new d(i10);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m3672constructorimpl(int i10) {
            return i10;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3673equalsimpl(int i10, Object obj) {
            return (obj instanceof d) && i10 == ((d) obj).m3677unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3674equalsimpl0(int i10, int i11) {
            return i10 == i11;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3675hashCodeimpl(int i10) {
            return i10;
        }

        @NotNull
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3676toStringimpl(int i10) {
            return m3674equalsimpl0(i10, f10694b) ? "WordBreak.None" : m3674equalsimpl0(i10, f10695c) ? "WordBreak.Phrase" : m3674equalsimpl0(i10, f10696d) ? "WordBreak.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m3673equalsimpl(this.f10697a, obj);
        }

        public int hashCode() {
            return m3675hashCodeimpl(this.f10697a);
        }

        @NotNull
        public String toString() {
            return m3676toStringimpl(this.f10697a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m3677unboximpl() {
            return this.f10697a;
        }
    }

    static {
        b.a aVar = b.Companion;
        int iM3657getSimplefcGXIks = aVar.m3657getSimplefcGXIks();
        c.a aVar2 = c.Companion;
        int iM3668getNormalusljTpc = aVar2.m3668getNormalusljTpc();
        d.a aVar3 = d.Companion;
        f10678b = a(g.a(iM3657getSimplefcGXIks, iM3668getNormalusljTpc, aVar3.m3678getDefaultjp8hJ3c()));
        f10679c = a(g.a(aVar.m3655getBalancedfcGXIks(), aVar2.m3667getLooseusljTpc(), aVar3.m3679getPhrasejp8hJ3c()));
        f10680d = a(g.a(aVar.m3656getHighQualityfcGXIks(), aVar2.m3669getStrictusljTpc(), aVar3.m3678getDefaultjp8hJ3c()));
        f10681e = a(0);
    }

    public /* synthetic */ f(int i10) {
        this.f10682a = i10;
    }

    public static int a(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f m3628boximpl(int i10) {
        return new f(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3629constructorimpl(int i10, int i11, int i12) {
        return a(g.a(i10, i11, i12));
    }

    /* JADX INFO: renamed from: copy-gijOMQM, reason: not valid java name */
    public static final int m3630copygijOMQM(int i10, int i11, int i12, int i13) {
        return m3629constructorimpl(i11, i12, i13);
    }

    /* JADX INFO: renamed from: copy-gijOMQM$default, reason: not valid java name */
    public static /* synthetic */ int m3631copygijOMQM$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = m3634getStrategyfcGXIks(i10);
        }
        if ((i14 & 2) != 0) {
            i12 = m3635getStrictnessusljTpc(i10);
        }
        if ((i14 & 4) != 0) {
            i13 = m3636getWordBreakjp8hJ3c(i10);
        }
        return m3630copygijOMQM(i10, i11, i12, i13);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3632equalsimpl(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).m3639unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3633equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: getStrategy-fcGXIks, reason: not valid java name */
    public static final int m3634getStrategyfcGXIks(int i10) {
        return b.m3649constructorimpl(g.b(i10));
    }

    /* JADX INFO: renamed from: getStrictness-usljTpc, reason: not valid java name */
    public static final int m3635getStrictnessusljTpc(int i10) {
        return c.m3660constructorimpl(g.c(i10));
    }

    /* JADX INFO: renamed from: getWordBreak-jp8hJ3c, reason: not valid java name */
    public static final int m3636getWordBreakjp8hJ3c(int i10) {
        return d.m3672constructorimpl(g.d(i10));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3637hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3638toStringimpl(int i10) {
        return "LineBreak(strategy=" + ((Object) b.m3653toStringimpl(m3634getStrategyfcGXIks(i10))) + ", strictness=" + ((Object) c.m3664toStringimpl(m3635getStrictnessusljTpc(i10))) + ", wordBreak=" + ((Object) d.m3676toStringimpl(m3636getWordBreakjp8hJ3c(i10))) + ')';
    }

    public boolean equals(Object obj) {
        return m3632equalsimpl(this.f10682a, obj);
    }

    public int hashCode() {
        return m3637hashCodeimpl(this.f10682a);
    }

    @NotNull
    public String toString() {
        return m3638toStringimpl(this.f10682a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3639unboximpl() {
        return this.f10682a;
    }
}
