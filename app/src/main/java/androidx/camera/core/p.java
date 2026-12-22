package androidx.camera.core;

import androidx.camera.core.CameraControl;
import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class p {
    public static ListenableFuture a(CameraControl cameraControl, boolean z10) {
        return n2.n.immediateFailedFuture(new CameraControl.OperationCanceledException("Not supported!"));
    }

    public static ListenableFuture b(CameraControl cameraControl, int i10) {
        return n2.n.immediateFailedFuture(new UnsupportedOperationException("Setting torch strength is not supported on the device."));
    }
}
