package androidx.compose.ui.node;

import androidx.compose.ui.m;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface a0 extends g {
    @Override // androidx.compose.ui.node.g
    @NotNull
    /* synthetic */ m.c getNode();

    int maxIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10);

    int maxIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10);

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    androidx.compose.ui.layout.m0 mo214measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10);

    int minIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10);

    int minIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10);
}
