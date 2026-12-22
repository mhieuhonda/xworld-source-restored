package androidx.compose.animation;

import androidx.compose.runtime.m1;
import androidx.compose.runtime.z1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f4567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f4568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m1 f4569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public y f4570d;

    public j(@NotNull l lVar, @NotNull n nVar, float f10, y yVar) {
        this.f4567a = lVar;
        this.f4568b = nVar;
        this.f4569c = z1.mutableFloatStateOf(f10);
        this.f4570d = yVar;
    }

    @NotNull
    public final n getInitialContentExit() {
        return this.f4568b;
    }

    public final y getSizeTransform() {
        return this.f4570d;
    }

    @NotNull
    public final l getTargetContentEnter() {
        return this.f4567a;
    }

    public final float getTargetContentZIndex() {
        return this.f4569c.getFloatValue();
    }

    public final void setSizeTransform$animation_release(y yVar) {
        this.f4570d = yVar;
    }

    public final void setTargetContentZIndex(float f10) {
        this.f4569c.setFloatValue(f10);
    }

    public /* synthetic */ j(l lVar, n nVar, float f10, y yVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lVar, nVar, (i10 & 4) != 0 ? 0.0f : f10, (i10 & 8) != 0 ? AnimatedContentKt.SizeTransform$default(false, null, 3, null) : yVar);
    }
}
