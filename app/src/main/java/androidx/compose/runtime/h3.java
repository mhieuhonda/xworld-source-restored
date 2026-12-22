package androidx.compose.runtime;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class h3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k3 f8061a = new k3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k3 f8062b = new k3();

    @NotNull
    public static final androidx.compose.runtime.collection.b derivedStateObservers() {
        k3 k3Var = f8062b;
        androidx.compose.runtime.collection.b bVar = (androidx.compose.runtime.collection.b) k3Var.get();
        if (bVar != null) {
            return bVar;
        }
        androidx.compose.runtime.collection.b bVar2 = new androidx.compose.runtime.collection.b(new g0[0], 0);
        k3Var.set(bVar2);
        return bVar2;
    }

    @NotNull
    public static final <T> r3 derivedStateOf(@NotNull Function0<? extends T> function0) {
        return new DerivedSnapshotState(function0, null);
    }

    public static final <R> void observeDerivedStateRecalculations(@NotNull g0 g0Var, @NotNull Function0<? extends R> function0) {
        androidx.compose.runtime.collection.b bVarDerivedStateObservers = g3.derivedStateObservers();
        try {
            bVarDerivedStateObservers.add(g0Var);
            function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            bVarDerivedStateObservers.removeAt(bVarDerivedStateObservers.getSize() - 1);
            InlineMarker.finallyEnd(1);
        }
    }

    @NotNull
    public static final <T> r3 derivedStateOf(@NotNull f3 f3Var, @NotNull Function0<? extends T> function0) {
        return new DerivedSnapshotState(function0, f3Var);
    }
}
