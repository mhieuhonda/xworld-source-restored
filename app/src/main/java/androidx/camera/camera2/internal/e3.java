package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: loaded from: classes.dex */
public final class e3 extends androidx.camera.core.impl.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CameraCaptureSession.CaptureCallback f1957a;

    public e3(CameraCaptureSession.CaptureCallback captureCallback) {
        if (captureCallback == null) {
            throw new NullPointerException("captureCallback is null");
        }
        this.f1957a = captureCallback;
    }

    public static e3 a(CameraCaptureSession.CaptureCallback captureCallback) {
        return new e3(captureCallback);
    }

    public CameraCaptureSession.CaptureCallback b() {
        return this.f1957a;
    }
}
