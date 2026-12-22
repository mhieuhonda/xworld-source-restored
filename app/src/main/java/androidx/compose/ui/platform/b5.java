package androidx.compose.ui.platform;

import androidx.compose.ui.graphics.x4;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b5 {
    public static final boolean a(z3.j jVar) {
        return z3.a.m6822getXimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) + z3.a.m6822getXimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) <= jVar.getWidth() && z3.a.m6822getXimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) + z3.a.m6822getXimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) <= jVar.getWidth() && z3.a.m6823getYimpl(jVar.m6897getTopLeftCornerRadiuskKHJgLs()) + z3.a.m6823getYimpl(jVar.m6895getBottomLeftCornerRadiuskKHJgLs()) <= jVar.getHeight() && z3.a.m6823getYimpl(jVar.m6898getTopRightCornerRadiuskKHJgLs()) + z3.a.m6823getYimpl(jVar.m6896getBottomRightCornerRadiuskKHJgLs()) <= jVar.getHeight();
    }

    public static final boolean b(androidx.compose.ui.graphics.c5 c5Var, float f10, float f11, androidx.compose.ui.graphics.c5 c5Var2, androidx.compose.ui.graphics.c5 c5Var3) {
        z3.h hVar = new z3.h(f10 - 0.005f, f11 - 0.005f, f10 + 0.005f, f11 + 0.005f);
        if (c5Var2 == null) {
            c5Var2 = androidx.compose.ui.graphics.a1.Path();
        }
        c5Var2.addRect(hVar);
        if (c5Var3 == null) {
            c5Var3 = androidx.compose.ui.graphics.a1.Path();
        }
        c5Var3.mo2370opN5in7k0(c5Var, c5Var2, androidx.compose.ui.graphics.h5.Companion.m2508getIntersectb3I0S0c());
        boolean zIsEmpty = c5Var3.isEmpty();
        c5Var3.reset();
        c5Var2.reset();
        return !zIsEmpty;
    }

    public static final boolean c(z3.h hVar, float f10, float f11) {
        return hVar.getLeft() <= f10 && f10 < hVar.getRight() && hVar.getTop() <= f11 && f11 < hVar.getBottom();
    }

    public static final boolean d(x4.c cVar, float f10, float f11, androidx.compose.ui.graphics.c5 c5Var, androidx.compose.ui.graphics.c5 c5Var2) {
        z3.j roundRect = cVar.getRoundRect();
        if (f10 < roundRect.getLeft() || f10 >= roundRect.getRight() || f11 < roundRect.getTop() || f11 >= roundRect.getBottom()) {
            return false;
        }
        if (!a(roundRect)) {
            androidx.compose.ui.graphics.c5 c5VarPath = c5Var2 == null ? androidx.compose.ui.graphics.a1.Path() : c5Var2;
            c5VarPath.addRoundRect(roundRect);
            return b(c5VarPath, f10, f11, c5Var, c5Var2);
        }
        float fM6822getXimpl = z3.a.m6822getXimpl(roundRect.m6897getTopLeftCornerRadiuskKHJgLs()) + roundRect.getLeft();
        float fM6823getYimpl = z3.a.m6823getYimpl(roundRect.m6897getTopLeftCornerRadiuskKHJgLs()) + roundRect.getTop();
        float right = roundRect.getRight() - z3.a.m6822getXimpl(roundRect.m6898getTopRightCornerRadiuskKHJgLs());
        float top = roundRect.getTop() + z3.a.m6823getYimpl(roundRect.m6898getTopRightCornerRadiuskKHJgLs());
        float right2 = roundRect.getRight() - z3.a.m6822getXimpl(roundRect.m6896getBottomRightCornerRadiuskKHJgLs());
        float bottom = roundRect.getBottom() - z3.a.m6823getYimpl(roundRect.m6896getBottomRightCornerRadiuskKHJgLs());
        float bottom2 = roundRect.getBottom() - z3.a.m6823getYimpl(roundRect.m6895getBottomLeftCornerRadiuskKHJgLs());
        float left = roundRect.getLeft() + z3.a.m6822getXimpl(roundRect.m6895getBottomLeftCornerRadiuskKHJgLs());
        if (f10 < fM6822getXimpl && f11 < fM6823getYimpl) {
            return e(f10, f11, roundRect.m6897getTopLeftCornerRadiuskKHJgLs(), fM6822getXimpl, fM6823getYimpl);
        }
        if (f10 < left && f11 > bottom2) {
            return e(f10, f11, roundRect.m6895getBottomLeftCornerRadiuskKHJgLs(), left, bottom2);
        }
        if (f10 > right && f11 < top) {
            return e(f10, f11, roundRect.m6898getTopRightCornerRadiuskKHJgLs(), right, top);
        }
        if (f10 <= right2 || f11 <= bottom) {
            return true;
        }
        return e(f10, f11, roundRect.m6896getBottomRightCornerRadiuskKHJgLs(), right2, bottom);
    }

    public static final boolean e(float f10, float f11, long j10, float f12, float f13) {
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fM6822getXimpl = z3.a.m6822getXimpl(j10);
        float fM6823getYimpl = z3.a.m6823getYimpl(j10);
        return ((f14 * f14) / (fM6822getXimpl * fM6822getXimpl)) + ((f15 * f15) / (fM6823getYimpl * fM6823getYimpl)) <= 1.0f;
    }

    public static final boolean isInOutline(@NotNull androidx.compose.ui.graphics.x4 x4Var, float f10, float f11, androidx.compose.ui.graphics.c5 c5Var, androidx.compose.ui.graphics.c5 c5Var2) {
        if (x4Var instanceof x4.b) {
            return c(((x4.b) x4Var).getRect(), f10, f11);
        }
        if (x4Var instanceof x4.c) {
            return d((x4.c) x4Var, f10, f11, c5Var, c5Var2);
        }
        if (x4Var instanceof x4.a) {
            return b(((x4.a) x4Var).getPath(), f10, f11, c5Var, c5Var2);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static /* synthetic */ boolean isInOutline$default(androidx.compose.ui.graphics.x4 x4Var, float f10, float f11, androidx.compose.ui.graphics.c5 c5Var, androidx.compose.ui.graphics.c5 c5Var2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            c5Var = null;
        }
        if ((i10 & 16) != 0) {
            c5Var2 = null;
        }
        return isInOutline(x4Var, f10, f11, c5Var, c5Var2);
    }
}
