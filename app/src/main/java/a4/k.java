package a4;

import androidx.compose.ui.graphics.a2;
import androidx.compose.ui.graphics.c5;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static long a(l lVar) {
        float f10 = 2;
        return z3.g.Offset(z3.l.m6916getWidthimpl(lVar.mo44getSizeNHjbRc()) / f10, z3.l.m6913getHeightimpl(lVar.mo44getSizeNHjbRc()) / f10);
    }

    public static /* synthetic */ void c(l lVar, c5 c5Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = a2.Companion.m2287getIntersectrtfAjoo();
        }
        lVar.mo41clipPathmtrdDE(c5Var, i10);
    }

    public static /* synthetic */ void d(l lVar, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f12 = z3.l.m6916getWidthimpl(lVar.mo44getSizeNHjbRc());
        }
        if ((i11 & 8) != 0) {
            f13 = z3.l.m6913getHeightimpl(lVar.mo44getSizeNHjbRc());
        }
        if ((i11 & 16) != 0) {
            i10 = a2.Companion.m2287getIntersectrtfAjoo();
        }
        lVar.mo42clipRectN_I0leg(f10, f11, f12, f13, i10);
    }

    public static /* synthetic */ void e(l lVar, float f10, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: rotate-Uv8p0NA");
        }
        if ((i10 & 2) != 0) {
            j10 = lVar.mo43getCenterF1C5BW0();
        }
        lVar.mo45rotateUv8p0NA(f10, j10);
    }

    public static /* synthetic */ void f(l lVar, float f10, float f11, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale-0AR0LA0");
        }
        if ((i10 & 4) != 0) {
            j10 = lVar.mo43getCenterF1C5BW0();
        }
        lVar.mo46scale0AR0LA0(f10, f11, j10);
    }

    public static /* synthetic */ void g(l lVar, float f10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: translate");
        }
        if ((i10 & 1) != 0) {
            f10 = 0.0f;
        }
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        lVar.translate(f10, f11);
    }
}
