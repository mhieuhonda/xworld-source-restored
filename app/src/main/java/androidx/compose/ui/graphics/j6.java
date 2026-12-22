package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j6 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8813b = m2630constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8814c = m2630constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8815d = m2630constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8816a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getTriangleFan-c2xauaI, reason: not valid java name */
        public final int m2636getTriangleFanc2xauaI() {
            return j6.f8815d;
        }

        /* JADX INFO: renamed from: getTriangleStrip-c2xauaI, reason: not valid java name */
        public final int m2637getTriangleStripc2xauaI() {
            return j6.f8814c;
        }

        /* JADX INFO: renamed from: getTriangles-c2xauaI, reason: not valid java name */
        public final int m2638getTrianglesc2xauaI() {
            return j6.f8813b;
        }

        public a() {
        }
    }

    public /* synthetic */ j6(int i10) {
        this.f8816a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ j6 m2629boximpl(int i10) {
        return new j6(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2630constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2631equalsimpl(int i10, Object obj) {
        return (obj instanceof j6) && i10 == ((j6) obj).m2635unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2632equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2633hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2634toStringimpl(int i10) {
        return m2632equalsimpl0(i10, f8813b) ? "Triangles" : m2632equalsimpl0(i10, f8814c) ? "TriangleStrip" : m2632equalsimpl0(i10, f8815d) ? "TriangleFan" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2631equalsimpl(this.f8816a, obj);
    }

    public int hashCode() {
        return m2633hashCodeimpl(this.f8816a);
    }

    @NotNull
    public String toString() {
        return m2634toStringimpl(this.f8816a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2635unboximpl() {
        return this.f8816a;
    }
}
