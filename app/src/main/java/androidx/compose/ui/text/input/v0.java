package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class v0 implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.c f10587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10588b;

    public v0(@NotNull androidx.compose.ui.text.c cVar, int i10) {
        this.f10587a = cVar;
        this.f10588b = i10;
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        if (qVar.hasComposition$ui_text_release()) {
            int compositionStart$ui_text_release = qVar.getCompositionStart$ui_text_release();
            qVar.replace$ui_text_release(qVar.getCompositionStart$ui_text_release(), qVar.getCompositionEnd$ui_text_release(), getText());
            if (getText().length() > 0) {
                qVar.setComposition$ui_text_release(compositionStart$ui_text_release, getText().length() + compositionStart$ui_text_release);
            }
        } else {
            int selectionStart$ui_text_release = qVar.getSelectionStart$ui_text_release();
            qVar.replace$ui_text_release(qVar.getSelectionStart$ui_text_release(), qVar.getSelectionEnd$ui_text_release(), getText());
            if (getText().length() > 0) {
                qVar.setComposition$ui_text_release(selectionStart$ui_text_release, getText().length() + selectionStart$ui_text_release);
            }
        }
        int cursor$ui_text_release = qVar.getCursor$ui_text_release();
        int i10 = this.f10588b;
        qVar.setCursor$ui_text_release(kotlin.ranges.f.coerceIn(i10 > 0 ? (cursor$ui_text_release + i10) - 1 : (cursor$ui_text_release + i10) - getText().length(), 0, qVar.getLength$ui_text_release()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        return Intrinsics.areEqual(getText(), v0Var.getText()) && this.f10588b == v0Var.f10588b;
    }

    @NotNull
    public final androidx.compose.ui.text.c getAnnotatedString() {
        return this.f10587a;
    }

    public final int getNewCursorPosition() {
        return this.f10588b;
    }

    @NotNull
    public final String getText() {
        return this.f10587a.getText();
    }

    public int hashCode() {
        return (getText().hashCode() * 31) + this.f10588b;
    }

    @NotNull
    public String toString() {
        return "SetComposingTextCommand(text='" + getText() + "', newCursorPosition=" + this.f10588b + ')';
    }

    public v0(@NotNull String str, int i10) {
        this(new androidx.compose.ui.text.c(str, null, null, 6, null), i10);
    }
}
