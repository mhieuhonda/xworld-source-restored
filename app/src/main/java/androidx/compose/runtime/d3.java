package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d3 {
    public static final long getValue(@NotNull d1 d1Var, Object obj, @NotNull kotlin.reflect.m mVar) {
        return d1Var.getLongValue();
    }

    @NotNull
    public static final q1 mutableLongStateOf(long j10) {
        return ActualAndroid_androidKt.createSnapshotMutableLongState(j10);
    }

    public static final void setValue(@NotNull q1 q1Var, Object obj, @NotNull kotlin.reflect.m mVar, long j10) {
        q1Var.setLongValue(j10);
    }
}
