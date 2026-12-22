package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x0 {
    @NotNull
    public static final androidx.compose.ui.text.c getSelectedText(@NotNull TextFieldValue textFieldValue) {
        return textFieldValue.getAnnotatedString().m3315subSequence5zctL8(textFieldValue.m3468getSelectiond9O1mEE());
    }

    @NotNull
    public static final androidx.compose.ui.text.c getTextAfterSelection(@NotNull TextFieldValue textFieldValue, int i10) {
        return textFieldValue.getAnnotatedString().subSequence(androidx.compose.ui.text.d0.m3325getMaximpl(textFieldValue.m3468getSelectiond9O1mEE()), Math.min(androidx.compose.ui.text.d0.m3325getMaximpl(textFieldValue.m3468getSelectiond9O1mEE()) + i10, textFieldValue.getText().length()));
    }

    @NotNull
    public static final androidx.compose.ui.text.c getTextBeforeSelection(@NotNull TextFieldValue textFieldValue, int i10) {
        return textFieldValue.getAnnotatedString().subSequence(Math.max(0, androidx.compose.ui.text.d0.m3326getMinimpl(textFieldValue.m3468getSelectiond9O1mEE()) - i10), androidx.compose.ui.text.d0.m3326getMinimpl(textFieldValue.m3468getSelectiond9O1mEE()));
    }
}
