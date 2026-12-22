package androidx.compose.ui.graphics.colorspace;

import com.facebook.internal.AnalyticsEvents;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f8643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f8644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f8645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f8646e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f8647a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getCmyk-xdoWZVw, reason: not valid java name */
        public final long m2394getCmykxdoWZVw() {
            return b.f8646e;
        }

        /* JADX INFO: renamed from: getLab-xdoWZVw, reason: not valid java name */
        public final long m2395getLabxdoWZVw() {
            return b.f8645d;
        }

        /* JADX INFO: renamed from: getRgb-xdoWZVw, reason: not valid java name */
        public final long m2396getRgbxdoWZVw() {
            return b.f8643b;
        }

        /* JADX INFO: renamed from: getXyz-xdoWZVw, reason: not valid java name */
        public final long m2397getXyzxdoWZVw() {
            return b.f8644c;
        }

        public a() {
        }
    }

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f8643b = m2387constructorimpl((((long) 0) & 4294967295L) | j11);
        f8644c = m2387constructorimpl((((long) 1) & 4294967295L) | j11);
        f8645d = m2387constructorimpl(j11 | (((long) 2) & 4294967295L));
        f8646e = m2387constructorimpl((j10 & 4294967295L) | (((long) 4) << 32));
    }

    public /* synthetic */ b(long j10) {
        this.f8647a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ b m2386boximpl(long j10) {
        return new b(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m2387constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m2388equalsimpl(long j10, Object obj) {
        return (obj instanceof b) && j10 == ((b) obj).m2393unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m2389equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getComponentCount$annotations() {
    }

    /* JADX INFO: renamed from: getComponentCount-impl, reason: not valid java name */
    public static final int m2390getComponentCountimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m2391hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m2392toStringimpl(long j10) {
        return m2389equalsimpl0(j10, f8643b) ? "Rgb" : m2389equalsimpl0(j10, f8644c) ? "Xyz" : m2389equalsimpl0(j10, f8645d) ? "Lab" : m2389equalsimpl0(j10, f8646e) ? "Cmyk" : AnalyticsEvents.PARAMETER_DIALOG_OUTCOME_VALUE_UNKNOWN;
    }

    public boolean equals(Object obj) {
        return m2388equalsimpl(this.f8647a, obj);
    }

    public int hashCode() {
        return m2391hashCodeimpl(this.f8647a);
    }

    @NotNull
    public String toString() {
        return m2392toStringimpl(this.f8647a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m2393unboximpl() {
        return this.f8647a;
    }
}
