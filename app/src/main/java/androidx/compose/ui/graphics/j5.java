package androidx.compose.ui.graphics;

import com.alphawallet.app.C;
import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j5 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8809b = m2620constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8810c = m2620constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8811d = m2620constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8812a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getLines-r_lszbg, reason: not valid java name */
        public final int m2626getLinesr_lszbg() {
            return j5.f8810c;
        }

        /* JADX INFO: renamed from: getPoints-r_lszbg, reason: not valid java name */
        public final int m2627getPointsr_lszbg() {
            return j5.f8809b;
        }

        /* JADX INFO: renamed from: getPolygon-r_lszbg, reason: not valid java name */
        public final int m2628getPolygonr_lszbg() {
            return j5.f8811d;
        }

        public a() {
        }
    }

    public /* synthetic */ j5(int i10) {
        this.f8812a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ j5 m2619boximpl(int i10) {
        return new j5(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2620constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2621equalsimpl(int i10, Object obj) {
        return (obj instanceof j5) && i10 == ((j5) obj).m2625unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2622equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2623hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2624toStringimpl(int i10) {
        return m2622equalsimpl0(i10, f8809b) ? "Points" : m2622equalsimpl0(i10, f8810c) ? "Lines" : m2622equalsimpl0(i10, f8811d) ? C.POLYGON_NETWORK : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2621equalsimpl(this.f8812a, obj);
    }

    public int hashCode() {
        return m2623hashCodeimpl(this.f8812a);
    }

    @NotNull
    public String toString() {
        return m2624toStringimpl(this.f8812a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2625unboximpl() {
        return this.f8812a;
    }
}
