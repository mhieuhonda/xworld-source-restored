package androidx.compose.foundation.text2.input.internal;

import android.view.inputmethod.ExtractedText;
import androidx.compose.ui.text.d0;
import kotlin.text.e0;

/* JADX INFO: loaded from: classes.dex */
public abstract class t {
    public static final boolean SIC_DEBUG = false;

    public static final ExtractedText a(androidx.compose.foundation.text2.input.n nVar) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = nVar;
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = nVar.length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = d0.m3326getMinimpl(nVar.mo1103getSelectionInCharsd9O1mEE());
        extractedText.selectionEnd = d0.m3325getMaximpl(nVar.mo1103getSelectionInCharsd9O1mEE());
        extractedText.flags = !e0.contains$default((CharSequence) nVar, '\n', false, 2, (Object) null) ? 1 : 0;
        return extractedText;
    }

    public static /* synthetic */ void getSIC_DEBUG$annotations() {
    }
}
