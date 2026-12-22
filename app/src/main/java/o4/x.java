package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import o4.z;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public final class x {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final z[] f34055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f34056c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34057a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final z[] getTextUnitTypes$ui_unit_release() {
            return x.f34055b;
        }

        /* JADX INFO: renamed from: getUnspecified-XSAIIZE, reason: not valid java name */
        public final long m5794getUnspecifiedXSAIIZE() {
            return x.f34056c;
        }

        public a() {
        }

        /* JADX INFO: renamed from: getUnspecified-XSAIIZE$annotations, reason: not valid java name */
        public static /* synthetic */ void m5793getUnspecifiedXSAIIZE$annotations() {
        }
    }

    static {
        z.a aVar = z.Companion;
        f34055b = new z[]{z.m5808boximpl(aVar.m5817getUnspecifiedUIouoOA()), z.m5808boximpl(aVar.m5816getSpUIouoOA()), z.m5808boximpl(aVar.m5815getEmUIouoOA())};
        f34056c = y.pack(0L, Float.NaN);
    }

    public /* synthetic */ x(long j10) {
        this.f34057a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ x m5773boximpl(long j10) {
        return new x(j10);
    }

    /* JADX INFO: renamed from: compareTo--R2X_6o, reason: not valid java name */
    public static final int m5774compareToR2X_6o(long j10, long j11) {
        y.m5797checkArithmeticNB67dxo(j10, j11);
        return Float.compare(m5783getValueimpl(j10), m5783getValueimpl(j11));
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m5777divkPz2Gy4(long j10, float f10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), m5783getValueimpl(j10) / f10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5779equalsimpl(long j10, Object obj) {
        return (obj instanceof x) && j10 == ((x) obj).m5792unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5780equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getRawType-impl, reason: not valid java name */
    public static final long m5781getRawTypeimpl(long j10) {
        return j10 & 1095216660480L;
    }

    /* JADX INFO: renamed from: getType-UIouoOA, reason: not valid java name */
    public static final long m5782getTypeUIouoOA(long j10) {
        return f34055b[(int) (m5781getRawTypeimpl(j10) >>> 32)].m5814unboximpl();
    }

    /* JADX INFO: renamed from: getValue-impl, reason: not valid java name */
    public static final float m5783getValueimpl(long j10) {
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return Float.intBitsToFloat((int) (j10 & 4294967295L));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5784hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: isEm-impl, reason: not valid java name */
    public static final boolean m5785isEmimpl(long j10) {
        return m5781getRawTypeimpl(j10) == IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT;
    }

    /* JADX INFO: renamed from: isSp-impl, reason: not valid java name */
    public static final boolean m5786isSpimpl(long j10) {
        return m5781getRawTypeimpl(j10) == IjkMediaMeta.AV_CH_WIDE_RIGHT;
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m5788timeskPz2Gy4(long j10, float f10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), m5783getValueimpl(j10) * f10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5790toStringimpl(long j10) {
        long jM5782getTypeUIouoOA = m5782getTypeUIouoOA(j10);
        z.a aVar = z.Companion;
        if (z.m5811equalsimpl0(jM5782getTypeUIouoOA, aVar.m5817getUnspecifiedUIouoOA())) {
            return "Unspecified";
        }
        if (z.m5811equalsimpl0(jM5782getTypeUIouoOA, aVar.m5816getSpUIouoOA())) {
            return m5783getValueimpl(j10) + ".sp";
        }
        if (!z.m5811equalsimpl0(jM5782getTypeUIouoOA, aVar.m5815getEmUIouoOA())) {
            return "Invalid";
        }
        return m5783getValueimpl(j10) + ".em";
    }

    /* JADX INFO: renamed from: unaryMinus-XSAIIZE, reason: not valid java name */
    public static final long m5791unaryMinusXSAIIZE(long j10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), -m5783getValueimpl(j10));
    }

    public boolean equals(Object obj) {
        return m5779equalsimpl(this.f34057a, obj);
    }

    public int hashCode() {
        return m5784hashCodeimpl(this.f34057a);
    }

    @NotNull
    public String toString() {
        return m5790toStringimpl(this.f34057a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5792unboximpl() {
        return this.f34057a;
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m5776divkPz2Gy4(long j10, double d10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), (float) (((double) m5783getValueimpl(j10)) / d10));
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m5787timeskPz2Gy4(long j10, double d10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), (float) (((double) m5783getValueimpl(j10)) * d10));
    }

    /* JADX INFO: renamed from: div-kPz2Gy4, reason: not valid java name */
    public static final long m5778divkPz2Gy4(long j10, int i10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), m5783getValueimpl(j10) / i10);
    }

    /* JADX INFO: renamed from: times-kPz2Gy4, reason: not valid java name */
    public static final long m5789timeskPz2Gy4(long j10, int i10) {
        y.m5796checkArithmeticR2X_6o(j10);
        return y.pack(m5781getRawTypeimpl(j10), m5783getValueimpl(j10) * i10);
    }

    public static /* synthetic */ void getRawType$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5775constructorimpl(long j10) {
        return j10;
    }
}
