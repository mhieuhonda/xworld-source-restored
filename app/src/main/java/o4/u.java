package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34052b = m5757constructorimpl(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34053a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getZero-YbymL2g, reason: not valid java name */
        public final long m5767getZeroYbymL2g() {
            return u.f34052b;
        }

        public a() {
        }
    }

    public /* synthetic */ u(long j10) {
        this.f34053a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ u m5754boximpl(long j10) {
        return new u(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m5755component1impl(long j10) {
        return m5762getWidthimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m5756component2impl(long j10) {
        return m5761getHeightimpl(j10);
    }

    /* JADX INFO: renamed from: div-YEO4UFw, reason: not valid java name */
    public static final long m5758divYEO4UFw(long j10, int i10) {
        return v.IntSize(m5762getWidthimpl(j10) / i10, m5761getHeightimpl(j10) / i10);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5759equalsimpl(long j10, Object obj) {
        return (obj instanceof u) && j10 == ((u) obj).m5766unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5760equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getHeight-impl, reason: not valid java name */
    public static final int m5761getHeightimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: getWidth-impl, reason: not valid java name */
    public static final int m5762getWidthimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5763hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: times-YEO4UFw, reason: not valid java name */
    public static final long m5764timesYEO4UFw(long j10, int i10) {
        return v.IntSize(m5762getWidthimpl(j10) * i10, m5761getHeightimpl(j10) * i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5765toStringimpl(long j10) {
        return m5762getWidthimpl(j10) + " x " + m5761getHeightimpl(j10);
    }

    public boolean equals(Object obj) {
        return m5759equalsimpl(this.f34053a, obj);
    }

    public int hashCode() {
        return m5763hashCodeimpl(this.f34053a);
    }

    @NotNull
    public String toString() {
        return m5765toStringimpl(this.f34053a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5766unboximpl() {
        return this.f34053a;
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5757constructorimpl(long j10) {
        return j10;
    }
}
