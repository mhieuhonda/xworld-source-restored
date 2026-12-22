package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.p5;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.SessionConfig;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface p3 {
    void cancelIssuedCaptureRequests();

    void close();

    List<androidx.camera.core.impl.g1> getCaptureConfigs();

    SessionConfig getSessionConfig();

    boolean isInOpenState();

    void issueCaptureRequests(List<androidx.camera.core.impl.g1> list);

    ListenableFuture<Void> open(SessionConfig sessionConfig, CameraDevice cameraDevice, p5.a aVar);

    ListenableFuture<Void> release(boolean z10);

    void setSessionConfig(SessionConfig sessionConfig);

    void setStreamUseCaseMap(Map<DeferrableSurface, Long> map);
}
