package androidx.compose.animation.core;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d0 {
    public static float a(e0 e0Var, float f10, float f11, float f12) {
        return e0Var.getVelocityFromNanos(e0Var.getDurationNanos(f10, f11, f12), f10, f11, f12);
    }

    public static n1 c(e0 e0Var, d1 d1Var) {
        return new n1(e0Var);
    }
}
