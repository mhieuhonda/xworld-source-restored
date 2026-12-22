package z3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f48101b = m.Size(0.0f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f48102c = m.Size(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48103a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-NH-jbRc, reason: not valid java name */
        public final long m6924getUnspecifiedNHjbRc() {
            return l.f48102c;
        }

        /* JADX INFO: renamed from: getZero-NH-jbRc, reason: not valid java name */
        public final long m6925getZeroNHjbRc() {
            return l.f48101b;
        }

        public a() {
        }

        /* JADX INFO: renamed from: getUnspecified-NH-jbRc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6922getUnspecifiedNHjbRc$annotations() {
        }

        /* JADX INFO: renamed from: getZero-NH-jbRc$annotations, reason: not valid java name */
        public static /* synthetic */ void m6923getZeroNHjbRc$annotations() {
        }
    }

    public /* synthetic */ l(long j10) {
        this.f48103a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ l m6904boximpl(long j10) {
        return new l(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m6905component1impl(long j10) {
        return m6916getWidthimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m6906component2impl(long j10) {
        return m6913getHeightimpl(j10);
    }

    /* JADX INFO: renamed from: copy-xjbvk4A, reason: not valid java name */
    public static final long m6908copyxjbvk4A(long j10, float f10, float f11) {
        return m.Size(f10, f11);
    }

    /* JADX INFO: renamed from: copy-xjbvk4A$default, reason: not valid java name */
    public static /* synthetic */ long m6909copyxjbvk4A$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m6916getWidthimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m6913getHeightimpl(j10);
        }
        return m6908copyxjbvk4A(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-7Ah8Wj8, reason: not valid java name */
    public static final long m6910div7Ah8Wj8(long j10, float f10) {
        return m.Size(m6916getWidthimpl(j10) / f10, m6913getHeightimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6911equalsimpl(long j10, Object obj) {
        return (obj instanceof l) && j10 == ((l) obj).m6921unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6912equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final float m6913getHeightimpl(long j10) {
        if (j10 == f48102c) {
            throw new IllegalStateException("Size is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: getMaxDimension-impl, reason: not valid java name */
    public static final float m6914getMaxDimensionimpl(long j10) {
        return Math.max(Math.abs(m6916getWidthimpl(j10)), Math.abs(m6913getHeightimpl(j10)));
    }

    /* JADX INFO: renamed from: getMinDimension-impl, reason: not valid java name */
    public static final float m6915getMinDimensionimpl(long j10) {
        return Math.min(Math.abs(m6916getWidthimpl(j10)), Math.abs(m6913getHeightimpl(j10)));
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final float m6916getWidthimpl(long j10) {
        if (j10 == f48102c) {
            throw new IllegalStateException("Size is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6917hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isEmpty-impl, reason: not valid java name */
    public static final boolean m6918isEmptyimpl(long j10) {
        return m6916getWidthimpl(j10) <= 0.0f || m6913getHeightimpl(j10) <= 0.0f;
    }

    /* JADX INFO: renamed from: times-7Ah8Wj8, reason: not valid java name */
    public static final long m6919times7Ah8Wj8(long j10, float f10) {
        return m.Size(m6916getWidthimpl(j10) * f10, m6913getHeightimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6920toStringimpl(long j10) {
        if (j10 == Companion.m6924getUnspecifiedNHjbRc()) {
            return "Size.Unspecified";
        }
        return "Size(" + c.toStringAsFixed(m6916getWidthimpl(j10), 1) + ", " + c.toStringAsFixed(m6913getHeightimpl(j10), 1) + ')';
    }

    public boolean equals(Object obj) {
        return m6911equalsimpl(this.f48103a, obj);
    }

    public int hashCode() {
        return m6917hashCodeimpl(this.f48103a);
    }

    @NotNull
    public String toString() {
        return m6920toStringimpl(this.f48103a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6921unboximpl() {
        return this.f48103a;
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getMaxDimension$annotations() {
    }

    public static /* synthetic */ void getMinDimension$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6907constructorimpl(long j10) {
        return j10;
    }
}
