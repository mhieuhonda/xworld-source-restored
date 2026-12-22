package androidx.compose.runtime.snapshots;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f8265a = SnapshotKt.currentSnapshot().getId();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e0 f8266b;

    public abstract void assign(@NotNull e0 e0Var);

    @NotNull
    public abstract e0 create();

    public final e0 getNext$runtime_release() {
        return this.f8266b;
    }

    public final int getSnapshotId$runtime_release() {
        return this.f8265a;
    }

    public final void setNext$runtime_release(e0 e0Var) {
        this.f8266b = e0Var;
    }

    public final void setSnapshotId$runtime_release(int i10) {
        this.f8265a = i10;
    }
}
