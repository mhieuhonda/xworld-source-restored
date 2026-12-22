package androidx.compose.ui.text.font;

import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class o {
    @NotNull
    public static final m FontFamily(@NotNull List<? extends l> list) {
        return new t(list);
    }

    @NotNull
    public static final m FontFamily(@NotNull l... lVarArr) {
        return new t(kotlin.collections.p.asList(lVarArr));
    }

    @NotNull
    public static final m FontFamily(@NotNull q0 q0Var) {
        return new e0(q0Var);
    }
}
