package androidx.compose.material3;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b4 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f7343b = m1558constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f7344c = m1558constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7345a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getHorizontal-QJTpgSE, reason: not valid java name */
        public final int m1564getHorizontalQJTpgSE() {
            return b4.f7343b;
        }

        /* JADX INFO: renamed from: getVertical-QJTpgSE, reason: not valid java name */
        public final int m1565getVerticalQJTpgSE() {
            return b4.f7344c;
        }

        public a() {
        }
    }

    public /* synthetic */ b4(int i10) {
        this.f7345a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b4 m1557boximpl(int i10) {
        return new b4(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m1558constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m1559equalsimpl(int i10, Object obj) {
        return (obj instanceof b4) && i10 == ((b4) obj).m1563unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m1560equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m1561hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m1562toStringimpl(int i10) {
        return m1560equalsimpl0(i10, f7343b) ? "Horizontal" : m1560equalsimpl0(i10, f7344c) ? "Vertical" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m1559equalsimpl(this.f7345a, obj);
    }

    public int hashCode() {
        return m1561hashCodeimpl(this.f7345a);
    }

    @NotNull
    public String toString() {
        return m1562toStringimpl(this.f7345a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m1563unboximpl() {
        return this.f7345a;
    }
}
