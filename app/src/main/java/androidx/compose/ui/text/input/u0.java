package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class u0 implements o {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f10586b;

    public u0(int i10, int i11) {
        this.f10585a = i10;
        this.f10586b = i11;
    }

    @Override // androidx.compose.ui.text.input.o
    public void applyTo(@NotNull q qVar) {
        if (qVar.hasComposition$ui_text_release()) {
            qVar.commitComposition$ui_text_release();
        }
        int iCoerceIn = kotlin.ranges.f.coerceIn(this.f10585a, 0, qVar.getLength$ui_text_release());
        int iCoerceIn2 = kotlin.ranges.f.coerceIn(this.f10586b, 0, qVar.getLength$ui_text_release());
        if (iCoerceIn != iCoerceIn2) {
            if (iCoerceIn < iCoerceIn2) {
                qVar.setComposition$ui_text_release(iCoerceIn, iCoerceIn2);
            } else {
                qVar.setComposition$ui_text_release(iCoerceIn2, iCoerceIn);
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        return this.f10585a == u0Var.f10585a && this.f10586b == u0Var.f10586b;
    }

    public final int getEnd() {
        return this.f10586b;
    }

    public final int getStart() {
        return this.f10585a;
    }

    public int hashCode() {
        return (this.f10585a * 31) + this.f10586b;
    }

    @NotNull
    public String toString() {
        return "SetComposingRegionCommand(start=" + this.f10585a + ", end=" + this.f10586b + ')';
    }
}
