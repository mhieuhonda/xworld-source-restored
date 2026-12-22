package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a2 {
    public static final float getValue(@NotNull p0 p0Var, Object obj, @NotNull kotlin.reflect.m mVar) {
        return p0Var.getFloatValue();
    }

    @NotNull
    public static final m1 mutableFloatStateOf(float f10) {
        return ActualAndroid_androidKt.createSnapshotMutableFloatState(f10);
    }

    public static final void setValue(@NotNull m1 m1Var, Object obj, @NotNull kotlin.reflect.m mVar, float f10) {
        m1Var.setFloatValue(f10);
    }
}
