package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 implements f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f10003a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10004b = new int[2];

    @Override // androidx.compose.ui.platform.f1
    /* JADX INFO: renamed from: calculateMatrixToWindow-EL8BTi8 */
    public void mo3196calculateMatrixToWindowEL8BTi8(@NotNull View view, @NotNull float[] fArr) {
        this.f10003a.reset();
        view.transformMatrixToGlobal(this.f10003a);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        view.getLocationOnScreen(this.f10004b);
        int[] iArr = this.f10004b;
        int i10 = iArr[0];
        int i11 = iArr[1];
        view.getLocationInWindow(iArr);
        int[] iArr2 = this.f10004b;
        this.f10003a.postTranslate(iArr2[0] - i10, iArr2[1] - i11);
        androidx.compose.ui.graphics.s0.m2709setFromtUYjHk(fArr, this.f10003a);
    }
}
