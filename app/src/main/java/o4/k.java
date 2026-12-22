package o4;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import o4.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    @NotNull
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f34034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f34035c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f34036a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: getUnspecified-RKDOV3M, reason: not valid java name */
        public final long m5672getUnspecifiedRKDOV3M() {
            return k.f34035c;
        }

        /* JADX INFO: renamed from: getZero-RKDOV3M, reason: not valid java name */
        public final long m5673getZeroRKDOV3M() {
            return k.f34034b;
        }

        public a() {
        }
    }

    static {
        float f10 = 0;
        f34034b = j.m5623DpOffsetYgX7TsA(i.m5602constructorimpl(f10), i.m5602constructorimpl(f10));
        i.a aVar = i.Companion;
        f34035c = j.m5623DpOffsetYgX7TsA(aVar.m5622getUnspecifiedD9Ej5fM(), aVar.m5622getUnspecifiedD9Ej5fM());
    }

    public /* synthetic */ k(long j10) {
        this.f34036a = j10;
    }

    /* JADX INFO: renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ k m5657boximpl(long j10) {
        return new k(j10);
    }

    /* JADX INFO: renamed from: copy-tPigGR8, reason: not valid java name */
    public static final long m5659copytPigGR8(long j10, float f10, float f11) {
        return j.m5623DpOffsetYgX7TsA(f10, f11);
    }

    /* JADX INFO: renamed from: copy-tPigGR8$default, reason: not valid java name */
    public static /* synthetic */ long m5660copytPigGR8$default(long j10, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = m5663getXD9Ej5fM(j10);
        }
        if ((i10 & 2) != 0) {
            f11 = m5665getYD9Ej5fM(j10);
        }
        return m5659copytPigGR8(j10, f10, f11);
    }

    /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
    public static boolean m5661equalsimpl(long j10, Object obj) {
        return (obj instanceof k) && j10 == ((k) obj).m5671unboximpl();
    }

    /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m5662equalsimpl0(long j10, long j11) {
        return j10 == j11;
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM, reason: not valid java name */
    public static final float m5663getXD9Ej5fM(long j10) {
        if (j10 == f34035c) {
            throw new IllegalStateException("DpOffset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return i.m5602constructorimpl(Float.intBitsToFloat((int) (j10 >> 32)));
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM, reason: not valid java name */
    public static final float m5665getYD9Ej5fM(long j10) {
        if (j10 == f34035c) {
            throw new IllegalStateException("DpOffset is unspecified");
        }
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return i.m5602constructorimpl(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
    public static int m5667hashCodeimpl(long j10) {
        return a2.k.a(j10);
    }

    /* JADX INFO: renamed from: minus-CB-Mgk4, reason: not valid java name */
    public static final long m5668minusCBMgk4(long j10, long j11) {
        return j.m5623DpOffsetYgX7TsA(i.m5602constructorimpl(m5663getXD9Ej5fM(j10) - m5663getXD9Ej5fM(j11)), i.m5602constructorimpl(m5665getYD9Ej5fM(j10) - m5665getYD9Ej5fM(j11)));
    }

    /* JADX INFO: renamed from: plus-CB-Mgk4, reason: not valid java name */
    public static final long m5669plusCBMgk4(long j10, long j11) {
        return j.m5623DpOffsetYgX7TsA(i.m5602constructorimpl(m5663getXD9Ej5fM(j10) + m5663getXD9Ej5fM(j11)), i.m5602constructorimpl(m5665getYD9Ej5fM(j10) + m5665getYD9Ej5fM(j11)));
    }

    @NotNull
    /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
    public static String m5670toStringimpl(long j10) {
        if (j10 == Companion.m5672getUnspecifiedRKDOV3M()) {
            return "DpOffset.Unspecified";
        }
        return '(' + ((Object) i.m5613toStringimpl(m5663getXD9Ej5fM(j10))) + ", " + ((Object) i.m5613toStringimpl(m5665getYD9Ej5fM(j10))) + ')';
    }

    public boolean equals(Object obj) {
        return m5661equalsimpl(this.f34036a, obj);
    }

    public int hashCode() {
        return m5667hashCodeimpl(this.f34036a);
    }

    @NotNull
    public String toString() {
        return m5670toStringimpl(this.f34036a);
    }

    /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ long m5671unboximpl() {
        return this.f34036a;
    }

    public static /* synthetic */ void getPackedValue$annotations() {
    }

    /* JADX INFO: renamed from: getX-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5664getXD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: getY-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m5666getYD9Ej5fM$annotations() {
    }

    /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
    public static long m5658constructorimpl(long j10) {
        return j10;
    }
}
