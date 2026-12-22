package androidx.compose.ui.focus;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8528b = m2244constructorimpl(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8529c = m2244constructorimpl(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8530d = m2244constructorimpl(3);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8531e = m2244constructorimpl(4);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8532f = m2244constructorimpl(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f8533g = m2244constructorimpl(6);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f8534h = m2244constructorimpl(7);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f8535i = m2244constructorimpl(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8536a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEnter-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m2250getEnterdhqQ8s$annotations() {
        }

        /* JADX INFO: renamed from: getExit-dhqQ-8s$annotations, reason: not valid java name */
        public static /* synthetic */ void m2251getExitdhqQ8s$annotations() {
        }

        /* JADX INFO: renamed from: getDown-dhqQ-8s, reason: not valid java name */
        public final int m2252getDowndhqQ8s() {
            return d.f8533g;
        }

        /* JADX INFO: renamed from: getEnter-dhqQ-8s, reason: not valid java name */
        public final int m2253getEnterdhqQ8s() {
            return d.f8534h;
        }

        /* JADX INFO: renamed from: getExit-dhqQ-8s, reason: not valid java name */
        public final int m2254getExitdhqQ8s() {
            return d.f8535i;
        }

        /* JADX INFO: renamed from: getLeft-dhqQ-8s, reason: not valid java name */
        public final int m2255getLeftdhqQ8s() {
            return d.f8530d;
        }

        /* JADX INFO: renamed from: getNext-dhqQ-8s, reason: not valid java name */
        public final int m2256getNextdhqQ8s() {
            return d.f8528b;
        }

        /* JADX INFO: renamed from: getPrevious-dhqQ-8s, reason: not valid java name */
        public final int m2257getPreviousdhqQ8s() {
            return d.f8529c;
        }

        /* JADX INFO: renamed from: getRight-dhqQ-8s, reason: not valid java name */
        public final int m2258getRightdhqQ8s() {
            return d.f8531e;
        }

        /* JADX INFO: renamed from: getUp-dhqQ-8s, reason: not valid java name */
        public final int m2259getUpdhqQ8s() {
            return d.f8532f;
        }

        public a() {
        }
    }

    public /* synthetic */ d(int i10) {
        this.f8536a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ d m2243boximpl(int i10) {
        return new d(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2244constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2245equalsimpl(int i10, Object obj) {
        return (obj instanceof d) && i10 == ((d) obj).m2249unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2246equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2247hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2248toStringimpl(int i10) {
        return m2246equalsimpl0(i10, f8528b) ? "Next" : m2246equalsimpl0(i10, f8529c) ? "Previous" : m2246equalsimpl0(i10, f8530d) ? "Left" : m2246equalsimpl0(i10, f8531e) ? "Right" : m2246equalsimpl0(i10, f8532f) ? "Up" : m2246equalsimpl0(i10, f8533g) ? "Down" : m2246equalsimpl0(i10, f8534h) ? "Enter" : m2246equalsimpl0(i10, f8535i) ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return m2245equalsimpl(this.f8536a, obj);
    }

    public int hashCode() {
        return m2247hashCodeimpl(this.f8536a);
    }

    @NotNull
    public String toString() {
        return m2248toStringimpl(this.f8536a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2249unboximpl() {
        return this.f8536a;
    }
}
