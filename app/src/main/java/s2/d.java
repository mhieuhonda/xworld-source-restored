package s2;

import android.util.Size;
import androidx.camera.core.impl.b4;
import androidx.camera.core.impl.g2;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static void updateTargetRotationAndRelatedConfigs(b4.a aVar, int i10) {
        Size targetResolution;
        g2 g2Var = (g2) aVar.getUseCaseConfig();
        int targetRotation = g2Var.getTargetRotation(-1);
        if (targetRotation == -1 || targetRotation != i10) {
            ((g2.a) aVar).setTargetRotation(i10);
        }
        if (targetRotation == -1 || i10 == -1 || targetRotation == i10) {
            return;
        }
        if (Math.abs(androidx.camera.core.impl.utils.d.surfaceRotationToDegrees(i10) - androidx.camera.core.impl.utils.d.surfaceRotationToDegrees(targetRotation)) % 180 != 90 || (targetResolution = g2Var.getTargetResolution(null)) == null) {
            return;
        }
        ((g2.a) aVar).setTargetResolution(new Size(targetResolution.getHeight(), targetResolution.getWidth()));
    }
}
