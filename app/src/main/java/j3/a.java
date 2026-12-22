package j3;

import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.camera.core.impl.utils.a0;
import androidx.camera.core.z1;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f29660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f29661b;

    public static RectF b(RectF rectF, int i10) {
        return a0.is90or270(i10) ? new RectF(0.0f, 0.0f, rectF.height(), rectF.width()) : new RectF(0.0f, 0.0f, rectF.width(), rectF.height());
    }

    public final RectF a(z1 z1Var) {
        return this.f29660a ? new RectF(z1Var.getCropRect()) : new RectF(0.0f, 0.0f, z1Var.getWidth(), z1Var.getHeight());
    }

    public final int c(z1 z1Var) {
        if (this.f29661b) {
            return z1Var.getImageInfo().getRotationDegrees();
        }
        return 0;
    }

    public b getOutputTransform(z1 z1Var) {
        int iC = c(z1Var);
        RectF rectFA = a(z1Var);
        Matrix rectToRect = a0.getRectToRect(rectFA, b(rectFA, iC), iC);
        rectToRect.preConcat(a0.getNormalizedToBuffer(z1Var.getCropRect()));
        return new b(rectToRect, a0.rectToSize(z1Var.getCropRect()));
    }

    public boolean isUsingCropRect() {
        return this.f29660a;
    }

    public boolean isUsingRotationDegrees() {
        return this.f29661b;
    }

    public void setUsingCropRect(boolean z10) {
        this.f29660a = z10;
    }

    public void setUsingRotationDegrees(boolean z10) {
        this.f29661b = z10;
    }
}
