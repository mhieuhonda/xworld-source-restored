package androidx.compose.ui.text.platform.extensions;

import android.text.style.TtsSpan;
import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.j0;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    @NotNull
    public static final TtsSpan toSpan(@NotNull h0 h0Var) {
        if (h0Var instanceof j0) {
            return toSpan((j0) h0Var);
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final TtsSpan toSpan(@NotNull j0 j0Var) {
        return new TtsSpan.VerbatimBuilder(j0Var.getVerbatim()).build();
    }
}
