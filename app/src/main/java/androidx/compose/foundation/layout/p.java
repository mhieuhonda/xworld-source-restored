package androidx.compose.foundation.layout;

import androidx.compose.ui.c;
import androidx.compose.ui.layout.t1;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface p {
    @NotNull
    androidx.compose.ui.m align(@NotNull androidx.compose.ui.m mVar, @NotNull c.b bVar);

    @NotNull
    androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull t1 t1Var);

    @NotNull
    androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1);

    @NotNull
    androidx.compose.ui.m weight(@NotNull androidx.compose.ui.m mVar, float f10, boolean z10);
}
