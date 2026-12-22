package androidx.camera.core.processing.util;

import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.utils.a0;
import androidx.camera.core.processing.p0;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static e of(p0 p0Var) {
        return of(p0Var.getTargets(), p0Var.getFormat(), p0Var.getCropRect(), a0.getRotatedSize(p0Var.getCropRect(), p0Var.getRotationDegrees()), p0Var.getRotationDegrees(), p0Var.isMirroring());
    }

    public abstract UUID a();

    public abstract Rect getCropRect();

    public abstract int getFormat();

    public abstract int getRotationDegrees();

    public abstract Size getSize();

    public abstract int getTargets();

    public abstract boolean isMirroring();

    public abstract boolean shouldRespectInputCropRect();

    public static e of(int i10, int i11, Rect rect, Size size, int i12, boolean z10) {
        return of(i10, i11, rect, size, i12, z10, false);
    }

    public static e of(int i10, int i11, Rect rect, Size size, int i12, boolean z10, boolean z11) {
        return new b(UUID.randomUUID(), i10, i11, rect, size, i12, z10, z11);
    }
}
