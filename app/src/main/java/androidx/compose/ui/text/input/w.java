package androidx.compose.ui.text.input;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f10589b = m3516constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10590c = m3516constructorimpl(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f10591d = m3516constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f10592e = m3516constructorimpl(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f10593f = m3516constructorimpl(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f10594g = m3516constructorimpl(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f10595h = m3516constructorimpl(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f10596i = m3516constructorimpl(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10597a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDefault-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3522getDefaulteUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getDone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3523getDoneeUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getGo-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3524getGoeUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getNext-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3525getNexteUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getNone-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3526getNoneeUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getPrevious-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3527getPreviouseUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getSearch-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3528getSearcheUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getSend-eUduSuo$annotations, reason: not valid java name */
        public static /* synthetic */ void m3529getSendeUduSuo$annotations() {
        }

        /* JADX INFO: renamed from: getDefault-eUduSuo, reason: not valid java name */
        public final int m3530getDefaulteUduSuo() {
            return w.f10589b;
        }

        /* JADX INFO: renamed from: getDone-eUduSuo, reason: not valid java name */
        public final int m3531getDoneeUduSuo() {
            return w.f10596i;
        }

        /* JADX INFO: renamed from: getGo-eUduSuo, reason: not valid java name */
        public final int m3532getGoeUduSuo() {
            return w.f10591d;
        }

        /* JADX INFO: renamed from: getNext-eUduSuo, reason: not valid java name */
        public final int m3533getNexteUduSuo() {
            return w.f10595h;
        }

        /* JADX INFO: renamed from: getNone-eUduSuo, reason: not valid java name */
        public final int m3534getNoneeUduSuo() {
            return w.f10590c;
        }

        /* JADX INFO: renamed from: getPrevious-eUduSuo, reason: not valid java name */
        public final int m3535getPreviouseUduSuo() {
            return w.f10594g;
        }

        /* JADX INFO: renamed from: getSearch-eUduSuo, reason: not valid java name */
        public final int m3536getSearcheUduSuo() {
            return w.f10592e;
        }

        /* JADX INFO: renamed from: getSend-eUduSuo, reason: not valid java name */
        public final int m3537getSendeUduSuo() {
            return w.f10593f;
        }

        public a() {
        }
    }

    public /* synthetic */ w(int i10) {
        this.f10597a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ w m3515boximpl(int i10) {
        return new w(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m3516constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3517equalsimpl(int i10, Object obj) {
        return (obj instanceof w) && i10 == ((w) obj).m3521unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3518equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3519hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3520toStringimpl(int i10) {
        return m3518equalsimpl0(i10, f10590c) ? "None" : m3518equalsimpl0(i10, f10589b) ? "Default" : m3518equalsimpl0(i10, f10591d) ? "Go" : m3518equalsimpl0(i10, f10592e) ? "Search" : m3518equalsimpl0(i10, f10593f) ? "Send" : m3518equalsimpl0(i10, f10594g) ? "Previous" : m3518equalsimpl0(i10, f10595h) ? "Next" : m3518equalsimpl0(i10, f10596i) ? "Done" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m3517equalsimpl(this.f10597a, obj);
    }

    public int hashCode() {
        return m3519hashCodeimpl(this.f10597a);
    }

    @NotNull
    public String toString() {
        return m3520toStringimpl(this.f10597a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m3521unboximpl() {
        return this.f10597a;
    }
}
