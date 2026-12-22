package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10559b;

    public n(int i10, int i11) {
        this.f10558a = i10;
        this.f10559b = i11;
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i10 + " and " + i11 + " respectively.").toString());
        }
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        int i10 = this.f10558a;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = i11 + 1;
            i11 = (qVar.getSelectionStart$ui_text_release() <= i13 || !p.a(qVar.get$ui_text_release((qVar.getSelectionStart$ui_text_release() - i13) + (-1)), qVar.get$ui_text_release(qVar.getSelectionStart$ui_text_release() - i13))) ? i13 : i11 + 2;
            if (i11 == qVar.getSelectionStart$ui_text_release()) {
                break;
            }
        }
        int i14 = this.f10559b;
        int i15 = 0;
        for (int i16 = 0; i16 < i14; i16++) {
            int i17 = i15 + 1;
            i15 = (qVar.getSelectionEnd$ui_text_release() + i17 >= qVar.getLength$ui_text_release() || !p.a(qVar.get$ui_text_release((qVar.getSelectionEnd$ui_text_release() + i17) + (-1)), qVar.get$ui_text_release(qVar.getSelectionEnd$ui_text_release() + i17))) ? i17 : i15 + 2;
            if (qVar.getSelectionEnd$ui_text_release() + i15 == qVar.getLength$ui_text_release()) {
                break;
            }
        }
        qVar.delete$ui_text_release(qVar.getSelectionEnd$ui_text_release(), qVar.getSelectionEnd$ui_text_release() + i15);
        qVar.delete$ui_text_release(qVar.getSelectionStart$ui_text_release() - i11, qVar.getSelectionStart$ui_text_release());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f10558a == nVar.f10558a && this.f10559b == nVar.f10559b;
    }

    public final int getLengthAfterCursor() {
        return this.f10559b;
    }

    public final int getLengthBeforeCursor() {
        return this.f10558a;
    }

    public int hashCode() {
        return (this.f10558a * 31) + this.f10559b;
    }

    @NotNull
    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.f10558a + ", lengthAfterCursor=" + this.f10559b + ')';
    }
}
