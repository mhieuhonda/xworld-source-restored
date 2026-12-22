package androidx.compose.foundation.text2.input.internal;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static final int charCount(int i10) {
        return Character.charCount(i10);
    }

    public static final int codePointAt(@NotNull CharSequence charSequence, int i10) {
        return Character.codePointAt(charSequence, i10);
    }

    public static final int codePointCount(@NotNull CharSequence charSequence) {
        return Character.codePointCount(charSequence, 0, charSequence.length());
    }
}
