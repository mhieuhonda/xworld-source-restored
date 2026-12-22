package k2;

import androidx.camera.core.ImageCaptureException;
import androidx.camera.core.c2;
import androidx.camera.core.z1;
import androidx.camera.core.z2;

/* JADX INFO: loaded from: classes.dex */
public class g0 implements androidx.camera.core.processing.b0 {
    @Override // androidx.camera.core.processing.b0
    public z1 apply(androidx.camera.core.processing.c0 c0Var) throws ImageCaptureException {
        z1 z1Var = (z1) c0Var.getData();
        z2 z2Var = new z2(z1Var, c0Var.getSize(), c2.create(z1Var.getImageInfo().getTagBundle(), z1Var.getImageInfo().getTimestamp(), c0Var.getRotationDegrees(), c0Var.getSensorToBufferTransform(), z1Var.getImageInfo().getFlashState()));
        z2Var.setCropRect(c0Var.getCropRect());
        return z2Var;
    }
}
