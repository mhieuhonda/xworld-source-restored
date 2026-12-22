package androidx.camera.core.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.camera.core.d0;

/* JADX INFO: loaded from: classes.dex */
public abstract class CameraValidator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.camera.core.d0 f2609a = new d0.a().requireLensFacing(2).build();

    public static class CameraIdListIncorrectException extends Exception {
        private final int mAvailableCameraCount;

        public CameraIdListIncorrectException(String str, int i10, Throwable th2) {
            super(str, th2);
            this.mAvailableCameraCount = i10;
        }

        public int getAvailableCameraCount() {
            return this.mAvailableCameraCount;
        }
    }

    public static class a {
        public static int a(Context context) {
            return context.getDeviceId();
        }
    }

    public static void validateCameras(Context context, a1 a1Var, androidx.camera.core.d0 d0Var) throws CameraIdListIncorrectException {
        Integer lensFacing;
        if (Build.VERSION.SDK_INT >= 34 && a.a(context) != 0) {
            androidx.camera.core.e2.d("CameraValidator", "Virtual device with ID: " + a.a(context) + " has " + a1Var.getCameras().size() + " cameras. Skipping validation.");
            return;
        }
        IllegalArgumentException e10 = null;
        if (d0Var != null) {
            try {
                lensFacing = d0Var.getLensFacing();
                if (lensFacing == null) {
                    androidx.camera.core.e2.w("CameraValidator", "No lens facing info in the availableCamerasSelector, don't verify the camera lens facing.");
                    return;
                }
            } catch (IllegalStateException e11) {
                androidx.camera.core.e2.e("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e11);
                return;
            }
        } else {
            lensFacing = null;
        }
        androidx.camera.core.e2.d("CameraValidator", "Verifying camera lens facing on " + Build.DEVICE + ", lensFacingInteger: " + lensFacing);
        PackageManager packageManager = context.getPackageManager();
        int i10 = 0;
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (d0Var == null || lensFacing.intValue() == 1)) {
                androidx.camera.core.d0.DEFAULT_BACK_CAMERA.select(a1Var.getCameras());
                i10 = 1;
            }
        } catch (IllegalArgumentException e12) {
            e10 = e12;
            androidx.camera.core.e2.w("CameraValidator", "Camera LENS_FACING_BACK verification failed", e10);
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (d0Var == null || lensFacing.intValue() == 0)) {
                androidx.camera.core.d0.DEFAULT_FRONT_CAMERA.select(a1Var.getCameras());
                i10++;
            }
        } catch (IllegalArgumentException e13) {
            e10 = e13;
            androidx.camera.core.e2.w("CameraValidator", "Camera LENS_FACING_FRONT verification failed", e10);
        }
        try {
            f2609a.select(a1Var.getCameras());
            androidx.camera.core.e2.d("CameraValidator", "Found a LENS_FACING_EXTERNAL camera");
            i10++;
        } catch (IllegalArgumentException unused) {
        }
        if (e10 == null) {
            return;
        }
        androidx.camera.core.e2.e("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + a1Var.getCameras());
        throw new CameraIdListIncorrectException("Expected camera missing from device.", i10, e10);
    }
}
