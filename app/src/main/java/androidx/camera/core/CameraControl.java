package androidx.camera.core;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: loaded from: classes.dex */
public interface CameraControl {

    public static final class OperationCanceledException extends Exception {
        public OperationCanceledException(String str) {
            super(str);
        }

        public OperationCanceledException(String str, Throwable th2) {
            super(str, th2);
        }
    }

    ListenableFuture<Void> cancelFocusAndMetering();

    ListenableFuture<Void> enableLowLightBoostAsync(boolean z10);

    ListenableFuture<Void> enableTorch(boolean z10);

    ListenableFuture<Integer> setExposureCompensationIndex(int i10);

    ListenableFuture<Void> setLinearZoom(float f10);

    ListenableFuture<Void> setTorchStrengthLevel(int i10);

    ListenableFuture<Void> setZoomRatio(float f10);

    ListenableFuture<t0> startFocusAndMetering(s0 s0Var);
}
