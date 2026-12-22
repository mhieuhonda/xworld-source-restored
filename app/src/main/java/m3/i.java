package m3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f33053a = RoundedCornerShape(50);

    @NotNull
    public static final h RoundedCornerShape(@NotNull b bVar) {
        return new h(bVar, bVar, bVar, bVar);
    }

    public static /* synthetic */ h RoundedCornerShape$default(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            f13 = 0.0f;
        }
        return RoundedCornerShape(f10, f11, f12, f13);
    }

    @NotNull
    /* JADX INFO: renamed from: RoundedCornerShape-0680j_4, reason: not valid java name */
    public static final h m5289RoundedCornerShape0680j_4(float f10) {
        return RoundedCornerShape(c.m5285CornerSize0680j_4(f10));
    }

    @NotNull
    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4, reason: not valid java name */
    public static final h m5290RoundedCornerShapea9UjIt4(float f10, float f11, float f12, float f13) {
        return new h(c.m5285CornerSize0680j_4(f10), c.m5285CornerSize0680j_4(f11), c.m5285CornerSize0680j_4(f12), c.m5285CornerSize0680j_4(f13));
    }

    /* JADX INFO: renamed from: RoundedCornerShape-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ h m5291RoundedCornerShapea9UjIt4$default(float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 2) != 0) {
            f11 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 4) != 0) {
            f12 = o4.i.m5602constructorimpl(0);
        }
        if ((i10 & 8) != 0) {
            f13 = o4.i.m5602constructorimpl(0);
        }
        return m5290RoundedCornerShapea9UjIt4(f10, f11, f12, f13);
    }

    @NotNull
    public static final h getCircleShape() {
        return f33053a;
    }

    @NotNull
    public static final h RoundedCornerShape(float f10) {
        return RoundedCornerShape(c.CornerSize(f10));
    }

    public static /* synthetic */ h RoundedCornerShape$default(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = 0;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = 0;
        }
        return RoundedCornerShape(i10, i11, i12, i13);
    }

    @NotNull
    public static final h RoundedCornerShape(int i10) {
        return RoundedCornerShape(c.CornerSize(i10));
    }

    @NotNull
    public static final h RoundedCornerShape(float f10, float f11, float f12, float f13) {
        return new h(c.CornerSize(f10), c.CornerSize(f11), c.CornerSize(f12), c.CornerSize(f13));
    }

    @NotNull
    public static final h RoundedCornerShape(int i10, int i11, int i12, int i13) {
        return new h(c.CornerSize(i10), c.CornerSize(i11), c.CornerSize(i12), c.CornerSize(i13));
    }
}
