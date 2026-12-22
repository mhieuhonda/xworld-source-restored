package o4;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j {
    /* JADX INFO: renamed from: DpOffset-YgX7TsA, reason: not valid java name */
    public static final long m5623DpOffsetYgX7TsA(float f10, float f11) {
        return k.m5658constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: DpSize-YgX7TsA, reason: not valid java name */
    public static final long m5624DpSizeYgX7TsA(float f10, float f11) {
        return m.m5691constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: coerceAtLeast-YgX7TsA, reason: not valid java name */
    public static final float m5625coerceAtLeastYgX7TsA(float f10, float f11) {
        return i.m5602constructorimpl(kotlin.ranges.f.coerceAtLeast(f10, f11));
    }

    /* JADX INFO: renamed from: coerceAtMost-YgX7TsA, reason: not valid java name */
    public static final float m5626coerceAtMostYgX7TsA(float f10, float f11) {
        return i.m5602constructorimpl(kotlin.ranges.f.coerceAtMost(f10, f11));
    }

    /* JADX INFO: renamed from: coerceIn-2z7ARbQ, reason: not valid java name */
    public static final float m5627coerceIn2z7ARbQ(float f10, float f11, float f12) {
        return i.m5602constructorimpl(kotlin.ranges.f.coerceIn(f10, f11, f12));
    }

    /* JADX INFO: renamed from: getCenter-EaSLcWc, reason: not valid java name */
    public static final long m5628getCenterEaSLcWc(long j10) {
        return m5623DpOffsetYgX7TsA(i.m5602constructorimpl(m.m5700getWidthD9Ej5fM(j10) / 2.0f), i.m5602constructorimpl(m.m5698getHeightD9Ej5fM(j10) / 2.0f));
    }

    public static final float getDp(int i10) {
        return i.m5602constructorimpl(i10);
    }

    public static /* synthetic */ void getDp$annotations(double d10) {
    }

    public static final float getHeight(@NotNull l lVar) {
        return i.m5602constructorimpl(lVar.m5684getBottomD9Ej5fM() - lVar.m5687getTopD9Ej5fM());
    }

    public static final long getSize(@NotNull l lVar) {
        return m5624DpSizeYgX7TsA(i.m5602constructorimpl(lVar.m5686getRightD9Ej5fM() - lVar.m5685getLeftD9Ej5fM()), i.m5602constructorimpl(lVar.m5684getBottomD9Ej5fM() - lVar.m5687getTopD9Ej5fM()));
    }

    public static final float getWidth(@NotNull l lVar) {
        return i.m5602constructorimpl(lVar.m5686getRightD9Ej5fM() - lVar.m5685getLeftD9Ej5fM());
    }

    /* JADX INFO: renamed from: isFinite-0680j_4, reason: not valid java name */
    public static final boolean m5630isFinite0680j_4(float f10) {
        return !(f10 == Float.POSITIVE_INFINITY);
    }

    /* JADX INFO: renamed from: isSpecified-0680j_4, reason: not valid java name */
    public static final boolean m5632isSpecified0680j_4(float f10) {
        return !Float.isNaN(f10);
    }

    /* JADX INFO: renamed from: isSpecified-EaSLcWc, reason: not valid java name */
    public static final boolean m5634isSpecifiedEaSLcWc(long j10) {
        return j10 != m.Companion.m5709getUnspecifiedMYxV2XQ();
    }

    /* JADX INFO: renamed from: isSpecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m5636isSpecifiedjoFl9I(long j10) {
        return j10 != k.Companion.m5672getUnspecifiedRKDOV3M();
    }

    /* JADX INFO: renamed from: isUnspecified-0680j_4, reason: not valid java name */
    public static final boolean m5638isUnspecified0680j_4(float f10) {
        return Float.isNaN(f10);
    }

    /* JADX INFO: renamed from: isUnspecified-EaSLcWc, reason: not valid java name */
    public static final boolean m5640isUnspecifiedEaSLcWc(long j10) {
        return j10 == m.Companion.m5709getUnspecifiedMYxV2XQ();
    }

    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I, reason: not valid java name */
    public static final boolean m5642isUnspecifiedjoFl9I(long j10) {
        return j10 == k.Companion.m5672getUnspecifiedRKDOV3M();
    }

    /* JADX INFO: renamed from: lerp-IDex15A, reason: not valid java name */
    public static final long m5644lerpIDex15A(long j10, long j11, float f10) {
        return m5624DpSizeYgX7TsA(m5645lerpMdfbLM(m.m5700getWidthD9Ej5fM(j10), m.m5700getWidthD9Ej5fM(j11), f10), m5645lerpMdfbLM(m.m5698getHeightD9Ej5fM(j10), m.m5698getHeightD9Ej5fM(j11), f10));
    }

    /* JADX INFO: renamed from: lerp-Md-fbLM, reason: not valid java name */
    public static final float m5645lerpMdfbLM(float f10, float f11, float f12) {
        return i.m5602constructorimpl(q4.b.lerp(f10, f11, f12));
    }

    /* JADX INFO: renamed from: lerp-xhh869w, reason: not valid java name */
    public static final long m5646lerpxhh869w(long j10, long j11, float f10) {
        return m5623DpOffsetYgX7TsA(m5645lerpMdfbLM(k.m5663getXD9Ej5fM(j10), k.m5663getXD9Ej5fM(j11), f10), m5645lerpMdfbLM(k.m5665getYD9Ej5fM(j10), k.m5665getYD9Ej5fM(j11), f10));
    }

    /* JADX INFO: renamed from: max-YgX7TsA, reason: not valid java name */
    public static final float m5647maxYgX7TsA(float f10, float f11) {
        return i.m5602constructorimpl(Math.max(f10, f11));
    }

    /* JADX INFO: renamed from: min-YgX7TsA, reason: not valid java name */
    public static final float m5648minYgX7TsA(float f10, float f11) {
        return i.m5602constructorimpl(Math.min(f10, f11));
    }

    /* JADX INFO: renamed from: takeOrElse-D5KLDUw, reason: not valid java name */
    public static final float m5649takeOrElseD5KLDUw(float f10, @NotNull Function0<i> function0) {
        return !Float.isNaN(f10) ? f10 : function0.invoke().m5616unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-gVKV90s, reason: not valid java name */
    public static final long m5650takeOrElsegVKV90s(long j10, @NotNull Function0<k> function0) {
        return j10 != k.Companion.m5672getUnspecifiedRKDOV3M() ? j10 : function0.invoke().m5671unboximpl();
    }

    /* JADX INFO: renamed from: takeOrElse-itqla9I, reason: not valid java name */
    public static final long m5651takeOrElseitqla9I(long j10, @NotNull Function0<m> function0) {
        return j10 != m.Companion.m5709getUnspecifiedMYxV2XQ() ? j10 : function0.invoke().m5708unboximpl();
    }

    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m5653times3ABfNKs(float f10, float f11) {
        return i.m5602constructorimpl(f10 * f11);
    }

    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m5656times6HolHcs(int i10, long j10) {
        return m.m5706timesGh9hcWk(j10, i10);
    }

    public static final float getDp(double d10) {
        return i.m5602constructorimpl((float) d10);
    }

    public static /* synthetic */ void getDp$annotations(float f10) {
    }

    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m5652times3ABfNKs(double d10, float f10) {
        return i.m5602constructorimpl(((float) d10) * f10);
    }

    /* JADX INFO: renamed from: times-6HolHcs, reason: not valid java name */
    public static final long m5655times6HolHcs(float f10, long j10) {
        return m.m5705timesGh9hcWk(j10, f10);
    }

    public static final float getDp(float f10) {
        return i.m5602constructorimpl(f10);
    }

    public static /* synthetic */ void getDp$annotations(int i10) {
    }

    /* JADX INFO: renamed from: times-3ABfNKs, reason: not valid java name */
    public static final float m5654times3ABfNKs(int i10, float f10) {
        return i.m5602constructorimpl(i10 * f10);
    }

    /* JADX INFO: renamed from: getCenter-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m5629getCenterEaSLcWc$annotations(long j10) {
    }

    public static /* synthetic */ void getHeight$annotations(l lVar) {
    }

    public static /* synthetic */ void getSize$annotations(l lVar) {
    }

    public static /* synthetic */ void getWidth$annotations(l lVar) {
    }

    /* JADX INFO: renamed from: isFinite-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m5631isFinite0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isSpecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m5633isSpecified0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isSpecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m5635isSpecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m5637isSpecifiedjoFl9I$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-0680j_4$annotations, reason: not valid java name */
    public static /* synthetic */ void m5639isUnspecified0680j_4$annotations(float f10) {
    }

    /* JADX INFO: renamed from: isUnspecified-EaSLcWc$annotations, reason: not valid java name */
    public static /* synthetic */ void m5641isUnspecifiedEaSLcWc$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-jo-Fl9I$annotations, reason: not valid java name */
    public static /* synthetic */ void m5643isUnspecifiedjoFl9I$annotations(long j10) {
    }
}
