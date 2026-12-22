package androidx.compose.ui.text.font;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface i0 {

    @NotNull
    public static final a Companion = a.f10448a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10448a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final i0 f10449b = new C0157a();

        /* JADX INFO: renamed from: androidx.compose.ui.text.font.i0$a$a, reason: collision with other inner class name */
        public static final class C0157a implements i0 {
            @Override // androidx.compose.ui.text.font.i0
            public /* bridge */ /* synthetic */ m interceptFontFamily(m mVar) {
                return h0.a(this, mVar);
            }

            @Override // androidx.compose.ui.text.font.i0
            /* JADX INFO: renamed from: interceptFontStyle-T2F_aPo */
            public /* bridge */ /* synthetic */ int mo3397interceptFontStyleT2F_aPo(int i10) {
                return h0.b(this, i10);
            }

            @Override // androidx.compose.ui.text.font.i0
            /* JADX INFO: renamed from: interceptFontSynthesis-Mscr08Y */
            public /* bridge */ /* synthetic */ int mo3398interceptFontSynthesisMscr08Y(int i10) {
                return h0.c(this, i10);
            }

            @Override // androidx.compose.ui.text.font.i0
            @NotNull
            public /* bridge */ /* synthetic */ b0 interceptFontWeight(@NotNull b0 b0Var) {
                return h0.d(this, b0Var);
            }
        }

        @NotNull
        public final i0 getDefault$ui_text_release() {
            return f10449b;
        }
    }

    m interceptFontFamily(m mVar);

    /* JADX INFO: renamed from: interceptFontStyle-T2F_aPo */
    int mo3397interceptFontStyleT2F_aPo(int i10);

    /* JADX INFO: renamed from: interceptFontSynthesis-Mscr08Y */
    int mo3398interceptFontSynthesisMscr08Y(int i10);

    @NotNull
    b0 interceptFontWeight(@NotNull b0 b0Var);
}
