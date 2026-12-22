package androidx.compose.ui.graphics;

import android.graphics.ComposePathEffect;
import android.graphics.CornerPathEffect;
import android.graphics.DashPathEffect;
import android.graphics.PathDashPathEffect;
import android.graphics.PathEffect;
import androidx.compose.ui.graphics.b6;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {
    @NotNull
    public static final d5 actualChainPathEffect(@NotNull d5 d5Var, @NotNull d5 d5Var2) {
        Intrinsics.checkNotNull(d5Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        PathEffect nativePathEffect = ((w0) d5Var).getNativePathEffect();
        Intrinsics.checkNotNull(d5Var2, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return new w0(new ComposePathEffect(nativePathEffect, ((w0) d5Var2).getNativePathEffect()));
    }

    @NotNull
    public static final d5 actualCornerPathEffect(float f10) {
        return new w0(new CornerPathEffect(f10));
    }

    @NotNull
    public static final d5 actualDashPathEffect(@NotNull float[] fArr, float f10) {
        return new w0(new DashPathEffect(fArr, f10));
    }

    @NotNull
    /* JADX INFO: renamed from: actualStampedPathEffect-7aD1DOk, reason: not valid java name */
    public static final d5 m2804actualStampedPathEffect7aD1DOk(@NotNull c5 c5Var, float f10, float f11, int i10) {
        if (c5Var instanceof v0) {
            return new w0(new PathDashPathEffect(((v0) c5Var).getInternalPath(), f10, f11, m2805toAndroidPathDashPathEffectStyleoQv6xUo(i10)));
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @NotNull
    public static final PathEffect asAndroidPathEffect(@NotNull d5 d5Var) {
        Intrinsics.checkNotNull(d5Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidPathEffect");
        return ((w0) d5Var).getNativePathEffect();
    }

    @NotNull
    /* JADX INFO: renamed from: toAndroidPathDashPathEffectStyle-oQv6xUo, reason: not valid java name */
    public static final PathDashPathEffect.Style m2805toAndroidPathDashPathEffectStyleoQv6xUo(int i10) {
        b6.a aVar = b6.Companion;
        return b6.m2357equalsimpl0(i10, aVar.m2361getMorphYpspkwk()) ? PathDashPathEffect.Style.MORPH : b6.m2357equalsimpl0(i10, aVar.m2362getRotateYpspkwk()) ? PathDashPathEffect.Style.ROTATE : b6.m2357equalsimpl0(i10, aVar.m2363getTranslateYpspkwk()) ? PathDashPathEffect.Style.TRANSLATE : PathDashPathEffect.Style.TRANSLATE;
    }

    @NotNull
    public static final d5 toComposePathEffect(@NotNull PathEffect pathEffect) {
        return new w0(pathEffect);
    }
}
