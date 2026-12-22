package androidx.compose.ui.text.input;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface n0 {

    @NotNull
    public static final a Companion = a.f10560a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10560a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final n0 f10561b = new C0158a();

        /* JADX INFO: renamed from: androidx.compose.ui.text.input.n0$a$a, reason: collision with other inner class name */
        public static final class C0158a implements n0 {
            @Override // androidx.compose.ui.text.input.n0
            public int originalToTransformed(int i10) {
                return i10;
            }

            @Override // androidx.compose.ui.text.input.n0
            public int transformedToOriginal(int i10) {
                return i10;
            }
        }

        @NotNull
        public final n0 getIdentity() {
            return f10561b;
        }
    }

    int originalToTransformed(int i10);

    int transformedToOriginal(int i10);
}
