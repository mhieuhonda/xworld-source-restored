package z3;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final long CornerRadius(float f10, float f11) {
        return a.m6816constructorimpl((((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32));
    }

    public static /* synthetic */ long CornerRadius$default(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        return CornerRadius(f10, f11);
    }

    /* JADX INFO: renamed from: lerp-3Ry4LBc, reason: not valid java name */
    public static final long m6833lerp3Ry4LBc(long j10, long j11, float f10) {
        return CornerRadius(q4.b.lerp(a.m6822getXimpl(j10), a.m6822getXimpl(j11), f10), q4.b.lerp(a.m6823getYimpl(j10), a.m6823getYimpl(j11), f10));
    }
}
