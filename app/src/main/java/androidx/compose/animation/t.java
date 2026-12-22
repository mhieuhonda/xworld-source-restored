package androidx.compose.animation;

import androidx.compose.ui.layout.j0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class t extends m.c implements androidx.compose.ui.node.a0 {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.node.a0
    public int maxIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.a0
    public int maxIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.maxIntrinsicWidth(i10);
    }

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public abstract /* synthetic */ m0 mo214measure3p2s80s(@NotNull o0 o0Var, @NotNull j0 j0Var, long j10);

    @Override // androidx.compose.ui.node.a0
    public int minIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.minIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.a0
    public int minIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.minIntrinsicWidth(i10);
    }
}
