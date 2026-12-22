package androidx.compose.ui.layout;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface l0 {
    int maxIntrinsicHeight(@NotNull p pVar, @NotNull List<? extends n> list, int i10);

    int maxIntrinsicWidth(@NotNull p pVar, @NotNull List<? extends n> list, int i10);

    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    m0 mo183measure3p2s80s(@NotNull o0 o0Var, @NotNull List<? extends j0> list, long j10);

    int minIntrinsicHeight(@NotNull p pVar, @NotNull List<? extends n> list, int i10);

    int minIntrinsicWidth(@NotNull p pVar, @NotNull List<? extends n> list, int i10);
}
