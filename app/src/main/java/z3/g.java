package z3;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final long Offset(float f10, float f11) {
        return f.m6839constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: isFinite-k-4lQ0M, reason: not valid java name */
    public static final boolean m6864isFinitek4lQ0M(long j10) {
        float fM6847getXimpl = f.m6847getXimpl(j10);
        if (Float.isInfinite(fM6847getXimpl) || Float.isNaN(fM6847getXimpl)) {
            return false;
        }
        float fM6848getYimpl = f.m6848getYimpl(j10);
        return (Float.isInfinite(fM6848getYimpl) || Float.isNaN(fM6848getYimpl)) ? false : true;
    }

    /* JADX INFO: renamed from: isSpecified-k-4lQ0M, reason: not valid java name */
    public static final boolean m6866isSpecifiedk4lQ0M(long j10) {
        return j10 != f.Companion.m6862getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: renamed from: isUnspecified-k-4lQ0M, reason: not valid java name */
    public static final boolean m6868isUnspecifiedk4lQ0M(long j10) {
        return j10 == f.Companion.m6862getUnspecifiedF1C5BW0();
    }

    /* JADX INFO: renamed from: lerp-Wko1d7g, reason: not valid java name */
    public static final long m6870lerpWko1d7g(long j10, long j11, float f10) {
        return Offset(q4.b.lerp(f.m6847getXimpl(j10), f.m6847getXimpl(j11), f10), q4.b.lerp(f.m6848getYimpl(j10), f.m6848getYimpl(j11), f10));
    }

    /* JADX INFO: renamed from: takeOrElse-3MmeM6k, reason: not valid java name */
    public static final long m6871takeOrElse3MmeM6k(long j10, @NotNull Function0<f> function0) {
        return m6866isSpecifiedk4lQ0M(j10) ? j10 : function0.invoke().m6857unboximpl();
    }

    /* JADX INFO: renamed from: isFinite-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m6865isFinitek4lQ0M$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m6867isSpecifiedk4lQ0M$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-k-4lQ0M$annotations, reason: not valid java name */
    public static /* synthetic */ void m6869isUnspecifiedk4lQ0M$annotations(long j10) {
    }
}
