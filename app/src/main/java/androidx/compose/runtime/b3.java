package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b3 {
    public static final int getValue(@NotNull w0 w0Var, Object obj, @NotNull kotlin.reflect.m mVar) {
        return w0Var.getIntValue();
    }

    @NotNull
    public static final o1 mutableIntStateOf(int i10) {
        return ActualAndroid_androidKt.createSnapshotMutableIntState(i10);
    }

    public static final void setValue(@NotNull o1 o1Var, Object obj, @NotNull kotlin.reflect.m mVar, int i10) {
        o1Var.setIntValue(i10);
    }
}
