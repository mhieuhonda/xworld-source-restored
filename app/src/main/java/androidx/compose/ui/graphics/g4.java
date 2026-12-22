package androidx.compose.ui.graphics;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class g4 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8742b = m2486constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8743c = m2486constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8744d = m2486constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8745a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAuto--NrFUSI, reason: not valid java name */
        public final int m2492getAutoNrFUSI() {
            return g4.f8742b;
        }

        /* JADX INFO: renamed from: getModulateAlpha--NrFUSI, reason: not valid java name */
        public final int m2493getModulateAlphaNrFUSI() {
            return g4.f8744d;
        }

        /* JADX INFO: renamed from: getOffscreen--NrFUSI, reason: not valid java name */
        public final int m2494getOffscreenNrFUSI() {
            return g4.f8743c;
        }

        public a() {
        }
    }

    public /* synthetic */ g4(int i10) {
        this.f8745a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ g4 m2485boximpl(int i10) {
        return new g4(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2486constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2487equalsimpl(int i10, Object obj) {
        return (obj instanceof g4) && i10 == ((g4) obj).m2491unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2488equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2489hashCodeimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2490toStringimpl(int i10) {
        return "CompositingStrategy(value=" + i10 + ')';
    }

    public boolean equals(Object obj) {
        return m2487equalsimpl(this.f8745a, obj);
    }

    public int hashCode() {
        return m2489hashCodeimpl(this.f8745a);
    }

    public String toString() {
        return m2490toStringimpl(this.f8745a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2491unboximpl() {
        return this.f8745a;
    }
}
