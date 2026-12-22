package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.c5;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b5 {
    static {
        c5.a aVar = c5.Companion;
    }

    public static void a(c5 c5Var, z3.h hVar, float f10, float f11, boolean z10) {
        c5Var.arcTo(hVar, h4.degrees(f10), h4.degrees(f11), z10);
    }

    public static void b(c5 c5Var) {
        c5Var.reset();
    }

    public static /* synthetic */ void g(c5 c5Var, c5 c5Var2, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPath-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = z3.f.Companion.m6863getZeroF1C5BW0();
        }
        c5Var.mo2368addPathUv8p0NA(c5Var2, j10);
    }

    public static void c(c5 c5Var, float[] fArr) {
    }
}
