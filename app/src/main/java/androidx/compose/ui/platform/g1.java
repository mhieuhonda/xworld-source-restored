package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class g1 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f9994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9995b;

    public /* synthetic */ g1(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    public final void a(float[] fArr, Matrix matrix) {
        androidx.compose.ui.graphics.s0.m2709setFromtUYjHk(this.f9994a, matrix);
        AndroidComposeView_androidKt.c(fArr, this.f9994a);
    }

    public final void b(float[] fArr, float f10, float f11) {
        AndroidComposeView_androidKt.d(fArr, f10, f11, this.f9994a);
    }

    public final void c(View view, float[] fArr) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            c((View) parent, fArr);
            b(fArr, -view.getScrollX(), -view.getScrollY());
            b(fArr, view.getLeft(), view.getTop());
        } else {
            view.getLocationInWindow(this.f9995b);
            b(fArr, -view.getScrollX(), -view.getScrollY());
            b(fArr, r0[0], r0[1]);
        }
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            return;
        }
        a(fArr, matrix);
    }

    @Override // androidx.compose.ui.platform.f1
    /* JADX INFO: renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo3196calculateMatrixToWindowEL8BTi8(@NotNull View view, @NotNull float[] fArr) {
        androidx.compose.ui.graphics.u4.m2743resetimpl(fArr);
        c(view, fArr);
    }

    public g1(float[] fArr) {
        this.f9994a = fArr;
        this.f9995b = new int[2];
    }
}
