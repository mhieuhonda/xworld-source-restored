package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34019b = b0.Velocity(0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34020a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getZero-9UxMQ8M, reason: not valid java name */
        public final long m5570getZero9UxMQ8M() {
            return a0.f34019b;
        }

        public a() {
        }

        /* JADX INFO: renamed from: getZero-9UxMQ8M$annotations, reason: not valid java name */
        public static /* synthetic */ void m5569getZero9UxMQ8M$annotations() {
        }
    }

    public /* synthetic */ a0(long j10) {
        this.f34020a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a0 m5550boximpl(long j10) {
        return new a0(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m5551component1impl(long j10) {
        return m5559getXimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m5552component2impl(long j10) {
        return m5560getYimpl(j10);
    }

    /* JADX INFO: renamed from: copy-OhffZ5M, reason: not valid java name */
    public static final long m5554copyOhffZ5M(long j10, float f10, float f11) {
        return b0.Velocity(f10, f11);
    }

    /* JADX INFO: renamed from: copy-OhffZ5M$default, reason: not valid java name */
    public static /* synthetic */ long m5555copyOhffZ5M$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m5559getXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m5560getYimpl(j10);
        }
        return m5554copyOhffZ5M(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-adjELrA, reason: not valid java name */
    public static final long m5556divadjELrA(long j10, float f10) {
        return b0.Velocity(m5559getXimpl(j10) / f10, m5560getYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5557equalsimpl(long j10, Object obj) {
        return (obj instanceof a0) && j10 == ((a0) obj).m5568unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5558equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m5559getXimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m5560getYimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5561hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: minus-AH228Gc, reason: not valid java name */
    public static final long m5562minusAH228Gc(long j10, long j11) {
        return b0.Velocity(m5559getXimpl(j10) - m5559getXimpl(j11), m5560getYimpl(j10) - m5560getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-AH228Gc, reason: not valid java name */
    public static final long m5563plusAH228Gc(long j10, long j11) {
        return b0.Velocity(m5559getXimpl(j10) + m5559getXimpl(j11), m5560getYimpl(j10) + m5560getYimpl(j11));
    }

    /* JADX INFO: renamed from: rem-adjELrA, reason: not valid java name */
    public static final long m5564remadjELrA(long j10, float f10) {
        return b0.Velocity(m5559getXimpl(j10) % f10, m5560getYimpl(j10) % f10);
    }

    /* JADX INFO: renamed from: times-adjELrA, reason: not valid java name */
    public static final long m5565timesadjELrA(long j10, float f10) {
        return b0.Velocity(m5559getXimpl(j10) * f10, m5560getYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5566toStringimpl(long j10) {
        return '(' + m5559getXimpl(j10) + ", " + m5560getYimpl(j10) + ") px/sec";
    }

    /* JADX INFO: renamed from: unaryMinus-9UxMQ8M, reason: not valid java name */
    public static final long m5567unaryMinus9UxMQ8M(long j10) {
        return b0.Velocity(-m5559getXimpl(j10), -m5560getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m5557equalsimpl(this.f34020a, obj);
    }

    public int hashCode() {
        return m5561hashCodeimpl(this.f34020a);
    }

    @NotNull
    public String toString() {
        return m5566toStringimpl(this.f34020a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5568unboximpl() {
        return this.f34020a;
    }

    public static /* synthetic */ void getX$annotations() {
    }

    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5553constructorimpl(long j10) {
        return j10;
    }
}
