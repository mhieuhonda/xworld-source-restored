package androidx.compose.ui.text.input;

import androidx.compose.ui.text.input.g1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public interface g1 {

    @NotNull
    public static final a Companion = a.f10554a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f10554a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final g1 f10555b = new g1() { // from class: androidx.compose.ui.text.input.f1
            @Override // androidx.compose.ui.text.input.g1
            public final e1 filter(androidx.compose.ui.text.c cVar) {
                return g1.a.b(cVar);
            }
        };

        public static final e1 b(androidx.compose.ui.text.c cVar) {
            return new e1(cVar, n0.Companion.getIdentity());
        }

        public static /* synthetic */ void getNone$annotations() {
        }

        @NotNull
        public final g1 getNone() {
            return f10555b;
        }
    }

    @NotNull
    e1 filter(@NotNull androidx.compose.ui.text.c cVar);
}
