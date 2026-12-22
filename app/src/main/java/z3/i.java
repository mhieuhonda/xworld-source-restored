package z3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    @NotNull
    /* JADX INFO: renamed from: Rect-0a9Yr6o, reason: not valid java name */
    public static final h m6885Rect0a9Yr6o(long j10, long j11) {
        return new h(f.m6847getXimpl(j10), f.m6848getYimpl(j10), f.m6847getXimpl(j11), f.m6848getYimpl(j11));
    }

    @NotNull
    /* JADX INFO: renamed from: Rect-3MmeM6k, reason: not valid java name */
    public static final h m6886Rect3MmeM6k(long j10, float f10) {
        return new h(f.m6847getXimpl(j10) - f10, f.m6848getYimpl(j10) - f10, f.m6847getXimpl(j10) + f10, f.m6848getYimpl(j10) + f10);
    }

    @NotNull
    /* JADX INFO: renamed from: Rect-tz77jQw, reason: not valid java name */
    public static final h m6887Recttz77jQw(long j10, long j11) {
        return new h(f.m6847getXimpl(j10), f.m6848getYimpl(j10), f.m6847getXimpl(j10) + l.m6916getWidthimpl(j11), f.m6848getYimpl(j10) + l.m6913getHeightimpl(j11));
    }

    @NotNull
    public static final h lerp(@NotNull h hVar, @NotNull h hVar2, float f10) {
        return new h(q4.b.lerp(hVar.getLeft(), hVar2.getLeft(), f10), q4.b.lerp(hVar.getTop(), hVar2.getTop(), f10), q4.b.lerp(hVar.getRight(), hVar2.getRight(), f10), q4.b.lerp(hVar.getBottom(), hVar2.getBottom(), f10));
    }
}
