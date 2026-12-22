package androidx.compose.ui.graphics;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface d5 {

    @NotNull
    public static final a Companion = a.f8720a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ a f8720a = new a();

        public static /* synthetic */ d5 dashPathEffect$default(a aVar, float[] fArr, float f10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                f10 = 0.0f;
            }
            return aVar.dashPathEffect(fArr, f10);
        }

        @NotNull
        public final d5 chainPathEffect(@NotNull d5 d5Var, @NotNull d5 d5Var2) {
            return x0.actualChainPathEffect(d5Var, d5Var2);
        }

        @NotNull
        public final d5 cornerPathEffect(float f10) {
            return x0.actualCornerPathEffect(f10);
        }

        @NotNull
        public final d5 dashPathEffect(@NotNull float[] fArr, float f10) {
            return x0.actualDashPathEffect(fArr, f10);
        }

        @NotNull
        /* JADX INFO: renamed from: stampedPathEffect-7aD1DOk, reason: not valid java name */
        public final d5 m2426stampedPathEffect7aD1DOk(@NotNull c5 c5Var, float f10, float f11, int i10) {
            return x0.m2804actualStampedPathEffect7aD1DOk(c5Var, f10, f11, i10);
        }
    }
}
