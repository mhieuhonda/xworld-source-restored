package z3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f48082b = g.Offset(0.0f, 0.0f);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f48083c = g.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f48084d = g.Offset(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48085a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getInfinite-F1C5BW0, reason: not valid java name */
        public final long m6861getInfiniteF1C5BW0() {
            return f.f48083c;
        }

        /* JADX INFO: renamed from: getUnspecified-F1C5BW0, reason: not valid java name */
        public final long m6862getUnspecifiedF1C5BW0() {
            return f.f48084d;
        }

        /* JADX INFO: renamed from: getZero-F1C5BW0, reason: not valid java name */
        public final long m6863getZeroF1C5BW0() {
            return f.f48082b;
        }

        public a() {
        }

        /* JADX INFO: renamed from: getInfinite-F1C5BW0$annotations, reason: not valid java name */
        public static /* synthetic */ void m6858getInfiniteF1C5BW0$annotations() {
        }

        /* JADX INFO: renamed from: getUnspecified-F1C5BW0$annotations, reason: not valid java name */
        public static /* synthetic */ void m6859getUnspecifiedF1C5BW0$annotations() {
        }

        /* JADX INFO: renamed from: getZero-F1C5BW0$annotations, reason: not valid java name */
        public static /* synthetic */ void m6860getZeroF1C5BW0$annotations() {
        }
    }

    public /* synthetic */ f(long j10) {
        this.f48085a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ f m6836boximpl(long j10) {
        return new f(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m6837component1impl(long j10) {
        return m6847getXimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m6838component2impl(long j10) {
        return m6848getYimpl(j10);
    }

    /* JADX INFO: renamed from: copy-dBAh8RU, reason: not valid java name */
    public static final long m6840copydBAh8RU(long j10, float f10, float f11) {
        return g.Offset(f10, f11);
    }

    /* JADX INFO: renamed from: copy-dBAh8RU$default, reason: not valid java name */
    public static /* synthetic */ long m6841copydBAh8RU$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m6847getXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m6848getYimpl(j10);
        }
        return m6840copydBAh8RU(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-tuRUvjQ, reason: not valid java name */
    public static final long m6842divtuRUvjQ(long j10, float f10) {
        return g.Offset(m6847getXimpl(j10) / f10, m6848getYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6843equalsimpl(long j10, Object obj) {
        return (obj instanceof f) && j10 == ((f) obj).m6857unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6844equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getDistance-impl, reason: not valid java name */
    public static final float m6845getDistanceimpl(long j10) {
        return (float) Math.sqrt((m6847getXimpl(j10) * m6847getXimpl(j10)) + (m6848getYimpl(j10) * m6848getYimpl(j10)));
    }

    /* JADX INFO: renamed from: getDistanceSquared-impl, reason: not valid java name */
    public static final float m6846getDistanceSquaredimpl(long j10) {
        return (m6847getXimpl(j10) * m6847getXimpl(j10)) + (m6848getYimpl(j10) * m6848getYimpl(j10));
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m6847getXimpl(long j10) {
        if (j10 == f48084d) {
            throw new IllegalStateException("Offset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m6848getYimpl(long j10) {
        if (j10 == f48084d) {
            throw new IllegalStateException("Offset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6849hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isValid-impl, reason: not valid java name */
    public static final boolean m6850isValidimpl(long j10) {
        if (Float.isNaN(m6847getXimpl(j10)) || Float.isNaN(m6848getYimpl(j10))) {
            throw new IllegalStateException("Offset argument contained a NaN value.");
        }
        return true;
    }

    /* JADX INFO: renamed from: minus-MK-Hz9U, reason: not valid java name */
    public static final long m6851minusMKHz9U(long j10, long j11) {
        return g.Offset(m6847getXimpl(j10) - m6847getXimpl(j11), m6848getYimpl(j10) - m6848getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-MK-Hz9U, reason: not valid java name */
    public static final long m6852plusMKHz9U(long j10, long j11) {
        return g.Offset(m6847getXimpl(j10) + m6847getXimpl(j11), m6848getYimpl(j10) + m6848getYimpl(j11));
    }

    /* JADX INFO: renamed from: rem-tuRUvjQ, reason: not valid java name */
    public static final long m6853remtuRUvjQ(long j10, float f10) {
        return g.Offset(m6847getXimpl(j10) % f10, m6848getYimpl(j10) % f10);
    }

    /* JADX INFO: renamed from: times-tuRUvjQ, reason: not valid java name */
    public static final long m6854timestuRUvjQ(long j10, float f10) {
        return g.Offset(m6847getXimpl(j10) * f10, m6848getYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6855toStringimpl(long j10) {
        if (!g.m6866isSpecifiedk4lQ0M(j10)) {
            return "Offset.Unspecified";
        }
        return "Offset(" + c.toStringAsFixed(m6847getXimpl(j10), 1) + ", " + c.toStringAsFixed(m6848getYimpl(j10), 1) + ')';
    }

    /* JADX INFO: renamed from: unaryMinus-F1C5BW0, reason: not valid java name */
    public static final long m6856unaryMinusF1C5BW0(long j10) {
        return g.Offset(-m6847getXimpl(j10), -m6848getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m6843equalsimpl(this.f48085a, obj);
    }

    public int hashCode() {
        return m6849hashCodeimpl(this.f48085a);
    }

    @NotNull
    public String toString() {
        return m6855toStringimpl(this.f48085a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6857unboximpl() {
        return this.f48085a;
    }

    public static /* synthetic */ void getX$annotations() {
    }

    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6839constructorimpl(long j10) {
        return j10;
    }
}
