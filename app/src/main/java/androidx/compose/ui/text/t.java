package androidx.compose.ui.text;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class t {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10749b = m3765constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10750c = m3765constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10751d = m3765constructorimpl(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10752e = m3765constructorimpl(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10753f = m3765constructorimpl(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10754g = m3765constructorimpl(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10755h = m3765constructorimpl(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10756a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAboveBaseline-J6kI3mc, reason: not valid java name */
        public final int m3771getAboveBaselineJ6kI3mc() {
            return t.f10749b;
        }

        /* JADX INFO: renamed from: getBottom-J6kI3mc, reason: not valid java name */
        public final int m3772getBottomJ6kI3mc() {
            return t.f10751d;
        }

        /* JADX INFO: renamed from: getCenter-J6kI3mc, reason: not valid java name */
        public final int m3773getCenterJ6kI3mc() {
            return t.f10752e;
        }

        /* JADX INFO: renamed from: getTextBottom-J6kI3mc, reason: not valid java name */
        public final int m3774getTextBottomJ6kI3mc() {
            return t.f10754g;
        }

        /* JADX INFO: renamed from: getTextCenter-J6kI3mc, reason: not valid java name */
        public final int m3775getTextCenterJ6kI3mc() {
            return t.f10755h;
        }

        /* JADX INFO: renamed from: getTextTop-J6kI3mc, reason: not valid java name */
        public final int m3776getTextTopJ6kI3mc() {
            return t.f10753f;
        }

        /* JADX INFO: renamed from: getTop-J6kI3mc, reason: not valid java name */
        public final int m3777getTopJ6kI3mc() {
            return t.f10750c;
        }

        public a() {
        }
    }

    public /* synthetic */ t(int i10) {
        this.f10756a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ t m3764boximpl(int i10) {
        return new t(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3765constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3766equalsimpl(int i10, Object obj) {
        return (obj instanceof t) && i10 == ((t) obj).m3770unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3767equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3768hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3769toStringimpl(int i10) {
        return m3767equalsimpl0(i10, f10749b) ? "AboveBaseline" : m3767equalsimpl0(i10, f10750c) ? "Top" : m3767equalsimpl0(i10, f10751d) ? "Bottom" : m3767equalsimpl0(i10, f10752e) ? "Center" : m3767equalsimpl0(i10, f10753f) ? "TextTop" : m3767equalsimpl0(i10, f10754g) ? "TextBottom" : m3767equalsimpl0(i10, f10755h) ? "TextCenter" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3766equalsimpl(this.f10756a, obj);
    }

    public int hashCode() {
        return m3768hashCodeimpl(this.f10756a);
    }

    @NotNull
    public String toString() {
        return m3769toStringimpl(this.f10756a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3770unboximpl() {
        return this.f10756a;
    }
}
