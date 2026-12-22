package androidx.camera.core;

import java.util.List;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public interface b0 {
    void addCameraPresenceListener(@NotNull Executor executor, @NotNull z zVar);

    @NotNull
    List<y> getAvailableCameraInfos();

    @NotNull
    List<List<y>> getAvailableConcurrentCameraInfos();

    @NotNull
    y getCameraInfo(@NotNull d0 d0Var);

    int getConfigImplType();

    boolean hasCamera(@NotNull d0 d0Var) throws CameraInfoUnavailableException;

    boolean isConcurrentCameraModeOn();

    void removeCameraPresenceListener(@NotNull z zVar);
}
