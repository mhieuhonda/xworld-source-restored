package androidx.compose.material3;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class n1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7614b = m1782constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7615c = m1782constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f7616d = m1782constructorimpl(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7617a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEndDateInput-J2x2o4M, reason: not valid java name */
        public final int m1788getEndDateInputJ2x2o4M() {
            return n1.f7616d;
        }

        /* JADX INFO: renamed from: getSingleDateInput-J2x2o4M, reason: not valid java name */
        public final int m1789getSingleDateInputJ2x2o4M() {
            return n1.f7614b;
        }

        /* JADX INFO: renamed from: getStartDateInput-J2x2o4M, reason: not valid java name */
        public final int m1790getStartDateInputJ2x2o4M() {
            return n1.f7615c;
        }

        public a() {
        }
    }

    public /* synthetic */ n1(int i10) {
        this.f7617a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ n1 m1781boximpl(int i10) {
        return new n1(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1782constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1783equalsimpl(int i10, Object obj) {
        return (obj instanceof n1) && i10 == ((n1) obj).m1787unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1784equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1785hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1786toStringimpl(int i10) {
        return m1784equalsimpl0(i10, f7614b) ? "SingleDateInput" : m1784equalsimpl0(i10, f7615c) ? "StartDateInput" : m1784equalsimpl0(i10, f7616d) ? "EndDateInput" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m1783equalsimpl(this.f7617a, obj);
    }

    public int hashCode() {
        return m1785hashCodeimpl(this.f7617a);
    }

    @NotNull
    public String toString() {
        return m1786toStringimpl(this.f7617a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1787unboximpl() {
        return this.f7617a;
    }
}
