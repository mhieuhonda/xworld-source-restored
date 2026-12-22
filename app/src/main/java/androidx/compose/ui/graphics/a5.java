package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a5 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8586b = m2289constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8587c = m2289constructorimpl(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8588a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getFill-TiuSbCo, reason: not valid java name */
        public final int m2295getFillTiuSbCo() {
            return a5.f8586b;
        }

        /* JADX INFO: renamed from: getStroke-TiuSbCo, reason: not valid java name */
        public final int m2296getStrokeTiuSbCo() {
            return a5.f8587c;
        }

        public a() {
        }
    }

    public /* synthetic */ a5(int i10) {
        this.f8588a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a5 m2288boximpl(int i10) {
        return new a5(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2289constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2290equalsimpl(int i10, Object obj) {
        return (obj instanceof a5) && i10 == ((a5) obj).m2294unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2291equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2292hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2293toStringimpl(int i10) {
        return m2291equalsimpl0(i10, f8586b) ? "Fill" : m2291equalsimpl0(i10, f8587c) ? "Stroke" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2290equalsimpl(this.f8588a, obj);
    }

    public int hashCode() {
        return m2292hashCodeimpl(this.f8588a);
    }

    @NotNull
    public String toString() {
        return m2293toStringimpl(this.f8588a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2294unboximpl() {
        return this.f8588a;
    }
}
