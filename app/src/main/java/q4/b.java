package q4;

import vb.d;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    public static final float lerp(float f10, float f11, float f12) {
        return ((1 - f12) * f10) + (f12 * f11);
    }

    public static final int lerp(int i10, int i11, float f10) {
        return i10 + d.roundToInt(((double) (i11 - i10)) * ((double) f10));
    }

    public static final long lerp(long j10, long j11, float f10) {
        return j10 + d.roundToLong((j11 - j10) * ((double) f10));
    }
}
