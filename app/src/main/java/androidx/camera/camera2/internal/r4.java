package androidx.camera.camera2.internal;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.util.Size;
import android.util.SizeF;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class r4 {
    public static int focalLengthToViewAngleDegrees(float f10, float f11) {
        androidx.core.util.i.checkArgument(f10 > 0.0f, "Focal length should be positive.");
        androidx.core.util.i.checkArgument(f11 > 0.0f, "Sensor length should be positive.");
        int degrees = (int) Math.toDegrees(Math.atan(f11 / (f10 * 2.0f)) * 2.0d);
        androidx.core.util.i.checkArgumentInRange(degrees, 0, 360, "The provided focal length and sensor length result in an invalid view angle degrees.");
        return degrees;
    }

    public static float getDefaultFocalLength(androidx.camera.camera2.internal.compat.d0 d0Var) {
        float[] fArr = (float[]) d0Var.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
        androidx.core.util.i.checkNotNull(fArr, "The focal lengths can not be empty.");
        return fArr[0];
    }

    public static int getDeviceDefaultViewAngleDegrees(androidx.camera.camera2.internal.compat.q0 q0Var, int i10) {
        try {
            for (String str : q0Var.getCameraIdList()) {
                androidx.camera.camera2.internal.compat.d0 cameraCharacteristicsCompat = q0Var.getCameraCharacteristicsCompat(str);
                Integer num = (Integer) cameraCharacteristicsCompat.get(CameraCharacteristics.LENS_FACING);
                androidx.core.util.i.checkNotNull(num, "Lens facing can not be null");
                if (num.intValue() == y4.getLensFacingInt(i10)) {
                    return focalLengthToViewAngleDegrees(getDefaultFocalLength(cameraCharacteristicsCompat), getSensorHorizontalLength(cameraCharacteristicsCompat));
                }
            }
            throw new IllegalArgumentException("Unable to get the default focal length with the specified lens facing.");
        } catch (CameraAccessExceptionCompat unused) {
            throw new IllegalArgumentException("Unable to get the default focal length.");
        }
    }

    public static float getSensorHorizontalLength(androidx.camera.camera2.internal.compat.d0 d0Var) {
        SizeF sizeFReverseSizeF = (SizeF) d0Var.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
        Rect rect = (Rect) d0Var.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        Size sizeReverseSize = (Size) d0Var.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
        Integer num = (Integer) d0Var.get(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.util.i.checkNotNull(sizeFReverseSizeF, "The sensor size can't be null.");
        androidx.core.util.i.checkNotNull(num, "The sensor orientation can't be null.");
        androidx.core.util.i.checkNotNull(rect, "The active array size can't be null.");
        androidx.core.util.i.checkNotNull(sizeReverseSize, "The pixel array size can't be null.");
        Size sizeRectToSize = androidx.camera.core.impl.utils.a0.rectToSize(rect);
        if (androidx.camera.core.impl.utils.a0.is90or270(num.intValue())) {
            sizeFReverseSizeF = androidx.camera.core.impl.utils.a0.reverseSizeF(sizeFReverseSizeF);
            sizeRectToSize = androidx.camera.core.impl.utils.a0.reverseSize(sizeRectToSize);
            sizeReverseSize = androidx.camera.core.impl.utils.a0.reverseSize(sizeReverseSize);
        }
        return (sizeFReverseSizeF.getWidth() * sizeRectToSize.getWidth()) / sizeReverseSize.getWidth();
    }
}
