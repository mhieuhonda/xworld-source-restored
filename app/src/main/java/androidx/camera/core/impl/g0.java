package androidx.camera.core.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface g0 extends m0 {

    public interface a {
        @SuppressLint({"LambdaLast"})
        g0 newInstance(Context context, e1 e1Var, androidx.camera.core.d0 d0Var, long j10, androidx.camera.core.l0 l0Var, o2.m mVar) throws InitializationException;
    }

    Set<String> getAvailableCameraIds();

    CameraInternal getCamera(String str) throws CameraUnavailableException;

    f2.b getCameraCoordinator();

    Object getCameraManager();

    y2 getCameraPresenceSource();

    @Override // androidx.camera.core.impl.m0
    /* synthetic */ void onCameraIdsUpdated(List list) throws InitializationException;

    void shutdown();
}
