package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.h1;
import androidx.compose.ui.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntrinsicSizeModifier extends m.c implements androidx.compose.ui.node.a0 {
    /* JADX INFO: renamed from: calculateContentConstraints-l58MMJ0, reason: not valid java name */
    public abstract long mo513calculateContentConstraintsl58MMJ0(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10);

    public abstract boolean getEnforceIncoming();

    @Override // androidx.compose.ui.node.a0
    public int maxIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.maxIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.a0
    public int maxIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.maxIntrinsicWidth(i10);
    }

    @Override // androidx.compose.ui.node.a0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final androidx.compose.ui.layout.m0 mo214measure3p2s80s(@NotNull androidx.compose.ui.layout.o0 o0Var, @NotNull androidx.compose.ui.layout.j0 j0Var, long j10) {
        long jMo513calculateContentConstraintsl58MMJ0 = mo513calculateContentConstraintsl58MMJ0(o0Var, j0Var, j10);
        if (getEnforceIncoming()) {
            jMo513calculateContentConstraintsl58MMJ0 = o4.c.m5594constrainN9IONVI(j10, jMo513calculateContentConstraintsl58MMJ0);
        }
        final androidx.compose.ui.layout.h1 h1VarMo2969measureBRTryo0 = j0Var.mo2969measureBRTryo0(jMo513calculateContentConstraintsl58MMJ0);
        return androidx.compose.ui.layout.n0.E(o0Var, h1VarMo2969measureBRTryo0.getWidth(), h1VarMo2969measureBRTryo0.getHeight(), null, new Function1<h1.a, Unit>() { // from class: androidx.compose.foundation.layout.IntrinsicSizeModifier$measure$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(h1.a aVar) {
                invoke2(aVar);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull h1.a aVar) {
                h1.a.m3011placeRelative70tqf50$default(aVar, h1VarMo2969measureBRTryo0, o4.q.Companion.m5730getZeronOccac(), 0.0f, 2, null);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.node.a0
    public int minIntrinsicHeight(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.minIntrinsicHeight(i10);
    }

    @Override // androidx.compose.ui.node.a0
    public int minIntrinsicWidth(@NotNull androidx.compose.ui.layout.p pVar, @NotNull androidx.compose.ui.layout.n nVar, int i10) {
        return nVar.minIntrinsicWidth(i10);
    }
}
