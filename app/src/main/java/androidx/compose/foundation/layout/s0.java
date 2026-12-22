package androidx.compose.foundation.layout;

import androidx.compose.ui.c;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface s0 {
    @NotNull
    androidx.compose.ui.m align(@NotNull androidx.compose.ui.m mVar, @NotNull c.InterfaceC0137c interfaceC0137c);

    @NotNull
    androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull androidx.compose.ui.layout.k kVar);

    @NotNull
    androidx.compose.ui.m alignBy(@NotNull androidx.compose.ui.m mVar, @NotNull Function1<? super androidx.compose.ui.layout.q0, Integer> function1);

    @NotNull
    androidx.compose.ui.m alignByBaseline(@NotNull androidx.compose.ui.m mVar);

    @NotNull
    androidx.compose.ui.m weight(@NotNull androidx.compose.ui.m mVar, float f10, boolean z10);
}
