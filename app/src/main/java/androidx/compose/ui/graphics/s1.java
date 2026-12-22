package androidx.compose.ui.graphics;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s1 {
    public static void a(t1 t1Var, z3.h hVar, int i10) {
        t1Var.mo51clipRectN_I0leg(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), i10);
    }

    public static void b(t1 t1Var, z3.h hVar, float f10, float f11, boolean z10, z4 z4Var) {
        t1Var.drawArc(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), f10, f11, z10, z4Var);
    }

    public static void c(t1 t1Var, z3.h hVar, float f10, float f11, boolean z10, z4 z4Var) {
        t1Var.drawArc(hVar, h4.degrees(f10), h4.degrees(f11), z10, z4Var);
    }

    public static void d(t1 t1Var, z3.h hVar, z4 z4Var) {
        t1Var.drawOval(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), z4Var);
    }

    public static void e(t1 t1Var, z3.h hVar, z4 z4Var) {
        t1Var.drawRect(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom(), z4Var);
    }

    public static void f(t1 t1Var, float f10, float f11) {
        t1Var.skew(h4.degrees(f10), h4.degrees(f11));
    }

    public static /* synthetic */ void m(t1 t1Var, c5 c5Var, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipPath-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = a2.Companion.m2287getIntersectrtfAjoo();
        }
        t1Var.mo50clipPathmtrdDE(c5Var, i10);
    }

    public static /* synthetic */ void n(t1 t1Var, float f10, float f11, float f12, float f13, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-N_I0leg");
        }
        if ((i11 & 16) != 0) {
            i10 = a2.Companion.m2287getIntersectrtfAjoo();
        }
        t1Var.mo51clipRectN_I0leg(f10, f11, f12, f13, i10);
    }

    public static /* synthetic */ void o(t1 t1Var, z3.h hVar, int i10, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clipRect-mtrdD-E");
        }
        if ((i11 & 2) != 0) {
            i10 = a2.Companion.m2287getIntersectrtfAjoo();
        }
        t1Var.mo52clipRectmtrdDE(hVar, i10);
    }

    public static /* synthetic */ void p(t1 t1Var, p4 p4Var, long j10, long j11, long j12, long j13, z4 z4Var, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawImageRect-HPBpro0");
        }
        long jM5730getZeronOccac = (i10 & 2) != 0 ? o4.q.Companion.m5730getZeronOccac() : j10;
        long jIntSize = (i10 & 4) != 0 ? o4.v.IntSize(p4Var.getWidth(), p4Var.getHeight()) : j11;
        t1Var.mo56drawImageRectHPBpro0(p4Var, jM5730getZeronOccac, jIntSize, (i10 & 8) != 0 ? o4.q.Companion.m5730getZeronOccac() : j12, (i10 & 16) != 0 ? jIntSize : j13, z4Var);
    }

    public static /* synthetic */ void q(t1 t1Var, float f10, float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scale");
        }
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        t1Var.scale(f10, f11);
    }
}
