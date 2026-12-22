package androidx.compose.foundation.text;

import androidx.compose.ui.text.input.e1;
import androidx.compose.ui.text.input.g1;
import androidx.compose.ui.text.input.n0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n0 f6074a = new d0(n0.Companion.getIdentity(), 0, 0);

    @NotNull
    public static final e1 filterWithValidation(@NotNull g1 g1Var, @NotNull androidx.compose.ui.text.c cVar) {
        e1 e1VarFilter = g1Var.filter(cVar);
        return new e1(e1VarFilter.getText(), new d0(e1VarFilter.getOffsetMapping(), cVar.length(), e1VarFilter.getText().length()));
    }

    @NotNull
    public static final n0 getValidatingEmptyOffsetMappingIdentity() {
        return f6074a;
    }
}
