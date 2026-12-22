package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class w0 implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10599b;

    public w0(int i10, int i11) {
        this.f10598a = i10;
        this.f10599b = i11;
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        int iCoerceIn = kotlin.ranges.f.coerceIn(this.f10598a, 0, qVar.getLength$ui_text_release());
        int iCoerceIn2 = kotlin.ranges.f.coerceIn(this.f10599b, 0, qVar.getLength$ui_text_release());
        if (iCoerceIn < iCoerceIn2) {
            qVar.setSelection$ui_text_release(iCoerceIn, iCoerceIn2);
        } else {
            qVar.setSelection$ui_text_release(iCoerceIn2, iCoerceIn);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return this.f10598a == w0Var.f10598a && this.f10599b == w0Var.f10599b;
    }

    public final int getEnd() {
        return this.f10599b;
    }

    public final int getStart() {
        return this.f10598a;
    }

    public int hashCode() {
        return (this.f10598a * 31) + this.f10599b;
    }

    @NotNull
    public String toString() {
        return "SetSelectionCommand(start=" + this.f10598a + ", end=" + this.f10599b + ')';
    }
}
