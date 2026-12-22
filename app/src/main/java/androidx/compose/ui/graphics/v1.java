package androidx.compose.ui.graphics;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class v1 {
    @NotNull
    public static final t1 Canvas(@NotNull p4 p4Var) {
        return h0.ActualCanvas(p4Var);
    }

    public static final void rotate(@NotNull t1 t1Var, float f10, float f11, float f12) {
        if (f10 == 0.0f) {
            return;
        }
        t1Var.translate(f11, f12);
        t1Var.rotate(f10);
        t1Var.translate(-f11, -f12);
    }

    public static final void rotateRad(@NotNull t1 t1Var, float f10, float f11, float f12) {
        rotate(t1Var, h4.degrees(f10), f11, f12);
    }

    public static /* synthetic */ void rotateRad$default(t1 t1Var, float f10, float f11, float f12, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        rotateRad(t1Var, f10, f11, f12);
    }

    public static final void scale(@NotNull t1 t1Var, float f10, float f11, float f12, float f13) {
        if (f10 == 1.0f && f11 == 1.0f) {
            return;
        }
        t1Var.translate(f12, f13);
        t1Var.scale(f10, f11);
        t1Var.translate(-f12, -f13);
    }

    public static /* synthetic */ void scale$default(t1 t1Var, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = f10;
        }
        scale(t1Var, f10, f11, f12, f13);
    }

    public static final void withSave(@NotNull t1 t1Var, @NotNull Function0<Unit> function0) {
        try {
            t1Var.save();
            function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            t1Var.restore();
            InlineMarker.finallyEnd(1);
        }
    }

    public static final void withSaveLayer(@NotNull t1 t1Var, @NotNull z3.h hVar, @NotNull z4 z4Var, @NotNull Function0<Unit> function0) {
        try {
            t1Var.saveLayer(hVar, z4Var);
            function0.invoke();
        } finally {
            InlineMarker.finallyStart(1);
            t1Var.restore();
            InlineMarker.finallyEnd(1);
        }
    }
}
