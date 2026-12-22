package s2;

import androidx.camera.core.impl.CameraCaptureMetaData$AeState;
import androidx.camera.core.impl.CameraCaptureMetaData$AfState;
import androidx.camera.core.impl.CameraCaptureMetaData$AwbState;
import androidx.camera.core.impl.u;
import androidx.camera.core.impl.v;
import androidx.camera.core.u1;
import androidx.camera.core.z1;
import s2.b;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {
    public e(int i10, b.a aVar) {
        super(i10, aVar);
    }

    public final boolean a(u1 u1Var) {
        u uVarRetrieveCameraCaptureResult = v.retrieveCameraCaptureResult(u1Var);
        if (uVarRetrieveCameraCaptureResult == null) {
            return false;
        }
        return (uVarRetrieveCameraCaptureResult.getAfState() == CameraCaptureMetaData$AfState.LOCKED_FOCUSED || uVarRetrieveCameraCaptureResult.getAfState() == CameraCaptureMetaData$AfState.PASSIVE_FOCUSED) && uVarRetrieveCameraCaptureResult.getAeState() == CameraCaptureMetaData$AeState.CONVERGED && uVarRetrieveCameraCaptureResult.getAwbState() == CameraCaptureMetaData$AwbState.CONVERGED;
    }

    @Override // s2.a, s2.b
    public void enqueue(z1 z1Var) {
        if (a(z1Var.getImageInfo())) {
            super.enqueue((Object) z1Var);
        } else {
            this.f45463d.onRemove(z1Var);
        }
    }
}
