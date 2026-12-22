package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class e5 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8727b = m2459constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8728c = m2459constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8729a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getEvenOdd-Rg-k1Os, reason: not valid java name */
        public final int m2465getEvenOddRgk1Os() {
            return e5.f8728c;
        }

        /* JADX INFO: renamed from: getNonZero-Rg-k1Os, reason: not valid java name */
        public final int m2466getNonZeroRgk1Os() {
            return e5.f8727b;
        }

        public a() {
        }
    }

    public /* synthetic */ e5(int i10) {
        this.f8729a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ e5 m2458boximpl(int i10) {
        return new e5(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2459constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2460equalsimpl(int i10, Object obj) {
        return (obj instanceof e5) && i10 == ((e5) obj).m2464unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2461equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2462hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2463toStringimpl(int i10) {
        return m2461equalsimpl0(i10, f8727b) ? "NonZero" : m2461equalsimpl0(i10, f8728c) ? "EvenOdd" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2460equalsimpl(this.f8729a, obj);
    }

    public int hashCode() {
        return m2462hashCodeimpl(this.f8729a);
    }

    @NotNull
    public String toString() {
        return m2463toStringimpl(this.f8729a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2464unboximpl() {
        return this.f8729a;
    }
}
