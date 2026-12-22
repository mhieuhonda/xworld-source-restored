package androidx.compose.foundation.layout;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class v0 {
    public static float a(x0 x0Var, float f10, float f11) {
        return kotlin.ranges.f.coerceAtMost(x0Var.motionOf(f10, f11), 0.0f);
    }

    public static float b(x0 x0Var, float f10, float f11) {
        return kotlin.ranges.f.coerceAtLeast(x0Var.motionOf(f10, f11), 0.0f);
    }
}
