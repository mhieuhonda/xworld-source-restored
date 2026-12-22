package androidx.compose.foundation.text2.input;

import androidx.compose.ui.text.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface n extends CharSequence {
    boolean contentEquals(@NotNull CharSequence charSequence);

    boolean equals(Object obj);

    /* JADX INFO: renamed from: getCompositionInChars-MzsxiRA, reason: not valid java name */
    d0 mo1102getCompositionInCharsMzsxiRA();

    /* JADX INFO: renamed from: getSelectionInChars-d9O1mEE, reason: not valid java name */
    long mo1103getSelectionInCharsd9O1mEE();

    int hashCode();

    @Override // java.lang.CharSequence
    @NotNull
    String toString();
}
