package z3;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final long Size(float f10, float f11) {
        return l.m6907constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    /* JADX INFO: renamed from: getCenter-uvyYCjk, reason: not valid java name */
    public static final long m6926getCenteruvyYCjk(long j10) {
        return g.Offset(l.m6916getWidthimpl(j10) / 2.0f, l.m6913getHeightimpl(j10) / 2.0f);
    }

    /* JADX INFO: renamed from: isSpecified-uvyYCjk, reason: not valid java name */
    public static final boolean m6928isSpecifieduvyYCjk(long j10) {
        return j10 != l.Companion.m6924getUnspecifiedNHjbRc();
    }

    /* JADX INFO: renamed from: isUnspecified-uvyYCjk, reason: not valid java name */
    public static final boolean m6930isUnspecifieduvyYCjk(long j10) {
        return j10 == l.Companion.m6924getUnspecifiedNHjbRc();
    }

    /* JADX INFO: renamed from: lerp-VgWVRYQ, reason: not valid java name */
    public static final long m6932lerpVgWVRYQ(long j10, long j11, float f10) {
        return Size(q4.b.lerp(l.m6916getWidthimpl(j10), l.m6916getWidthimpl(j11), f10), q4.b.lerp(l.m6913getHeightimpl(j10), l.m6913getHeightimpl(j11), f10));
    }

    /* JADX INFO: renamed from: takeOrElse-TmRCtEA, reason: not valid java name */
    public static final long m6933takeOrElseTmRCtEA(long j10, @NotNull Function0<l> function0) {
        return j10 != l.Companion.m6924getUnspecifiedNHjbRc() ? j10 : function0.invoke().m6921unboximpl();
    }

    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m6936timesd16Qtg0(int i10, long j10) {
        return l.m6919times7Ah8Wj8(j10, i10);
    }

    @NotNull
    /* JADX INFO: renamed from: toRect-uvyYCjk, reason: not valid java name */
    public static final h m6937toRectuvyYCjk(long j10) {
        return i.m6887Recttz77jQw(f.Companion.m6863getZeroF1C5BW0(), j10);
    }

    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m6934timesd16Qtg0(double d10, long j10) {
        return l.m6919times7Ah8Wj8(j10, (float) d10);
    }

    /* JADX INFO: renamed from: times-d16Qtg0, reason: not valid java name */
    public static final long m6935timesd16Qtg0(float f10, long j10) {
        return l.m6919times7Ah8Wj8(j10, f10);
    }

    /* JADX INFO: renamed from: getCenter-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m6927getCenteruvyYCjk$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isSpecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m6929isSpecifieduvyYCjk$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified-uvyYCjk$annotations, reason: not valid java name */
    public static /* synthetic */ void m6931isUnspecifieduvyYCjk$annotations(long j10) {
    }
}
