package c2;

import android.graphics.PointF;
import androidx.camera.camera2.internal.compat.quirk.AfRegionFlipHorizontallyQuirk;
import androidx.camera.core.i2;
import androidx.camera.core.impl.g3;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g3 f16391a;

    public m(g3 g3Var) {
        this.f16391a = g3Var;
    }

    public PointF getCorrectedPoint(i2 i2Var, int i10) {
        return (i10 == 1 && this.f16391a.contains(AfRegionFlipHorizontallyQuirk.class)) ? new PointF(1.0f - i2Var.getX(), i2Var.getY()) : new PointF(i2Var.getX(), i2Var.getY());
    }
}
