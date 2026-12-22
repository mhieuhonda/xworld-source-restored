package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements o {
    public static final int $stable = 0;

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        if (qVar.hasComposition$ui_text_release()) {
            qVar.delete$ui_text_release(qVar.getCompositionStart$ui_text_release(), qVar.getCompositionEnd$ui_text_release());
            return;
        }
        if (qVar.getCursor$ui_text_release() != -1) {
            if (qVar.getCursor$ui_text_release() == 0) {
                return;
            }
            qVar.delete$ui_text_release(androidx.compose.ui.text.f.findPrecedingBreak(qVar.toString(), qVar.getCursor$ui_text_release()), qVar.getCursor$ui_text_release());
        } else {
            int selectionStart$ui_text_release = qVar.getSelectionStart$ui_text_release();
            int selectionEnd$ui_text_release = qVar.getSelectionEnd$ui_text_release();
            qVar.setCursor$ui_text_release(qVar.getSelectionStart$ui_text_release());
            qVar.delete$ui_text_release(selectionStart$ui_text_release, selectionEnd$ui_text_release);
        }
    }

    public boolean equals(Object obj) {
        return obj instanceof a;
    }

    public int hashCode() {
        return Reflection.getOrCreateKotlinClass(a.class).hashCode();
    }

    @NotNull
    public String toString() {
        return "BackspaceCommand()";
    }
}
