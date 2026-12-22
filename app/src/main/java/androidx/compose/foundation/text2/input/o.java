package androidx.compose.foundation.text2.input;

import androidx.compose.ui.text.d0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    @NotNull
    /* JADX INFO: renamed from: TextFieldCharSequence-3r_uNRQ, reason: not valid java name */
    public static final n m1104TextFieldCharSequence3r_uNRQ(@NotNull CharSequence charSequence, long j10, d0 d0Var) {
        return new p(charSequence, j10, d0Var, null);
    }

    /* JADX INFO: renamed from: TextFieldCharSequence-3r_uNRQ$default, reason: not valid java name */
    public static /* synthetic */ n m1105TextFieldCharSequence3r_uNRQ$default(CharSequence charSequence, long j10, d0 d0Var, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            d0Var = null;
        }
        return m1104TextFieldCharSequence3r_uNRQ(charSequence, j10, d0Var);
    }

    @NotNull
    /* JADX INFO: renamed from: TextFieldCharSequence-FDrldGo, reason: not valid java name */
    public static final n m1106TextFieldCharSequenceFDrldGo(@NotNull String str, long j10) {
        return new p(str, j10, null, null);
    }

    /* JADX INFO: renamed from: TextFieldCharSequence-FDrldGo$default, reason: not valid java name */
    public static /* synthetic */ n m1107TextFieldCharSequenceFDrldGo$default(String str, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "";
        }
        if ((i10 & 2) != 0) {
            j10 = d0.Companion.m3333getZerod9O1mEE();
        }
        return m1106TextFieldCharSequenceFDrldGo(str, j10);
    }

    @NotNull
    public static final CharSequence getSelectedText(@NotNull n nVar) {
        return nVar.subSequence(d0.m3326getMinimpl(nVar.mo1103getSelectionInCharsd9O1mEE()), d0.m3325getMaximpl(nVar.mo1103getSelectionInCharsd9O1mEE()));
    }

    @NotNull
    public static final CharSequence getTextAfterSelection(@NotNull n nVar, int i10) {
        return nVar.subSequence(d0.m3325getMaximpl(nVar.mo1103getSelectionInCharsd9O1mEE()), Math.min(d0.m3325getMaximpl(nVar.mo1103getSelectionInCharsd9O1mEE()) + i10, nVar.length()));
    }

    @NotNull
    public static final CharSequence getTextBeforeSelection(@NotNull n nVar, int i10) {
        return nVar.subSequence(Math.max(0, d0.m3326getMinimpl(nVar.mo1103getSelectionInCharsd9O1mEE()) - i10), d0.m3326getMinimpl(nVar.mo1103getSelectionInCharsd9O1mEE()));
    }

    public static final void toCharArray(@NotNull n nVar, @NotNull char[] cArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNull(nVar, "null cannot be cast to non-null type androidx.compose.foundation.text2.input.TextFieldCharSequenceWrapper");
        ((p) nVar).toCharArray(cArr, i10, i11, i12);
    }
}
