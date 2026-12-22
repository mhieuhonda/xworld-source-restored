package z3;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    @NotNull
    public static final j RoundRect(float f10, float f11, float f12, float f13, float f14, float f15) {
        long jCornerRadius = b.CornerRadius(f14, f15);
        return new j(f10, f11, f12, f13, jCornerRadius, jCornerRadius, jCornerRadius, jCornerRadius, null);
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-ZAM2FJo, reason: not valid java name */
    public static final j m6899RoundRectZAM2FJo(@NotNull h hVar, long j10, long j11, long j12, long j13) {
        return new j(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), j10, j11, j12, j13, null);
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-gG7oq9Y, reason: not valid java name */
    public static final j m6901RoundRectgG7oq9Y(float f10, float f11, float f12, float f13, long j10) {
        return RoundRect(f10, f11, f12, f13, a.m6822getXimpl(j10), a.m6823getYimpl(j10));
    }

    @NotNull
    /* JADX INFO: renamed from: RoundRect-sniSvfs, reason: not valid java name */
    public static final j m6902RoundRectsniSvfs(@NotNull h hVar, long j10) {
        return RoundRect(hVar, a.m6822getXimpl(j10), a.m6823getYimpl(j10));
    }

    @NotNull
    public static final h getBoundingRect(@NotNull j jVar) {
        return new h(jVar.getLeft(), jVar.getTop(), jVar.getRight(), jVar.getBottom());
    }

    public static final long getCenter(@NotNull j jVar) {
        return g.Offset(jVar.getLeft() + (jVar.getWidth() / 2.0f), jVar.getTop() + (jVar.getHeight() / 2.0f));
    }

    public static final float getMaxDimension(@NotNull j jVar) {
        return Math.max(Math.abs(jVar.getWidth()), Math.abs(jVar.getHeight()));
    }

    public static final float getMinDimension(@NotNull j jVar) {
        return Math.min(Math.abs(jVar.getWidth()), Math.abs(jVar.getHeight()));
    }

    @NotNull
    public static final h getSafeInnerRect(@NotNull j jVar) {
        return new h(jVar.getLeft() + (Math.max(a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()), a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs())) * 0.29289323f), jVar.getTop() + (Math.max(a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()), a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs())) * 0.29289323f), jVar.getRight() - (Math.max(a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()), a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs())) * 0.29289323f), jVar.getBottom() - (Math.max(a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()), a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs())) * 0.29289323f));
    }

    public static final boolean isCircle(@NotNull j jVar) {
        return jVar.getWidth() == jVar.getHeight() && isEllipse(jVar);
    }

    public static final boolean isEllipse(@NotNull j jVar) {
        return a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) && a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) && a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) && a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) && ((double) jVar.getWidth()) <= ((double) a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs())) * 2.0d && ((double) jVar.getHeight()) <= ((double) a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs())) * 2.0d;
    }

    public static final boolean isEmpty(@NotNull j jVar) {
        return jVar.getLeft() >= jVar.getRight() || jVar.getTop() >= jVar.getBottom();
    }

    public static final boolean isFinite(@NotNull j jVar) {
        float left = jVar.getLeft();
        if (Float.isInfinite(left) || Float.isNaN(left)) {
            return false;
        }
        float top = jVar.getTop();
        if (Float.isInfinite(top) || Float.isNaN(top)) {
            return false;
        }
        float right = jVar.getRight();
        if (Float.isInfinite(right) || Float.isNaN(right)) {
            return false;
        }
        float bottom = jVar.getBottom();
        return (Float.isInfinite(bottom) || Float.isNaN(bottom)) ? false : true;
    }

    public static final boolean isRect(@NotNull j jVar) {
        if (a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) != 0.0f && a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) != 0.0f) {
            return false;
        }
        if (a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) != 0.0f && a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) != 0.0f) {
            return false;
        }
        if (a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) == 0.0f || a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) == 0.0f) {
            return a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) == 0.0f || a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) == 0.0f;
        }
        return false;
    }

    public static final boolean isSimple(@NotNull j jVar) {
        return a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) && a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) == a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs());
    }

    @NotNull
    public static final j lerp(@NotNull j jVar, @NotNull j jVar2, float f10) {
        return new j(q4.b.lerp(jVar.getLeft(), jVar2.getLeft(), f10), q4.b.lerp(jVar.getTop(), jVar2.getTop(), f10), q4.b.lerp(jVar.getRight(), jVar2.getRight(), f10), q4.b.lerp(jVar.getBottom(), jVar2.getBottom(), f10), b.m6833lerp3Ry4LBc(jVar.m6897getTopLeftCornerRadiuskKHJgLs(), jVar2.m6897getTopLeftCornerRadiuskKHJgLs(), f10), b.m6833lerp3Ry4LBc(jVar.m6898getTopRightCornerRadiuskKHJgLs(), jVar2.m6898getTopRightCornerRadiuskKHJgLs(), f10), b.m6833lerp3Ry4LBc(jVar.m6896getBottomRightCornerRadiuskKHJgLs(), jVar2.m6896getBottomRightCornerRadiuskKHJgLs(), f10), b.m6833lerp3Ry4LBc(jVar.m6895getBottomLeftCornerRadiuskKHJgLs(), jVar2.m6895getBottomLeftCornerRadiuskKHJgLs(), f10), null);
    }

    @NotNull
    /* JADX INFO: renamed from: translate-Uv8p0NA, reason: not valid java name */
    public static final j m6903translateUv8p0NA(@NotNull j jVar, long j10) {
        return new j(jVar.getLeft() + f.m6847getXimpl(j10), jVar.getTop() + f.m6848getYimpl(j10), jVar.getRight() + f.m6847getXimpl(j10), jVar.getBottom() + f.m6848getYimpl(j10), jVar.m6897getTopLeftCornerRadiuskKHJgLs(), jVar.m6898getTopRightCornerRadiuskKHJgLs(), jVar.m6896getBottomRightCornerRadiuskKHJgLs(), jVar.m6895getBottomLeftCornerRadiuskKHJgLs(), null);
    }

    @NotNull
    public static final j RoundRect(@NotNull h hVar, float f10, float f11) {
        return RoundRect(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), f10, f11);
    }
}
