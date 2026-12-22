package androidx.compose.runtime;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class m2 extends n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n3 f8109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8110b;

    public m2(@NotNull n3 n3Var, int i10) {
        super(null);
        this.f8109a = n3Var;
        this.f8110b = i10;
    }

    @Override // androidx.compose.runtime.n3
    @NotNull
    public Object getIdentity(@NotNull w2 w2Var) {
        return new p3(this.f8109a.getIdentity(w2Var), this.f8110b);
    }

    public final int getIndex() {
        return this.f8110b;
    }

    @NotNull
    public final n3 getParent() {
        return this.f8109a;
    }
}
