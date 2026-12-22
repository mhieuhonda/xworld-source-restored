package androidx.compose.foundation.text2.input.internal;

import android.text.TextUtils;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {
    public static final void toCharArray(@NotNull CharSequence charSequence, @NotNull char[] cArr, int i10, int i11, int i12) {
        if (charSequence instanceof androidx.compose.foundation.text2.input.n) {
            androidx.compose.foundation.text2.input.o.toCharArray((androidx.compose.foundation.text2.input.n) charSequence, cArr, i10, i11, i12);
        } else {
            TextUtils.getChars(charSequence, i11, i12, cArr, i10);
        }
    }
}
