package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10557b;

    public m(int i10, int i11) {
        this.f10556a = i10;
        this.f10557b = i11;
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.").toString());
        }
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        int selectionEnd$ui_text_release = qVar.getSelectionEnd$ui_text_release();
        int i10 = this.f10557b;
        int length$ui_text_release = selectionEnd$ui_text_release + i10;
        if (((selectionEnd$ui_text_release ^ length$ui_text_release) & (i10 ^ length$ui_text_release)) < 0) {
            length$ui_text_release = qVar.getLength$ui_text_release();
        }
        qVar.delete$ui_text_release(qVar.getSelectionEnd$ui_text_release(), Math.min(length$ui_text_release, qVar.getLength$ui_text_release()));
        int selectionStart$ui_text_release = qVar.getSelectionStart$ui_text_release();
        int i11 = this.f10556a;
        int i12 = selectionStart$ui_text_release - i11;
        if (((selectionStart$ui_text_release ^ i12) & (i11 ^ selectionStart$ui_text_release)) < 0) {
            i12 = 0;
        }
        qVar.delete$ui_text_release(Math.max(0, i12), qVar.getSelectionStart$ui_text_release());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f10556a == mVar.f10556a && this.f10557b == mVar.f10557b;
    }

    public final int getLengthAfterCursor() {
        return this.f10557b;
    }

    public final int getLengthBeforeCursor() {
        return this.f10556a;
    }

    public int hashCode() {
        return (this.f10556a * 31) + this.f10557b;
    }

    @NotNull
    public String toString() {
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.f10556a + ", lengthAfterCursor=" + this.f10557b + ')';
    }
}
