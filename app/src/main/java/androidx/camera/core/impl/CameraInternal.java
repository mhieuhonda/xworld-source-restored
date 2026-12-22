package androidx.camera.core.impl;

import androidx.camera.core.CameraControl;
import androidx.camera.core.UseCase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public interface CameraInternal extends androidx.camera.core.o, UseCase.b {

    public enum State {
        RELEASED(false),
        RELEASING(true),
        CLOSED(false),
        PENDING_OPEN(false),
        CLOSING(true),
        OPENING(true),
        OPEN(true),
        CONFIGURED(true);

        private final boolean mHoldsCameraSlot;

        State(boolean z10) {
            this.mHoldsCameraSlot = z10;
        }

        public boolean holdsCameraSlot() {
            return this.mHoldsCameraSlot;
        }
    }

    void attachUseCases(Collection<UseCase> collection);

    void close();

    void detachUseCases(Collection<UseCase> collection);

    @Override // androidx.camera.core.o
    CameraControl getCameraControl();

    CameraControlInternal getCameraControlInternal();

    @Override // androidx.camera.core.o
    androidx.camera.core.y getCameraInfo();

    j0 getCameraInfoInternal();

    y2 getCameraState();

    @Override // androidx.camera.core.o
    y getExtendedConfig();

    boolean getHasTransform();

    boolean isFrontFacing();

    @Override // androidx.camera.core.o
    /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupported(boolean z10, UseCase... useCaseArr);

    @Override // androidx.camera.core.o
    /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupported(UseCase... useCaseArr);

    @Override // androidx.camera.core.o
    /* bridge */ /* synthetic */ boolean isUseCasesCombinationSupportedByFramework(UseCase... useCaseArr);

    void onRemoved();

    /* synthetic */ void onUseCaseActive(UseCase useCase);

    /* synthetic */ void onUseCaseInactive(UseCase useCase);

    /* synthetic */ void onUseCaseReset(UseCase useCase);

    /* synthetic */ void onUseCaseUpdated(UseCase useCase);

    void open();

    ListenableFuture<Void> release();

    void setActiveResumingMode(boolean z10);

    void setExtendedConfig(y yVar);

    void setPrimary(boolean z10);
}
