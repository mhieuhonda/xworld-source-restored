package androidx.compose.ui.text.font;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements i0 {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10439a;

    public c(int i10) {
        this.f10439a = i10;
    }

    public static /* synthetic */ c copy$default(c cVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = cVar.f10439a;
        }
        return cVar.copy(i10);
    }

    @NotNull
    public final c copy(int i10) {
        return new c(i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && this.f10439a == ((c) obj).f10439a;
    }

    public int hashCode() {
        return this.f10439a;
    }

    @Override // androidx.compose.ui.text.font.i0
    public /* bridge */ /* synthetic */ m interceptFontFamily(m mVar) {
        return h0.a(this, mVar);
    }

    @Override // androidx.compose.ui.text.font.i0
    /* JADX INFO: renamed from: interceptFontStyle-T2F_aPo, reason: not valid java name */
    public /* bridge */ /* synthetic */ int mo3397interceptFontStyleT2F_aPo(int i10) {
        return h0.b(this, i10);
    }

    @Override // androidx.compose.ui.text.font.i0
    /* JADX INFO: renamed from: interceptFontSynthesis-Mscr08Y, reason: not valid java name */
    public /* bridge */ /* synthetic */ int mo3398interceptFontSynthesisMscr08Y(int i10) {
        return h0.c(this, i10);
    }

    @Override // androidx.compose.ui.text.font.i0
    @NotNull
    public b0 interceptFontWeight(@NotNull b0 b0Var) {
        int i10 = this.f10439a;
        return (i10 == 0 || i10 == Integer.MAX_VALUE) ? b0Var : new b0(kotlin.ranges.f.coerceIn(b0Var.getWeight() + this.f10439a, 1, 1000));
    }

    @NotNull
    public String toString() {
        return "AndroidFontResolveInterceptor(fontWeightAdjustment=" + this.f10439a + ')';
    }
}
