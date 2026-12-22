package o4;

import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y {
    /* JADX INFO: renamed from: TextUnit-anM5pPY, reason: not valid java name */
    public static final long m5795TextUnitanM5pPY(float f10, long j10) {
        return pack(j10, f10);
    }

    /* JADX INFO: renamed from: checkArithmetic--R2X_6o, reason: not valid java name */
    public static final void m5796checkArithmeticR2X_6o(long j10) {
        if (m5801isUnspecifiedR2X_6o(j10)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
    }

    /* JADX INFO: renamed from: checkArithmetic-NB67dxo, reason: not valid java name */
    public static final void m5797checkArithmeticNB67dxo(long j10, long j11) {
        if (m5801isUnspecifiedR2X_6o(j10) || m5801isUnspecifiedR2X_6o(j11)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j10), x.m5782getTypeUIouoOA(j11))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) z.m5813toStringimpl(x.m5782getTypeUIouoOA(j10))) + " and " + ((Object) z.m5813toStringimpl(x.m5782getTypeUIouoOA(j11)))).toString());
    }

    /* JADX INFO: renamed from: checkArithmetic-vU-0ePk, reason: not valid java name */
    public static final void m5798checkArithmeticvU0ePk(long j10, long j11, long j12) {
        if (m5801isUnspecifiedR2X_6o(j10) || m5801isUnspecifiedR2X_6o(j11) || m5801isUnspecifiedR2X_6o(j12)) {
            throw new IllegalArgumentException("Cannot perform operation for Unspecified type.");
        }
        if (z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j10), x.m5782getTypeUIouoOA(j11)) && z.m5811equalsimpl0(x.m5782getTypeUIouoOA(j11), x.m5782getTypeUIouoOA(j12))) {
            return;
        }
        throw new IllegalArgumentException(("Cannot perform operation for " + ((Object) z.m5813toStringimpl(x.m5782getTypeUIouoOA(j10))) + " and " + ((Object) z.m5813toStringimpl(x.m5782getTypeUIouoOA(j11)))).toString());
    }

    public static final long getEm(float f10) {
        return pack(IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT, f10);
    }

    public static /* synthetic */ void getEm$annotations(double d10) {
    }

    public static final long getSp(float f10) {
        return pack(IjkMediaMeta.AV_CH_WIDE_RIGHT, f10);
    }

    public static /* synthetic */ void getSp$annotations(double d10) {
    }

    /* JADX INFO: renamed from: isSpecified--R2X_6o, reason: not valid java name */
    public static final boolean m5799isSpecifiedR2X_6o(long j10) {
        return !m5801isUnspecifiedR2X_6o(j10);
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o, reason: not valid java name */
    public static final boolean m5801isUnspecifiedR2X_6o(long j10) {
        return x.m5781getRawTypeimpl(j10) == 0;
    }

    /* JADX INFO: renamed from: lerp-C3pnCVY, reason: not valid java name */
    public static final long m5803lerpC3pnCVY(long j10, long j11, float f10) {
        m5797checkArithmeticNB67dxo(j10, j11);
        return pack(x.m5781getRawTypeimpl(j10), q4.b.lerp(x.m5783getValueimpl(j10), x.m5783getValueimpl(j11), f10));
    }

    public static final long pack(long j10, float f10) {
        return x.m5775constructorimpl(j10 | (((long) Float.floatToIntBits(f10)) & 4294967295L));
    }

    /* JADX INFO: renamed from: takeOrElse-eAf_CNQ, reason: not valid java name */
    public static final long m5804takeOrElseeAf_CNQ(long j10, @NotNull Function0<x> function0) {
        return !m5801isUnspecifiedR2X_6o(j10) ? j10 : function0.invoke().m5792unboximpl();
    }

    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m5806timesmpE4wyQ(float f10, long j10) {
        m5796checkArithmeticR2X_6o(j10);
        return pack(x.m5781getRawTypeimpl(j10), f10 * x.m5783getValueimpl(j10));
    }

    public static final long getEm(double d10) {
        return pack(IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT, (float) d10);
    }

    public static /* synthetic */ void getEm$annotations(float f10) {
    }

    public static final long getSp(double d10) {
        return pack(IjkMediaMeta.AV_CH_WIDE_RIGHT, (float) d10);
    }

    public static /* synthetic */ void getSp$annotations(float f10) {
    }

    public static final long getEm(int i10) {
        return pack(IjkMediaMeta.AV_CH_SURROUND_DIRECT_LEFT, i10);
    }

    public static /* synthetic */ void getEm$annotations(int i10) {
    }

    public static final long getSp(int i10) {
        return pack(IjkMediaMeta.AV_CH_WIDE_RIGHT, i10);
    }

    public static /* synthetic */ void getSp$annotations(int i10) {
    }

    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m5805timesmpE4wyQ(double d10, long j10) {
        m5796checkArithmeticR2X_6o(j10);
        return pack(x.m5781getRawTypeimpl(j10), ((float) d10) * x.m5783getValueimpl(j10));
    }

    /* JADX INFO: renamed from: times-mpE4wyQ, reason: not valid java name */
    public static final long m5807timesmpE4wyQ(int i10, long j10) {
        m5796checkArithmeticR2X_6o(j10);
        return pack(x.m5781getRawTypeimpl(j10), i10 * x.m5783getValueimpl(j10));
    }

    /* JADX INFO: renamed from: isSpecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m5800isSpecifiedR2X_6o$annotations(long j10) {
    }

    /* JADX INFO: renamed from: isUnspecified--R2X_6o$annotations, reason: not valid java name */
    public static /* synthetic */ void m5802isUnspecifiedR2X_6o$annotations(long j10) {
    }
}
