package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static final int $stable = 0;

    @NotNull
    public static final w INSTANCE = new w();

    @NotNull
    public final EdgeEffect create(@NotNull Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? e.INSTANCE.create(context, attributeSet) : new a0(context);
    }

    public final float getDistanceCompat(@NotNull EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.INSTANCE.getDistance(edgeEffect);
        }
        return 0.0f;
    }

    public final void onAbsorbCompat(@NotNull EdgeEffect edgeEffect, int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i10);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i10);
        }
    }

    public final float onPullDistanceCompat(@NotNull EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return e.INSTANCE.onPullDistance(edgeEffect, f10, f11);
        }
        edgeEffect.onPull(f10, f11);
        return f10;
    }

    public final void onReleaseWithOppositeDelta(@NotNull EdgeEffect edgeEffect, float f10) {
        if (edgeEffect instanceof a0) {
            ((a0) edgeEffect).releaseWithOppositeDelta(f10);
        } else {
            edgeEffect.onRelease();
        }
    }
}
