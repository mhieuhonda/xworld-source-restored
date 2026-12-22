package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {
    public static final long ScaleFactor(float f10, float f11) {
        return l1.m3023constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public static final float a(float f10) {
        float f11 = 10;
        float f12 = f10 * f11;
        int i10 = (int) f12;
        if (f12 - i10 >= 0.5f) {
            i10++;
        }
        return i10 / f11;
    }

    /* JADX INFO: renamed from: div-UQTWf7w, reason: not valid java name */
    public static final long m3037divUQTWf7w(long j10, long j11) {
        return z3.m.Size(z3.l.m6916getWidthimpl(j10) / l1.m3029getScaleXimpl(j11), z3.l.m6913getHeightimpl(j10) / l1.m3030getScaleYimpl(j11));
    }

    /* JADX INFO: renamed from: isSpecified-FK8aYYs, reason: not valid java name */
    public static final boolean m3038isSpecifiedFK8aYYs(long j10) {
        return j10 != l1.Companion.m3036getUnspecified_hLwfpc();
    }

    /* JADX INFO: renamed from: isSpecified-FK8aYYs$annotations, reason: not valid java name */
    public static /* synthetic */ void m3039isSpecifiedFK8aYYs$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-FK8aYYs, reason: not valid java name */
    public static final boolean m3040isUnspecifiedFK8aYYs(long j10) {
        return j10 == l1.Companion.m3036getUnspecified_hLwfpc();
    }

    /* JADX INFO: renamed from: isUnspecified-FK8aYYs$annotations, reason: not valid java name */
    public static /* synthetic */ void m3041isUnspecifiedFK8aYYs$annotations(long j10) {
    }

    /* JADX INFO: renamed from: lerp--bDIf60, reason: not valid java name */
    public static final long m3042lerpbDIf60(long j10, long j11, float f10) {
        return ScaleFactor(q4.b.lerp(l1.m3029getScaleXimpl(j10), l1.m3029getScaleXimpl(j11), f10), q4.b.lerp(l1.m3030getScaleYimpl(j10), l1.m3030getScaleYimpl(j11), f10));
    }

    /* JADX INFO: renamed from: takeOrElse-oyDd2qo, reason: not valid java name */
    public static final long m3043takeOrElseoyDd2qo(long j10, @NotNull Function0<l1> function0) {
        return j10 != l1.Companion.m3036getUnspecified_hLwfpc() ? j10 : function0.invoke().m3034unboximpl();
    }

    /* JADX INFO: renamed from: times-UQTWf7w, reason: not valid java name */
    public static final long m3044timesUQTWf7w(long j10, long j11) {
        return z3.m.Size(z3.l.m6916getWidthimpl(j10) * l1.m3029getScaleXimpl(j11), z3.l.m6913getHeightimpl(j10) * l1.m3030getScaleYimpl(j11));
    }

    /* JADX INFO: renamed from: times-m-w2e94, reason: not valid java name */
    public static final long m3045timesmw2e94(long j10, long j11) {
        return m3044timesUQTWf7w(j11, j10);
    }
}
