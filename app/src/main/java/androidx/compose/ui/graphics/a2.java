package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a2 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8583b = m2280constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8584c = m2280constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8585a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getDifference-rtfAjoo, reason: not valid java name */
        public final int m2286getDifferencertfAjoo() {
            return a2.f8583b;
        }

        /* JADX INFO: renamed from: getIntersect-rtfAjoo, reason: not valid java name */
        public final int m2287getIntersectrtfAjoo() {
            return a2.f8584c;
        }

        public a() {
        }
    }

    public /* synthetic */ a2(int i10) {
        this.f8585a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a2 m2279boximpl(int i10) {
        return new a2(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2280constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2281equalsimpl(int i10, Object obj) {
        return (obj instanceof a2) && i10 == ((a2) obj).m2285unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2282equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2283hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2284toStringimpl(int i10) {
        return m2282equalsimpl0(i10, f8583b) ? "Difference" : m2282equalsimpl0(i10, f8584c) ? "Intersect" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2281equalsimpl(this.f8585a, obj);
    }

    public int hashCode() {
        return m2283hashCodeimpl(this.f8585a);
    }

    @NotNull
    public String toString() {
        return m2284toStringimpl(this.f8585a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2285unboximpl() {
        return this.f8585a;
    }
}
