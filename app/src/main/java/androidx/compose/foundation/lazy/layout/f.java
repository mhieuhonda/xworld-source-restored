package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.m;
import androidx.compose.ui.node.h1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class f extends m.c implements h1 {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.animation.core.c0 f5616n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public androidx.compose.animation.core.c0 f5617o;

    public f(androidx.compose.animation.core.c0 c0Var, androidx.compose.animation.core.c0 c0Var2) {
        this.f5616n = c0Var;
        this.f5617o = c0Var2;
    }

    public final androidx.compose.animation.core.c0 getAppearanceSpec() {
        return this.f5616n;
    }

    public final androidx.compose.animation.core.c0 getPlacementSpec() {
        return this.f5617o;
    }

    public final void setAppearanceSpec(androidx.compose.animation.core.c0 c0Var) {
        this.f5616n = c0Var;
    }

    public final void setPlacementSpec(androidx.compose.animation.core.c0 c0Var) {
        this.f5617o = c0Var;
    }

    @Override // androidx.compose.ui.node.h1
    @NotNull
    public Object modifyParentData(@NotNull o4.e eVar, Object obj) {
        return this;
    }
}
