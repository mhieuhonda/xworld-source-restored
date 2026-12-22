package androidx.compose.ui.text.input;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.text.c f10529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10530b;

    public b(@NotNull androidx.compose.ui.text.c cVar, int i10) {
        this.f10529a = cVar;
        this.f10530b = i10;
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        if (qVar.hasComposition$ui_text_release()) {
            qVar.replace$ui_text_release(qVar.getCompositionStart$ui_text_release(), qVar.getCompositionEnd$ui_text_release(), getText());
        } else {
            qVar.replace$ui_text_release(qVar.getSelectionStart$ui_text_release(), qVar.getSelectionEnd$ui_text_release(), getText());
        }
        int cursor$ui_text_release = qVar.getCursor$ui_text_release();
        int i10 = this.f10530b;
        qVar.setCursor$ui_text_release(kotlin.ranges.f.coerceIn(i10 > 0 ? (cursor$ui_text_release + i10) - 1 : (cursor$ui_text_release + i10) - getText().length(), 0, qVar.getLength$ui_text_release()));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.areEqual(getText(), bVar.getText()) && this.f10530b == bVar.f10530b;
    }

    @NotNull
    public final androidx.compose.ui.text.c getAnnotatedString() {
        return this.f10529a;
    }

    public final int getNewCursorPosition() {
        return this.f10530b;
    }

    @NotNull
    public final String getText() {
        return this.f10529a.getText();
    }

    public int hashCode() {
        return (getText().hashCode() * 31) + this.f10530b;
    }

    @NotNull
    public String toString() {
        return "CommitTextCommand(text='" + getText() + "', newCursorPosition=" + this.f10530b + ')';
    }

    public b(@NotNull String str, int i10) {
        this(new androidx.compose.ui.text.c(str, null, null, 6, null), i10);
    }
}
