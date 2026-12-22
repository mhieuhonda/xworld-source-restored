package androidx.camera.core.impl;

import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.UseCase;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public interface j0 extends androidx.camera.core.y {
    void addSessionCaptureCallback(Executor executor, r rVar);

    Set<Integer> getAvailableCapabilities();

    Object getCameraCharacteristics();

    String getCameraId();

    @Override // androidx.camera.core.y
    androidx.camera.core.w getCameraIdentifier();

    g3 getCameraQuirks();

    @Override // androidx.camera.core.y
    androidx.camera.core.d0 getCameraSelector();

    @Override // androidx.camera.core.y
    /* synthetic */ androidx.lifecycle.g0 getCameraState();

    u1 getEncoderProfilesProvider();

    @Override // androidx.camera.core.y
    /* synthetic */ androidx.camera.core.q0 getExposureState();

    j0 getImplementation();

    @Override // androidx.camera.core.y
    /* synthetic */ String getImplementationType();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ float getIntrinsicZoomRatio();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ int getLensFacing();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ androidx.lifecycle.g0 getLowLightBoostState();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ int getMaxTorchStrengthLevel();

    Object getPhysicalCameraCharacteristics(String str);

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ Set getPhysicalCameraInfos();

    Rect getSensorRect();

    @Override // androidx.camera.core.y
    /* synthetic */ int getSensorRotationDegrees();

    @Override // androidx.camera.core.y
    /* synthetic */ int getSensorRotationDegrees(int i10);

    Set<androidx.camera.core.p0> getSupportedDynamicRanges();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ Set getSupportedFrameRateRanges();

    @Override // androidx.camera.core.y
    Set<Range<Integer>> getSupportedFrameRateRanges(androidx.camera.core.y2 y2Var);

    List<Size> getSupportedHighResolutions(int i10);

    Set<Range<Integer>> getSupportedHighSpeedFrameRateRanges();

    Set<Range<Integer>> getSupportedHighSpeedFrameRateRangesFor(Size size);

    List<Size> getSupportedHighSpeedResolutions();

    List<Size> getSupportedHighSpeedResolutionsFor(Range<Integer> range);

    Set<Integer> getSupportedOutputFormats();

    List<Size> getSupportedResolutions(int i10);

    Timebase getTimebase();

    @Override // androidx.camera.core.y
    /* synthetic */ androidx.lifecycle.g0 getTorchState();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ androidx.lifecycle.g0 getTorchStrengthLevel();

    @Override // androidx.camera.core.y
    /* synthetic */ androidx.lifecycle.g0 getZoomState();

    @Override // androidx.camera.core.y
    /* synthetic */ boolean hasFlashUnit();

    boolean isCaptureProcessProgressSupported();

    @Override // androidx.camera.core.y
    boolean isFeatureGroupSupported(androidx.camera.core.y2 y2Var);

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isFocusMeteringSupported(androidx.camera.core.s0 s0Var);

    boolean isHighSpeedSupported();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isLogicalMultiCameraSupported();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isLowLightBoostSupported();

    boolean isPostviewSupported();

    boolean isPreviewStabilizationSupported();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isPrivateReprocessingSupported();

    boolean isResolvedFeatureGroupSupported(h2.b bVar, androidx.camera.core.y2 y2Var);

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isTorchStrengthSupported();

    boolean isUseCaseCombinationSupported(List<UseCase> list);

    boolean isUseCaseCombinationSupported(List<UseCase> list, int i10);

    boolean isUseCaseCombinationSupported(List<UseCase> list, int i10, boolean z10);

    boolean isUseCaseCombinationSupported(List<UseCase> list, int i10, boolean z10, y yVar);

    boolean isVideoStabilizationSupported();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ boolean isZslSupported();

    @Override // androidx.camera.core.y
    /* bridge */ /* synthetic */ Set querySupportedDynamicRanges(Set set);

    void removeSessionCaptureCallback(r rVar);

    void setCameraUseCaseAdapterProvider(androidx.camera.core.e0 e0Var);
}
