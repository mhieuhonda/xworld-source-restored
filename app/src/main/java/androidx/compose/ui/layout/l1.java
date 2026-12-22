package androidx.compose.ui.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f9395b = m1.ScaleFactor(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9396a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-_hLwfpc$annotations, reason: not valid java name */
        public static /* synthetic */ void m3035getUnspecified_hLwfpc$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-_hLwfpc, reason: not valid java name */
        public final long m3036getUnspecified_hLwfpc() {
            return l1.f9395b;
        }

        public a() {
        }
    }

    public /* synthetic */ l1(long j10) {
        this.f9396a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ l1 m3020boximpl(long j10) {
        return new l1(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m3021component1impl(long j10) {
        return m3029getScaleXimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m3022component2impl(long j10) {
        return m3030getScaleYimpl(j10);
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m3023constructorimpl(long j10) {
        return j10;
    }

    /* JADX INFO: renamed from: copy-8GGzs04, reason: not valid java name */
    public static final long m3024copy8GGzs04(long j10, float f10, float f11) {
        return m1.ScaleFactor(f10, f11);
    }

    /* JADX INFO: renamed from: copy-8GGzs04$default, reason: not valid java name */
    public static /* synthetic */ long m3025copy8GGzs04$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m3029getScaleXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m3030getScaleYimpl(j10);
        }
        return m3024copy8GGzs04(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-44nBxM0, reason: not valid java name */
    public static final long m3026div44nBxM0(long j10, float f10) {
        return m1.ScaleFactor(m3029getScaleXimpl(j10) / f10, m3030getScaleYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m3027equalsimpl(long j10, Object obj) {
        return (obj instanceof l1) && j10 == ((l1) obj).m3034unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m3028equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    public static /* synthetic */ void getScaleX$annotations() {
    }

    /* JADX INFO: renamed from: getScaleX-impl, reason: not valid java name */
    public static final float m3029getScaleXimpl(long j10) {
        if (j10 == f9395b) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    public static /* synthetic */ void getScaleY$annotations() {
    }

    /* JADX INFO: renamed from: getScaleY-impl, reason: not valid java name */
    public static final float m3030getScaleYimpl(long j10) {
        if (j10 == f9395b) {
            throw new IllegalStateException("ScaleFactor is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m3031hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: times-44nBxM0, reason: not valid java name */
    public static final long m3032times44nBxM0(long j10, float f10) {
        return m1.ScaleFactor(m3029getScaleXimpl(j10) * f10, m3030getScaleYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m3033toStringimpl(long j10) {
        return "ScaleFactor(" + m1.a(m3029getScaleXimpl(j10)) + ", " + m1.a(m3030getScaleYimpl(j10)) + ')';
    }

    public boolean equals(Object obj) {
        return m3027equalsimpl(this.f9396a, obj);
    }

    public int hashCode() {
        return m3031hashCodeimpl(this.f9396a);
    }

    @NotNull
    public String toString() {
        return m3033toStringimpl(this.f9396a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m3034unboximpl() {
        return this.f9396a;
    }
}
