package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34045b = r.IntOffset(0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34046a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getZero-nOcc-ac, reason: not valid java name */
        public final long m5730getZeronOccac() {
            return q.f34045b;
        }

        public a() {
        }
    }

    public /* synthetic */ q(long j10) {
        this.f34046a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ q m5711boximpl(long j10) {
        return new q(j10);
    }

    /* JADX INFO: renamed from: component1-impl, reason: not valid java name */
    public static final int m5712component1impl(long j10) {
        return m5720getXimpl(j10);
    }

    /* JADX INFO: renamed from: component2-impl, reason: not valid java name */
    public static final int m5713component2impl(long j10) {
        return m5721getYimpl(j10);
    }

    /* JADX INFO: renamed from: copy-iSbpLlY, reason: not valid java name */
    public static final long m5715copyiSbpLlY(long j10, int i10, int i11) {
        return r.IntOffset(i10, i11);
    }

    /* JADX INFO: renamed from: copy-iSbpLlY$default, reason: not valid java name */
    public static /* synthetic */ long m5716copyiSbpLlY$default(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = m5720getXimpl(j10);
        }
        if ((i12 & 2) != 0) {
            i11 = m5721getYimpl(j10);
        }
        return m5715copyiSbpLlY(j10, i10, i11);
    }

    /* JADX INFO: renamed from: div-Bjo55l4, reason: not valid java name */
    public static final long m5717divBjo55l4(long j10, float f10) {
        return r.IntOffset(vb.d.roundToInt(m5720getXimpl(j10) / f10), vb.d.roundToInt(m5721getYimpl(j10) / f10));
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5718equalsimpl(long j10, Object obj) {
        return (obj instanceof q) && j10 == ((q) obj).m5729unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5719equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getX-impl, reason: not valid java name */
    public static final int m5720getXimpl(long j10) {
        return (int) (j10 >> 32);
    }

    /* JADX INFO: renamed from: getY-impl, reason: not valid java name */
    public static final int m5721getYimpl(long j10) {
        return (int) (j10 & 4294967295L);
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5722hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: minus-qkQi6aY, reason: not valid java name */
    public static final long m5723minusqkQi6aY(long j10, long j11) {
        return r.IntOffset(m5720getXimpl(j10) - m5720getXimpl(j11), m5721getYimpl(j10) - m5721getYimpl(j11));
    }

    /* JADX INFO: renamed from: plus-qkQi6aY, reason: not valid java name */
    public static final long m5724plusqkQi6aY(long j10, long j11) {
        return r.IntOffset(m5720getXimpl(j10) + m5720getXimpl(j11), m5721getYimpl(j10) + m5721getYimpl(j11));
    }

    /* JADX INFO: renamed from: rem-Bjo55l4, reason: not valid java name */
    public static final long m5725remBjo55l4(long j10, int i10) {
        return r.IntOffset(m5720getXimpl(j10) % i10, m5721getYimpl(j10) % i10);
    }

    /* JADX INFO: renamed from: times-Bjo55l4, reason: not valid java name */
    public static final long m5726timesBjo55l4(long j10, float f10) {
        return r.IntOffset(vb.d.roundToInt(m5720getXimpl(j10) * f10), vb.d.roundToInt(m5721getYimpl(j10) * f10));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5727toStringimpl(long j10) {
        return '(' + m5720getXimpl(j10) + ", " + m5721getYimpl(j10) + ')';
    }

    /* JADX INFO: renamed from: unaryMinus-nOcc-ac, reason: not valid java name */
    public static final long m5728unaryMinusnOccac(long j10) {
        return r.IntOffset(-m5720getXimpl(j10), -m5721getYimpl(j10));
    }

    public boolean equals(Object obj) {
        return m5718equalsimpl(this.f34046a, obj);
    }

    public int hashCode() {
        return m5722hashCodeimpl(this.f34046a);
    }

    @NotNull
    public String toString() {
        return m5727toStringimpl(this.f34046a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5729unboximpl() {
        return this.f34046a;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    public static /* synthetic */ void getX$annotations() {
    }

    public static /* synthetic */ void getY$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5714constructorimpl(long j10) {
        return j10;
    }
}
