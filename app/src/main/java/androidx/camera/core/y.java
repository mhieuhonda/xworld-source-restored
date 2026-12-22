package androidx.camera.core;

import android.util.Range;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface y {
    public static final String IMPLEMENTATION_TYPE_CAMERA2 = "androidx.camera.camera2";
    public static final String IMPLEMENTATION_TYPE_CAMERA2_LEGACY = "androidx.camera.camera2.legacy";
    public static final String IMPLEMENTATION_TYPE_FAKE = "androidx.camera.fake";
    public static final String IMPLEMENTATION_TYPE_UNKNOWN = "<unknown>";
    public static final float INTRINSIC_ZOOM_RATIO_UNKNOWN = 1.0f;
    public static final int TORCH_STRENGTH_LEVEL_UNSUPPORTED = 0;

    w getCameraIdentifier();

    d0 getCameraSelector();

    androidx.lifecycle.g0 getCameraState();

    q0 getExposureState();

    String getImplementationType();

    float getIntrinsicZoomRatio();

    int getLensFacing();

    androidx.lifecycle.g0 getLowLightBoostState();

    int getMaxTorchStrengthLevel();

    Set<y> getPhysicalCameraInfos();

    int getSensorRotationDegrees();

    int getSensorRotationDegrees(int i10);

    Set<Range<Integer>> getSupportedFrameRateRanges();

    Set<Range<Integer>> getSupportedFrameRateRanges(y2 y2Var);

    androidx.lifecycle.g0 getTorchState();

    androidx.lifecycle.g0 getTorchStrengthLevel();

    androidx.lifecycle.g0 getZoomState();

    boolean hasFlashUnit();

    boolean isFeatureGroupSupported(y2 y2Var);

    boolean isFocusMeteringSupported(s0 s0Var);

    boolean isLogicalMultiCameraSupported();

    boolean isLowLightBoostSupported();

    boolean isPrivateReprocessingSupported();

    boolean isTorchStrengthSupported();

    boolean isZslSupported();

    Set<p0> querySupportedDynamicRanges(Set<p0> set);
}
