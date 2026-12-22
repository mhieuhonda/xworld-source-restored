package androidx.compose.foundation.layout;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class j extends m.c implements androidx.compose.ui.node.h1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public androidx.compose.ui.c f5256n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f5257o;

    public j(@NotNull androidx.compose.ui.c cVar, boolean z10) {
        this.f5256n = cVar;
        this.f5257o = z10;
    }

    @NotNull
    public final androidx.compose.ui.c getAlignment() {
        return this.f5256n;
    }

    public final boolean getMatchParentSize() {
        return this.f5257o;
    }

    public final void setAlignment(@NotNull androidx.compose.ui.c cVar) {
        this.f5256n = cVar;
    }

    public final void setMatchParentSize(boolean z10) {
        this.f5257o = z10;
    }

    @Override // androidx.compose.ui.node.h1
    @NotNull
    public j modifyParentData(@NotNull o4.e eVar, Object obj) {
        return this;
    }
}
