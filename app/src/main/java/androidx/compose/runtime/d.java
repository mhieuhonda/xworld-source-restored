package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class d extends n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f7990a;

    public d(int i10) {
        super(null);
        this.f7990a = i10;
    }

    public final int getGroup() {
        return this.f7990a;
    }

    @Override // androidx.compose.runtime.n3
    @NotNull
    public Object getIdentity(@NotNull w2 w2Var) {
        return w2Var.anchor(this.f7990a);
    }
}
