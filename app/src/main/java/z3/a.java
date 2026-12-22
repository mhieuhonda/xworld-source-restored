package z3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    @NotNull
    public static final C0715a Companion = new C0715a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f48076b = b.CornerRadius$default(0.0f, 0.0f, 2, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f48077a;

    /* JADX INFO: renamed from: z3.a$a, reason: collision with other inner class name */
    public static final class C0715a {
        public /* synthetic */ C0715a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getZero-kKHJgLs, reason: not valid java name */
        public final long m6832getZerokKHJgLs() {
            return a.f48076b;
        }

        public C0715a() {
        }

        /* JADX INFO: renamed from: getZero-kKHJgLs$annotations, reason: not valid java name */
        public static /* synthetic */ void m6831getZerokKHJgLs$annotations() {
        }
    }

    public /* synthetic */ a(long j10) {
        this.f48077a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ a m6813boximpl(long j10) {
        return new a(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final float m6814component1impl(long j10) {
        return m6822getXimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final float m6815component2impl(long j10) {
        return m6823getYimpl(j10);
    }

    /* JADX INFO: renamed from: copy-OHQCggk, reason: not valid java name */
    public static final long m6817copyOHQCggk(long j10, float f10, float f11) {
        return b.CornerRadius(f10, f11);
    }

    /* JADX INFO: renamed from: copy-OHQCggk$default, reason: not valid java name */
    public static /* synthetic */ long m6818copyOHQCggk$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m6822getXimpl(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m6823getYimpl(j10);
        }
        return m6817copyOHQCggk(j10, f10, f11);
    }

    /* JADX INFO: renamed from: div-Bz7bX_o, reason: not valid java name */
    public static final long m6819divBz7bX_o(long j10, float f10) {
        return b.CornerRadius(m6822getXimpl(j10) / f10, m6823getYimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m6820equalsimpl(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).m6830unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m6821equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final float m6822getXimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 >> 32));
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final float m6823getYimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m6824hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: minus-vF7b-mM, reason: not valid java name */
    public static final long m6825minusvF7bmM(long j10, long j11) {
        return b.CornerRadius(m6822getXimpl(j10) - m6822getXimpl(j11), m6823getYimpl(j10) - m6823getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-vF7b-mM, reason: not valid java name */
    public static final long m6826plusvF7bmM(long j10, long j11) {
        return b.CornerRadius(m6822getXimpl(j10) + m6822getXimpl(j11), m6823getYimpl(j10) + m6823getYimpl(j11));
    }

    /* JADX INFO: renamed from: times-Bz7bX_o, reason: not valid java name */
    public static final long m6827timesBz7bX_o(long j10, float f10) {
        return b.CornerRadius(m6822getXimpl(j10) * f10, m6823getYimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m6828toStringimpl(long j10) {
        if (m6822getXimpl(j10) == m6823getYimpl(j10)) {
            return "CornerRadius.circular(" + c.toStringAsFixed(m6822getXimpl(j10), 1) + ')';
        }
        return "CornerRadius.elliptical(" + c.toStringAsFixed(m6822getXimpl(j10), 1) + ", " + c.toStringAsFixed(m6823getYimpl(j10), 1) + ')';
    }

    /* JADX INFO: renamed from: unaryMinus-kKHJgLs, reason: not valid java name */
    public static final long m6829unaryMinuskKHJgLs(long j10) {
        return b.CornerRadius(-m6822getXimpl(j10), -m6823getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m6820equalsimpl(this.f48077a, obj);
    }

    public int hashCode() {
        return m6824hashCodeimpl(this.f48077a);
    }

    @NotNull
    public String toString() {
        return m6828toStringimpl(this.f48077a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m6830unboximpl() {
        return this.f48077a;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    public static /* synthetic */ void getX$annotations() {
    }

    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m6816constructorimpl(long j10) {
        return j10;
    }
}
