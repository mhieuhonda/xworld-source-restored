package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class d0 implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10547a;

    public d0(int i10) {
        this.f10547a = i10;
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        if (qVar.getCursor$ui_text_release() == -1) {
            qVar.setCursor$ui_text_release(qVar.getSelectionStart$ui_text_release());
        }
        int selectionStart$ui_text_release = qVar.getSelectionStart$ui_text_release();
        String string = qVar.toString();
        int i10 = this.f10547a;
        int i11 = 0;
        if (i10 <= 0) {
            int i12 = -i10;
            while (i11 < i12) {
                int iFindPrecedingBreak = androidx.compose.ui.text.f.findPrecedingBreak(string, selectionStart$ui_text_release);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart$ui_text_release = iFindPrecedingBreak;
            }
        } else {
            while (i11 < i10) {
                int iFindFollowingBreak = androidx.compose.ui.text.f.findFollowingBreak(string, selectionStart$ui_text_release);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i11++;
                selectionStart$ui_text_release = iFindFollowingBreak;
            }
        }
        qVar.setCursor$ui_text_release(selectionStart$ui_text_release);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d0) && this.f10547a == ((d0) obj).f10547a;
    }

    public final int getAmount() {
        return this.f10547a;
    }

    public int hashCode() {
        return this.f10547a;
    }

    @NotNull
    public String toString() {
        return "MoveCursorCommand(amount=" + this.f10547a + ')';
    }
}
