package androidx.camera.core;

/* JADX INFO: loaded from: classes.dex */
public interface o {
    CameraControl getCameraControl();

    y getCameraInfo();

    androidx.camera.core.impl.y getExtendedConfig();

    boolean isUseCasesCombinationSupported(boolean z10, UseCase... useCaseArr);

    boolean isUseCasesCombinationSupported(UseCase... useCaseArr);

    boolean isUseCasesCombinationSupportedByFramework(UseCase... useCaseArr);
}
