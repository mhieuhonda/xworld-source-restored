package androidx.compose.ui.layout;

import androidx.compose.ui.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface a0 extends m.b {
    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ boolean all(@NotNull Function1 function1);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ boolean any(@NotNull Function1 function1);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ Object foldIn(Object obj, @NotNull Function2 function2);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    /* bridge */ /* synthetic */ Object foldOut(Object obj, @NotNull Function2 function2);

    int maxIntrinsicHeight(@NotNull p pVar, @NotNull n nVar, int i10);

    int maxIntrinsicWidth(@NotNull p pVar, @NotNull n nVar, int i10);

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    m0 mo190measure3p2s80s(@NotNull o0 o0Var, @NotNull j0 j0Var, long j10);

    int minIntrinsicHeight(@NotNull p pVar, @NotNull n nVar, int i10);

    int minIntrinsicWidth(@NotNull p pVar, @NotNull n nVar, int i10);

    @Override // androidx.compose.ui.m.b, androidx.compose.ui.m
    @NotNull
    /* bridge */ /* synthetic */ androidx.compose.ui.m then(@NotNull androidx.compose.ui.m mVar);
}
