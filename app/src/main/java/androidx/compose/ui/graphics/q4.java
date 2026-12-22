package androidx.compose.ui.graphics;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class q4 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f8845b = m2693constructorimpl(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8846c = m2693constructorimpl(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f8847d = m2693constructorimpl(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f8848e = m2693constructorimpl(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f8849f = m2693constructorimpl(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8850a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getAlpha8-_sVssgQ, reason: not valid java name */
        public final int m2699getAlpha8_sVssgQ() {
            return q4.f8846c;
        }

        /* JADX INFO: renamed from: getArgb8888-_sVssgQ, reason: not valid java name */
        public final int m2700getArgb8888_sVssgQ() {
            return q4.f8845b;
        }

        /* JADX INFO: renamed from: getF16-_sVssgQ, reason: not valid java name */
        public final int m2701getF16_sVssgQ() {
            return q4.f8848e;
        }

        /* JADX INFO: renamed from: getGpu-_sVssgQ, reason: not valid java name */
        public final int m2702getGpu_sVssgQ() {
            return q4.f8849f;
        }

        /* JADX INFO: renamed from: getRgb565-_sVssgQ, reason: not valid java name */
        public final int m2703getRgb565_sVssgQ() {
            return q4.f8847d;
        }

        public a() {
        }
    }

    public /* synthetic */ q4(int i10) {
        this.f8850a = i10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ q4 m2692boximpl(int i10) {
        return new q4(i10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static int m2693constructorimpl(int i10) {
        return i10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2694equalsimpl(int i10, Object obj) {
        return (obj instanceof q4) && i10 == ((q4) obj).m2698unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2695equalsimpl0(int i10, int i11) {
        return i10 == i11;
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2696hashCodeimpl(int i10) {
        return i10;
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2697toStringimpl(int i10) {
        return m2695equalsimpl0(i10, f8845b) ? "Argb8888" : m2695equalsimpl0(i10, f8846c) ? "Alpha8" : m2695equalsimpl0(i10, f8847d) ? "Rgb565" : m2695equalsimpl0(i10, f8848e) ? "F16" : m2695equalsimpl0(i10, f8849f) ? "Gpu" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2694equalsimpl(this.f8850a, obj);
    }

    public final int getValue() {
        return this.f8850a;
    }

    public int hashCode() {
        return m2696hashCodeimpl(this.f8850a);
    }

    @NotNull
    public String toString() {
        return m2697toStringimpl(this.f8850a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m2698unboximpl() {
        return this.f8850a;
    }
}
