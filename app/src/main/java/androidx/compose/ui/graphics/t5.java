package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class t5 {

    @NotNull
    public static final t5 INSTANCE = new t5();

    @NotNull
    /* JADX INFO: renamed from: createBlurEffect-8A-3gB4, reason: not valid java name */
    public final RenderEffect m2724createBlurEffect8A3gB4(n5 n5Var, float f10, float f11, int i10) {
        return n5Var == null ? RenderEffect.createBlurEffect(f10, f11, d1.m2416toAndroidTileMode0vamqd0(i10)) : RenderEffect.createBlurEffect(f10, f11, n5Var.asAndroidRenderEffect(), d1.m2416toAndroidTileMode0vamqd0(i10));
    }

    @NotNull
    /* JADX INFO: renamed from: createOffsetEffect-Uv8p0NA, reason: not valid java name */
    public final RenderEffect m2725createOffsetEffectUv8p0NA(n5 n5Var, long j10) {
        return n5Var == null ? RenderEffect.createOffsetEffect(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10)) : RenderEffect.createOffsetEffect(z3.f.m6847getXimpl(j10), z3.f.m6848getYimpl(j10), n5Var.asAndroidRenderEffect());
    }
}
