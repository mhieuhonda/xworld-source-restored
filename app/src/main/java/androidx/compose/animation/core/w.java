package androidx.compose.animation.core;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class w implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f4530a;

    public w(@NotNull f0 f0Var) {
        this.f4530a = f0Var;
    }

    @Override // androidx.compose.animation.core.v
    @NotNull
    public <V extends n> i1 vectorize(@NotNull d1 d1Var) {
        return new o1(this.f4530a);
    }
}
