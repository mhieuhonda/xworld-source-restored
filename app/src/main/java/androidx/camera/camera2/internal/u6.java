package androidx.camera.camera2.internal;

import androidx.camera.core.impl.SessionConfig;

/* JADX INFO: loaded from: classes.dex */
public interface u6 {
    void addZslConfig(SessionConfig.b bVar);

    void clearZslConfig();

    androidx.camera.core.z1 dequeueImageFromBuffer();

    boolean enqueueImageToImageWriter(androidx.camera.core.z1 z1Var);

    boolean isZslDisabledByFlashMode();

    boolean isZslDisabledByUserCaseConfig();

    void setZslDisabledByFlashMode(boolean z10);

    void setZslDisabledByUserCaseConfig(boolean z10);
}
