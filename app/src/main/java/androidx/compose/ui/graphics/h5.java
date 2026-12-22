package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class h5 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8747b = m2501constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8748c = m2501constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8749d = m2501constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8750e = m2501constructorimpl(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8751f = m2501constructorimpl(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8752a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDifference-b3I0S0c, reason: not valid java name */
        public final int m2507getDifferenceb3I0S0c() {
            return h5.f8747b;
        }

        /* JADX INFO: renamed from: getIntersect-b3I0S0c, reason: not valid java name */
        public final int m2508getIntersectb3I0S0c() {
            return h5.f8748c;
        }

        /* JADX INFO: renamed from: getReverseDifference-b3I0S0c, reason: not valid java name */
        public final int m2509getReverseDifferenceb3I0S0c() {
            return h5.f8751f;
        }

        /* JADX INFO: renamed from: getUnion-b3I0S0c, reason: not valid java name */
        public final int m2510getUnionb3I0S0c() {
            return h5.f8749d;
        }

        /* JADX INFO: renamed from: getXor-b3I0S0c, reason: not valid java name */
        public final int m2511getXorb3I0S0c() {
            return h5.f8750e;
        }

        public a() {
        }
    }

    public /* synthetic */ h5(int i10) {
        this.f8752a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ h5 m2500boximpl(int i10) {
        return new h5(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2501constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2502equalsimpl(int i10, Object obj) {
        return (obj instanceof h5) && i10 == ((h5) obj).m2506unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2503equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2504hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2505toStringimpl(int i10) {
        return m2503equalsimpl0(i10, f8747b) ? "Difference" : m2503equalsimpl0(i10, f8748c) ? "Intersect" : m2503equalsimpl0(i10, f8749d) ? "Union" : m2503equalsimpl0(i10, f8750e) ? "Xor" : m2503equalsimpl0(i10, f8751f) ? "ReverseDifference" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2502equalsimpl(this.f8752a, obj);
    }

    public int hashCode() {
        return m2504hashCodeimpl(this.f8752a);
    }

    @NotNull
    public String toString() {
        return m2505toStringimpl(this.f8752a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2506unboximpl() {
        return this.f8752a;
    }
}
